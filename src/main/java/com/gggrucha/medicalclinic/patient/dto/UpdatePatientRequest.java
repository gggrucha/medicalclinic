package com.gggrucha.medicalclinic.patient.dto;

import java.time.LocalDate;

public record UpdatePatientRequest (
        // zmiana maila i hasła są na tyle ważne, że w tym requeście nie mogą być zmienione
        String idCardNo,
        String firstName,
        String lastName,
        String phoneNumber,
        LocalDate birthday){
}