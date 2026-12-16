package com.mojanazwa.github.medicalclinic.patient.exceptions;

public class NoPatientFoundException extends RuntimeException {
    public NoPatientFoundException(String message) {
        super(message);
    }
}
