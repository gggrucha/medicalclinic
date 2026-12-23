package com.gggrucha.medicalclinic.patient;

import com.gggrucha.medicalclinic.patient.dto.CreatePatientRequest;
import com.gggrucha.medicalclinic.patient.dto.PatientDTO;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class PatientMapper {

    // CreatePatientRequest --> Patient
    public static Patient toPatient(CreatePatientRequest patientRequest) {
        return new Patient(
                patientRequest.email(),
                patientRequest.password(),
                patientRequest.idCardNo(),
                patientRequest.firstName(),
                patientRequest.lastName(),
                patientRequest.phoneNumber(),
                patientRequest.birthday()
        );
    }

    //Patient --> PatientDTO
    public static PatientDTO toPatientDTO(Patient patient) {
        return new PatientDTO(
                patient.getEmail(),
                patient.getIdCardNo(),
                patient.getFirstName(),
                patient.getLastName(),
                patient.getPhoneNumber(),
                patient.getBirthday()
        );
    }
}
