package com.espe.meditrack.service;

import com.espe.meditrack.model.Appointment;
import org.junit.Test;
import reactor.core.publisher.Flux;
import reactor.test.StepVerifier;

import java.util.List;

import static org.junit.Assert.assertEquals;

public class AppointmentServiceTest {

    @Test
    public void getValidAppointments_cincoCitasEmiteSoloLasTresValidas() {
        // Arrange
        AppointmentService service = new AppointmentService();

        // Act
        Flux<Appointment> flujo = service.getValidAppointments();

        // Assert
        StepVerifier.create(flujo)
                .expectNextCount(3)
                .verifyComplete();
    }

    @Test
    public void getValidAppointments_todasInvalidas_emiteCitaPorDefecto() {
        // Arrange
        Flux<Appointment> citasInvalidas = Flux.just(
                new Appointment(
                        "I1",
                        "Paciente sin costo",
                        "Cardiología",
                        0.00,
                        List.of("paciente@meditrack.com")
                ),
                new Appointment(
                        "I2",
                        "Paciente sin correo",
                        "Pediatría",
                        25.00,
                        List.of()
                )
        );

        AppointmentService service =
                new AppointmentService(citasInvalidas);

        // Act
        Flux<Appointment> flujo = service.getValidAppointments();

        // Assert
        StepVerifier.create(flujo)
                .assertNext(appointment -> {
                    assertEquals("DEFAULT", appointment.getId());
                    assertEquals(
                            "Sin citas disponibles",
                            appointment.getPatientName()
                    );
                    assertEquals(
                            "GENERAL",
                            appointment.getSpecialty()
                    );
                })
                .verifyComplete();
    }

    @Test
    public void findById_idInexistente_terminaConError() {
        // Arrange
        AppointmentService service = new AppointmentService();

        // Act
        var resultado = service.findById("A99");

        // Assert
        StepVerifier.create(resultado)
                .expectError(IllegalArgumentException.class)
                .verify();
    }
}