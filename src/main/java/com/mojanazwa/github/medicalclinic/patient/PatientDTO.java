package com.mojanazwa.github.medicalclinic.patient;

import java.time.LocalDate;

public record PatientDTO(
        String email,
        String password,
        String idCardNo,
        String firstName,
        String lastName,
        String phoneNumber,
        LocalDate birthday
) { }