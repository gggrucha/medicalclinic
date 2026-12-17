package com.gggrucha.github.medicalclinic.patient;

import com.gggrucha.github.medicalclinic.patient.exceptions.NoPatientFoundException;
import com.gggrucha.github.medicalclinic.patient.exceptions.PatientAlreadyInDatabaseException;
import lombok.AllArgsConstructor;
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
        if (!patientRepository.containsPatientWithGivenEmail(patient.getEmail())){
            return patientRepository.addPatient(patient);
        }
        else {
            throw new PatientAlreadyInDatabaseException("The patient with email: "+patient.getEmail()+" already exists!");
        }

    }

    public void deletePatientByEmail(String email) throws Exception { //todo obsługa błędu lepsza musi być
        if(patientRepository.containsPatientWithGivenEmail(email)){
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
        if (patientRepository.containsPatientWithGivenEmail(email)){ //skąd wiemy czy updated będzie miał taki sam mail jak miał? na kiedyś
            patientRepository.deletePatientByEmail(updatedPatient.getEmail());
            patientRepository.addPatient(updatedPatient); //todo !!!!! kasowanie i dodawanie nie jest ok!!!!!
        }
        else {
            throw new NoPatientFoundException("Patient with email: "+email+"that you are trying to update does not exists");
        }
//        Patient currentPatient = patientRepository.findByEmail(updatedPatient.getEmail()).get(); //obsługa bledu po stronie repo

    }

    public void updatePassword(String email, String password) {
        //todo walidacja
        if (patientRepository.containsPatientWithGivenEmail(email)) {
            Optional<Patient> patientOpt = patientRepository.findByEmail(email); //konkretny obiekt pacjenta, któremu zmieniam hasło
            if(patientOpt.isPresent()){
                Patient patient = patientOpt.get();
                patient.setPassword(password);
            }

        }
//        patientRepository.updatePassword(email, password);
    }
}
