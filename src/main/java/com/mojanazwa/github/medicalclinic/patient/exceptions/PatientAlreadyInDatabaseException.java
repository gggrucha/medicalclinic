package com.mojanazwa.github.medicalclinic.patient.exceptions;

public class PatientAlreadyInDatabaseException extends RuntimeException {
    public PatientAlreadyInDatabaseException(String message) {
        super(message);
    }
}
