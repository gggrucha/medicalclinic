package com.gggrucha.github.medicalclinic.patient;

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

    public void deletePatientByEmail(String email) throws Exception { //todo to co u patryka, czyli 200 gdy nie skasowany
        Optional<Patient> optionalPatient = findByEmail(email);
        if (optionalPatient.isPresent()){ //czy optional ma zawartość
            patients.remove(optionalPatient.get());
        }
        else {
            throw new IllegalArgumentException("There is no patient with email: "+email+" to delete!");
        } //todo Pytanie: skąd spring wie jaki kod http zwrócić?
        //todo w przyszłości zrobić własnego exception

//        if(repoContainsPatientWithGivenEmail(email)){
//            patients.remove(find(email).get());
//        }
//        else{
//            throw new Exception("User not found "); //todo KONIECZNIE zrobić własnego exception lub zwrócić kod HTTP
//        }
    }

    boolean containsPatientWithGivenEmail(String email){
        return patients.stream()
                .anyMatch(patient -> patient.getEmail().equals(email));
    }

    public void updatePassword(String email, String password) {
        //todo ostateczna walidacja czy wszystko ok

    }

    //todo updatepatient
}