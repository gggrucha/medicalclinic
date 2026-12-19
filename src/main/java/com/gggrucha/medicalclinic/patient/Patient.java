package com.gggrucha.medicalclinic.patient;

import com.gggrucha.medicalclinic.patient.dto.PatientDTO;
import lombok.*;

import java.time.LocalDate;

@AllArgsConstructor
@Data
@EqualsAndHashCode (onlyExplicitlyIncluded = true)

public class Patient {

    @EqualsAndHashCode.Include
    private String email;

    private String password;
    private String idCardNo;
    private String firstName;
    private String lastName;
    private String phoneNumber;
    private LocalDate birthday;  //standaryzacja przechowywania danych

    //domena bogata, czyli prócz danych można coś z nią robić
    public PatientDTO toDto() {
        return new PatientDTO(
             getEmail(),
             getIdCardNo(),
             getFirstName(),
             getLastName(),
             getPhoneNumber(),
             getBirthday()
        );
    }
}
