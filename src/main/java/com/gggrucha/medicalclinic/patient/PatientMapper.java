package com.gggrucha.medicalclinic.patient;

import com.gggrucha.medicalclinic.patient.dto.CreatePatientRequest;
import com.gggrucha.medicalclinic.patient.dto.PatientDTO;

public class PatientMapper {
    //klasa, która będzie posiadała metody statyczne (nie trzeba tworzyć obiektu)
    //jej celem jest tylko i wyłącznie zmiana DTO <---> Entity


    //todo z racji że jest domena bogata to stopniowo będę się pozbywać tych metod i przenosic do klas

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

//    // UpdatePatientRequest --> Patient
//    public static Patient toPatient(UpdatePatientRequest updatedPatient) {
//        if (updatedPatient.email() == null) {
//            //todo to nie moze tutaj tego robic
//        }
//    }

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

    //todo to samo tylko w drugą stronę
}
