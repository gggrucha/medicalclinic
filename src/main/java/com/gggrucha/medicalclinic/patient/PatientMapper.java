package com.gggrucha.medicalclinic.patient;

import com.gggrucha.medicalclinic.patient.dto.CreatePatientRequest;
import com.gggrucha.medicalclinic.patient.dto.PatientDTO;
import org.mapstruct.Mapper;

@Mapper (componentModel = "spring")
public interface PatientMapper {
    Patient toPatient (CreatePatientRequest createPatientRequest);
    PatientDTO toPatientDTO (Patient patient);
}