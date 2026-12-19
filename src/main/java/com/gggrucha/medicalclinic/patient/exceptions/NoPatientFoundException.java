package com.gggrucha.medicalclinic.patient.exceptions;

public class NoPatientFoundException extends RuntimeException {
    public NoPatientFoundException(String message) {
        super(message);
    }
}
