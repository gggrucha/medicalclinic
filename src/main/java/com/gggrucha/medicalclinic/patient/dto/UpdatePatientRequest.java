package com.gggrucha.medicalclinic.patient.dto;

import java.time.LocalDate;

public record UpdatePatientRequest (
        String idCardNo,
        String firstName,
        String lastName,
        String phoneNumber,
        LocalDate birthday){
}