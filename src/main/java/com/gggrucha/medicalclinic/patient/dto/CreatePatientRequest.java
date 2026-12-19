package com.gggrucha.medicalclinic.patient.dto;

import java.time.LocalDate;

public record CreatePatientRequest (
        String email,
        String password,
        String idCardNo,
        String firstName,
        String lastName,
        String phoneNumber,
        LocalDate birthday
) {
    public boolean dataIsOk(){
        //todo implementacja
        return true;
    }
}
