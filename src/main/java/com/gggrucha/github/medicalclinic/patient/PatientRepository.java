package com.gggrucha.github.medicalclinic.patient;

import com.gggrucha.github.medicalclinic.patient.exceptions.NoPatientFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.*;

import static java.util.Objects.nonNull;

@RequiredArgsConstructor
@Repository
public class PatientRepository {
    private final Set<Patient> patients = new HashSet<>();

    public Optional<Patient> findByEmail(String email){
        return patients.stream()
                .filter(patient -> nonNull(email) && email.equals(patient.getEmail()))
                .findAny();
    }

    public Set<Patient> findAllPatients(){
        return Set.copyOf(patients);
    }

    public Patient addPatient(Patient patient) { //todo logika dodawania
        // zakładam, że wszystkimi edge case zajął się serwis
        patients.add(patient);
        return patient;
    }

    public void deletePatientByEmail(String email) {
        // todo Pytanie: skąd spring wie jaki kod http zwrócić?
        // todo rozkmina, czy repozytorium musi na tym etapie sprawdzać, czy pacjent istnieje, czy robi to wcześniej serwis
        Optional<Patient> optionalPatient = findByEmail(email);
        optionalPatient.ifPresentOrElse(
                patients::remove,
                () -> {throw new NoPatientFoundException("There is no patient with email: "+email+" to delete!");}
        );
    }

    boolean containsPatientWithGivenEmail(String email){
        return patients.stream()
                .anyMatch(patient -> patient.getEmail().equals(email));
    }
}