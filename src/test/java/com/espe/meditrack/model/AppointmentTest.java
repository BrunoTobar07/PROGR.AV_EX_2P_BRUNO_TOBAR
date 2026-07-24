package com.espe.meditrack.model;

import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertThrows;

public class AppointmentTest {

    @Test
    public void getters_datosDelConstructor_devuelvenValoresCorrectos() {
        // Arrange
        List<String> emails = List.of("bruno@meditrack.com");

        Appointment appointment = new Appointment(
                "A1",
                "Bruno Tobar",
                "Cardiología",
                45.00,
                emails
        );

        // Act
        String id = appointment.getId();
        String patientName = appointment.getPatientName();
        String specialty = appointment.getSpecialty();
        Double costUsd = appointment.getCostUsd();
        List<String> notifyEmails = appointment.getNotifyEmails();

        // Assert
        assertEquals("A1", id);
        assertEquals("Bruno Tobar", patientName);
        assertEquals("Cardiología", specialty);
        assertEquals(Double.valueOf(45.00), costUsd);
        assertEquals(emails, notifyEmails);
    }

    @Test
    public void constructor_listaOriginalModificada_mantieneCopiaDefensiva() {
        // Arrange
        List<String> originalEmails = new ArrayList<>();
        originalEmails.add("bruno@meditrack.com");

        Appointment appointment = new Appointment(
                "A1",
                "Bruno Tobar",
                "Cardiología",
                45.00,
                originalEmails
        );

        // Act
        originalEmails.add("correo-agregado@meditrack.com");
        List<String> internalEmails = appointment.getNotifyEmails();

        // Assert
        assertEquals(1, internalEmails.size());
        assertNotSame(originalEmails, internalEmails);

        assertThrows(
                UnsupportedOperationException.class,
                () -> internalEmails.add("correo-no-permitido@meditrack.com")
        );
    }
}