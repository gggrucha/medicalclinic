package com.gggrucha.medicalclinic.patient;

import com.gggrucha.medicalclinic.patient.dto.CreatePatientRequest;
import com.gggrucha.medicalclinic.patient.dto.PatientDTO;
import com.gggrucha.medicalclinic.patient.dto.UpdatePatientRequest;
import com.gggrucha.medicalclinic.patient.exceptions.NoPatientFoundException;
import com.gggrucha.medicalclinic.patient.exceptions.PatientAlreadyInDatabaseException;
import com.gggrucha.medicalclinic.patient.exceptions.PatientContainsWrongDataException;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class PatientService {
    private final PatientRepository patientRepository;
    //Walidacja na poziomie serwisu jest wskazana względem walidacji w repo
    //np. czy email jest zajęty

    public PatientDTO findByEmail(String email) {
        return patientRepository
                .findByEmail(email)
                .orElseThrow(() -> new NoPatientFoundException("Patient with given email" + email + " not found"))
                .toDto();
    }

    public Set<PatientDTO> findAllPatients() {
        return patientRepository
                .findAllPatients()
                .stream()
                .map(Patient::toDto)
                .collect(Collectors.toSet());
    }

    public PatientDTO addPatient(CreatePatientRequest patientRequest) {
        //todo szczegółowa walidacja danych

        //sprawdzenie czy git
        if (patientRepository.containsPatientWithGivenEmail(patientRequest.email())){
            throw new PatientAlreadyInDatabaseException("The patient with email: "+patientRequest.email()+" already exists!");
        }
        if (!patientRequest.dataIsOk()) {
            throw new PatientContainsWrongDataException("Patient with email"+ patientRequest.email() +" contains wrong data");
        }
        //mapowanie
        Patient patient = PatientMapper.toPatient(patientRequest);
        //przekazanie do repo
        return patientRepository.addPatient(patient).toDto(); //repo chce encję
    }

    public Patient deletePatientByEmail(String email) {
        if(patientRepository.containsPatientWithGivenEmail(email)){ //todo jakby się uprzeć to serwis i repo sprawdzają dwa razy czy dany pacjent się znajduje, ale czy to źle?
            return patientRepository.deletePatientByEmail(email);
        }
        else {
            throw new NoPatientFoundException("There is no patient to delete with email: "+email);
        }
    }

    public PatientDTO updatePatient(String email, UpdatePatientRequest updatedPatient) throws NoPatientFoundException {
        Optional<Patient> patientOptional = patientRepository.findByEmail(email);

        //todo na miliard procent da się to lepiej napisać!!
        if(patientOptional.isPresent()){
            Patient patient = patientOptional.get();

            if (updatedPatient.idCardNo()!=null) {
                patient.setIdCardNo(updatedPatient.idCardNo());
            }
            if (updatedPatient.firstName()!=null) {
                patient.setFirstName(updatedPatient.firstName());
            }
            if (updatedPatient.lastName()!=null) {
                patient.setLastName(updatedPatient.lastName());
            }
            if (updatedPatient.phoneNumber()!=null) {
                patient.setPhoneNumber(updatedPatient.phoneNumber());
            }
            if (updatedPatient.birthday()!=null) {
                patient.setBirthday(updatedPatient.birthday());
            }
            return PatientMapper.toPatientDTO(patient);
        }
        else {
            throw new NoPatientFoundException("There is no patient with email: "+email+" to update!");
        }
    }

    public void updatePassword(String email, String password) {
        //miejsce w którym będzie kiedyś walidacja hasła
        if (patientRepository.containsPatientWithGivenEmail(email)) {
            Optional<Patient> patientOpt = patientRepository.findByEmail(email); //konkretny obiekt pacjenta, któremu zmieniam hasło
            if(patientOpt.isPresent()) {
                Patient patient = patientOpt.get();
                patient.setPassword(password);
            }
            else {
                throw new NoPatientFoundException("There is no patient with email: "+email+" to update password");
            }
        }
    }
}
