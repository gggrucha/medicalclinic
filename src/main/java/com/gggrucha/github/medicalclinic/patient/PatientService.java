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

    public Set<Patient> findAllPatients(){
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

    public void updatePatient(String email, Patient updatedPatient) throws NoPatientFoundException { //todo nie void
        Optional<Patient> patientOptional = patientRepository.findByEmail(email);
        patientOptional.ifPresentOrElse(
                patient -> {
                    patient.setEmail(updatedPatient.getEmail());
                    patient.setPassword(updatedPatient.getPassword());
                    patient.setIdCardNo(updatedPatient.getIdCardNo());
                    patient.setFirstName(updatedPatient.getFirstName());
                    patient.setLastName(updatedPatient.getLastName());
                    patient.setPhoneNumber(updatedPatient.getPhoneNumber());
                    patient.setBirthday(updatedPatient.getBirthday());
                },
                () -> {throw new NoPatientFoundException("There is no patient with email: "+email+" to delete!");}
        );
    }

    public void updatePassword(String email, String password) {
        //todo walidacja
        if (patientRepository.containsPatientWithGivenEmail(email)) {
            Optional<Patient> patientOpt = patientRepository.findByEmail(email); //konkretny obiekt pacjenta, któremu zmieniam hasło
            if(patientOpt.isPresent()){
                Patient patient = patientOpt.get();
                patient.setPassword(password);
            }
            //todo else?
        }
    }
}
