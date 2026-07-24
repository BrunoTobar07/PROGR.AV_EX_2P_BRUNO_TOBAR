package com.espe.meditrack.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public final class Appointment {

    private final String id;
    private final String patientName;
    private final String specialty;
    private final Double costUsd;
    private final List<String> notifyEmails;

    public Appointment(
            String id,
            String patientName,
            String specialty,
            Double costUsd,
            List<String> notifyEmails) {

        this.id = id;
        this.patientName = patientName;
        this.specialty = specialty;
        this.costUsd = costUsd;

        // Copia defensiva: evita que modificaciones en la lista original
        // alteren el estado interno de la cita.
        this.notifyEmails = new ArrayList<>(
                Objects.requireNonNull(
                        notifyEmails,
                        "La lista de correos no puede ser nula"
                )
        );
    }

    public String getId() {
        return id;
    }

    public String getPatientName() {
        return patientName;
    }

    public String getSpecialty() {
        return specialty;
    }

    public Double getCostUsd() {
        return costUsd;
    }

    public List<String> getNotifyEmails() {
        // Devuelve una nueva copia de solo lectura para no exponer
        // directamente la lista interna.
        return Collections.unmodifiableList(
                new ArrayList<>(notifyEmails)
        );
    }
}