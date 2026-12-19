package com.gggrucha.medicalclinic.patient.dto;

import java.time.LocalDate;

public record PatientDTO(
        String email,
        String idCardNo,
        String firstName,
        String lastName,
        String phoneNumber,
        LocalDate birthday
) { }


//todo ta klasa nie jest potrzebna. Nic jej nie używa, w przyszłości zniknie
//a moze jednak ejst potrzebna? bo teraz kazdy zwraca swoje dto gdzie wiekszosc z nich ma to samo