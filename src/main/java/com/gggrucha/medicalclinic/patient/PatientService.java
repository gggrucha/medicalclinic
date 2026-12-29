package com.gggrucha.medicalclinic.patient;

import com.gggrucha.medicalclinic.patient.dto.CreatePatientRequest;
import com.gggrucha.medicalclinic.patient.dto.PatientDTO;
import com.gggrucha.medicalclinic.patient.dto.UpdatePatientRequest;
import com.gggrucha.medicalclinic.patient.exceptions.NoPatientFoundException;
import com.gggrucha.medicalclinic.patient.exceptions.PatientAlreadyInDatabaseException;
import com.gggrucha.medicalclinic.patient.exceptions.PatientContainsWrongDataException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.Set;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class PatientService {
    private final PatientRepository patientRepository;
    private final PatientMapper patientMapper;

    public PatientDTO findByEmail(String email) {
        return patientRepository.findByEmail(email)
                .orElseThrow(() -> new NoPatientFoundException("Patient with given email" + email + " not found"))
                .toDto();
    }

    public Set<PatientDTO> findAllPatients() {
        return patientRepository.findAllPatients().stream()
                .map(Patient::toDto)
                .collect(Collectors.toSet());
    }

    public PatientDTO addPatient(CreatePatientRequest patientRequest) {
        if (patientRepository.containsPatientWithGivenEmail(patientRequest.email())){
            throw new PatientAlreadyInDatabaseException("The patient with email: " + patientRequest.email() + " already exists!");
        }
        if (!patientRequest.dataIsOk()) {
            throw new PatientContainsWrongDataException("Patient with email " + patientRequest.email() + " contains wrong data");
        }
        Patient patient = patientMapper.toPatient(patientRequest);
        return patientRepository.addPatient(patient).toDto();
    }

    public PatientDTO deletePatientByEmail(String email) {
        Patient patient = patientRepository.findByEmail(email).orElseThrow(() -> new NoPatientFoundException("There is no patient to delete with email: " + email));
        return patientRepository.deletePatientByEmail(email).toDto();
    }

    public PatientDTO updatePatient(String email, UpdatePatientRequest updatedPatient) throws NoPatientFoundException {
        Patient patient = patientRepository.findByEmail(email).orElseThrow(() -> new NoPatientFoundException("There is no patient to update with email: " + email));
        patient.updatePatient(updatedPatient);
        return patientMapper.toPatientDTO(patient);
    }

    public void updatePassword(String email, String password) {
        Patient patient = patientRepository.findByEmail(email).orElseThrow(() -> new NoPatientFoundException("There is no patient with email: " + email + " to update password"));
        patient.setPassword(password);
    }
}