package com.espe.meditrack.service;

import com.espe.meditrack.model.Appointment;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Locale;

@Service
public class AppointmentService {

    private final Flux<Appointment> appointments;

    public AppointmentService() {
        this(Flux.just(
                new Appointment(
                        "A1",
                        "Bruno Tobar",
                        "Cardiología",
                        45.00,
                        List.of("bruno@meditrack.com")
                ),
                new Appointment(
                        "A2",
                        "Sebastian Ortega",
                        "Pediatría",
                        35.00,
                        List.of("patricia@meditrack.com")
                ),
                new Appointment(
                        "A3",
                        "Juan Pérez",
                        "Dermatología",
                        40.00,
                        List.of("juan@meditrack.com")
                ),
                new Appointment(
                        "A4",
                        "María López",
                        "Neurología",
                        0.00,
                        List.of("maria@meditrack.com")
                ),
                new Appointment(
                        "A5",
                        "Carlos Ruiz",
                        "Oftalmología",
                        30.00,
                        List.of()
                )
        ));
    }

    public AppointmentService(Flux<Appointment> appointments) {
        this.appointments = appointments;
    }

    public Flux<Appointment> getValidAppointments() {
        return appointments

                // filter permite descartar las citas que incumplen la regla
                // de negocio: costo mayor a cero y al menos un correo.
                .filter(appointment ->
                        appointment.getCostUsd() != null
                                && appointment.getCostUsd() > 0
                                && !appointment.getNotifyEmails().isEmpty()
                )

                // map transforma cada cita válida sin modificar el objeto
                // original, creando una nueva cita con especialidad en mayúsculas.
                .map(appointment -> new Appointment(
                        appointment.getId(),
                        appointment.getPatientName(),
                        appointment.getSpecialty().toUpperCase(Locale.ROOT),
                        appointment.getCostUsd(),
                        appointment.getNotifyEmails()
                ))

                // defaultIfEmpty garantiza una respuesta cuando ninguna
                // cita cumple la regla de negocio.
                .defaultIfEmpty(new Appointment(
                        "DEFAULT",
                        "Sin citas disponibles",
                        "GENERAL",
                        0.00,
                        List.of("informacion@meditrack.com")
                ));
    }

    public Mono<Appointment> findById(String id) {
        return getValidAppointments()

                .filter(appointment ->
                        appointment.getId().equalsIgnoreCase(id)
                )

                .next()

                .switchIfEmpty(Mono.error(
                        new IllegalArgumentException(
                                "No existe una cita con el id: " + id
                        )
                ));
    }
}