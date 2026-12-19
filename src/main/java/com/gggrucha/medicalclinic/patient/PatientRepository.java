package com.gggrucha.medicalclinic.patient;

import com.gggrucha.medicalclinic.patient.exceptions.NoPatientFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.*;

import static java.util.Objects.nonNull;

@RequiredArgsConstructor
@Repository
public class PatientRepository {
    private final Set<Patient> patients = new HashSet<>();

    public Optional<Patient> findByEmail(String email) {
        return patients.stream()
                .filter(patient -> nonNull(email) && email.equals(patient.getEmail()))
                .findAny();
    }

    public Set<Patient> findAllPatients() {
        return Set.copyOf(patients);
    }

    public Patient addPatient(Patient patient) { //todo logika dodawania
        // zakładam, że wszystkimi edge case zajął się serwis
        patients.add(patient);
        return patient;
    }

    public Patient deletePatientByEmail(String email) {
        Patient patient = findByEmail(email).orElseThrow(
                () -> new NoPatientFoundException("There is no patient with email: "+email+" to delete!")
        );
        patients.remove(patient); //boolean wasDeleted =

        return patient;
    }

    boolean containsPatientWithGivenEmail(String email) {
        return patients.stream()
                .anyMatch(patient -> patient.getEmail().equals(email));
    }
}