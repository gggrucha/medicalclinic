package com.mojanazwa.github.medicalclinic.patient;

import com.mojanazwa.github.medicalclinic.patient.exceptions.NoPatientFoundException;
import com.mojanazwa.github.medicalclinic.patient.exceptions.PatientAlreadyInDatabaseException;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Set;

@AllArgsConstructor //todo required
@Service
public class PatientService {
    private final PatientRepository patientRepository;
    //walidacja na poziomie serwisu jest wskazana wzgledem walidacji w repo
    //np czy email jest zajęty

    public Patient findByEmail(String email){
        return patientRepository.findByEmail(email)
                .orElseThrow(() -> new NoPatientFoundException("Patient with given email" + email + " not found"));
    }

    public Set<Patient> findAllPatients(){ //todo findAllPatients
        return patientRepository.findAllPatients();
    }

    public Patient addPatient(Patient patient) {
        //todo szczegółowa walidacja danych
        if (!patientRepository.repoContainsPatientWithGivenEmail(patient.getEmail())){
            return patientRepository.addPatient(patient);
        }
        else {
            throw new PatientAlreadyInDatabaseException("The patient with email: "+patient.getEmail()+" already exists!");
        }

    }

    public void deletePatientByEmail(String email) throws Exception { //todo obsługa błędu lepsza musi być
        if(patientRepository.repoContainsPatientWithGivenEmail(email)){
            patientRepository.deletePatientByEmail(email);
        }
        else {
            throw new NoPatientFoundException("There is no patient to delete with email: "+email);
        }
    }

    public void updatePatient(String email, Patient updatedPatient) throws Exception { //todo nie void
        //todo implementacja tej metody w której będzie komunikacja do patientRepository;
        //opcja 1: skasowanie obecnego użytkownika, i zastąpienie go nowym, który posiada zmienione (wybrałem)
        //opcja 2: wyciągnięcie obiektu i działanie na obiekcie
        if (patientRepository.repoContainsPatientWithGivenEmail(email)){ //skąd wiemy czy updated będzie miał taki sam mail jak miał? na kiedyś
            patientRepository.deletePatientByEmail(updatedPatient.getEmail());
            patientRepository.addPatient(updatedPatient);
        }
        else {
            throw new NoPatientFoundException("Patient with email: "+email+"that you are trying to update does not exists");
        }
//        Patient currentPatient = patientRepository.findByEmail(updatedPatient.getEmail()).get(); //obsługa bledu po stronie repo

    }
}
