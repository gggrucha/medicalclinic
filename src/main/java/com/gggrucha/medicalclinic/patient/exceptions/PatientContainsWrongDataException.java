package com.gggrucha.medicalclinic.patient.exceptions;

public class PatientContainsWrongDataException extends RuntimeException {
    public PatientContainsWrongDataException(String message) {
        super(message);
    }
}
