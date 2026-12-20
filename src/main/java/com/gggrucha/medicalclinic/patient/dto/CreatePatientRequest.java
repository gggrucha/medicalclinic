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
        if (
                email() != null && password() != null && idCardNo() != null
                && firstName() != null && lastName() != null && phoneNumber() != null && birthday() !=null
        ) {
            return true;
        }
        return false;
    }
}
