package com.gggrucha.medicalclinic.patient;

import com.gggrucha.medicalclinic.patient.dto.PatientDTO;
import com.gggrucha.medicalclinic.patient.dto.UpdatePatientRequest;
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
    private LocalDate birthday;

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

    public void updatePatient(UpdatePatientRequest updatedPatient) {
        if (updatedPatient.idCardNo() != null) {
            idCardNo = updatedPatient.idCardNo();
        }
        if (updatedPatient.firstName() != null) {
            firstName = updatedPatient.firstName();
        }
        if (updatedPatient.lastName() != null) {
            lastName = updatedPatient.lastName();
        }
        if (updatedPatient.phoneNumber() != null) {
            phoneNumber = updatedPatient.phoneNumber();
        }
        if (updatedPatient.birthday() != null) {
            birthday = updatedPatient.birthday();
        }
    }
}
