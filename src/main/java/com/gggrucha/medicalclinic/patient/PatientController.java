package com.gggrucha.medicalclinic.patient;

import com.gggrucha.github.medicalclinic.patient.dto.*;
import com.gggrucha.medicalclinic.patient.dto.ChangePasswordCommand;
import com.gggrucha.medicalclinic.patient.dto.CreatePatientRequest;
import com.gggrucha.medicalclinic.patient.dto.PatientDTO;
import com.gggrucha.medicalclinic.patient.dto.UpdatePatientRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController //kontroler, który przestrzega zasad rest
@RequestMapping("/patients") //ścieżka dla wszystkich endpointów
@RequiredArgsConstructor //tylko dla pól final
public class PatientController {

    private final PatientService patientService;

    @GetMapping("/{email}")
    PatientDTO findByEmail(@PathVariable String email) {
        return patientService.findByEmail(email);
    }

    @GetMapping
    Set<Patient> findAllPatients() {
        return patientService.findAllPatients();
    }

    @PostMapping //post
    @ResponseStatus(HttpStatus.CREATED)
    PatientDTO addPatient(@RequestBody CreatePatientRequest patientRequest) { //todo czy zwracanie czegoś co ma w nazwie request jest ok?
        //todo wstępna walidacja danych
//        patientService.addPatient(patientRequest);
        return patientService.addPatient(patientRequest);
    }

    @DeleteMapping("/{email}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    Patient deletePatient(@PathVariable String email) throws Exception { //todo ROZKMINA: czy to może być void?
        return patientService.deletePatientByEmail(email);
    } //todo exception handling

    @PutMapping("/{email}") //wybrałem put, ponieważ jest idempotentny, w przeciwieństwie do patch
    //todo STATUS!!!!!
    PatientDTO updatePatient(@PathVariable String email, @RequestBody UpdatePatientRequest updatedPatient) { //todo będzie kiedyś sprawdzanie czy poprawne w @RequestBody -> czy wszystkie dane znajdują się w body żądania http
//        System.out.println(updatedPatient);
//        System.out.println(updatedPatient.email() + updatedPatient.firstName());
        try {
            return patientService.updatePatient(email, updatedPatient);
        } catch (Exception e) {
            throw new RuntimeException(e); //todo zerknąć na tą obsługę błędu
        }
//        return updatedPatient;
    }

    @PatchMapping("/{email}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void updatePassword(@PathVariable String email, @RequestBody ChangePasswordCommand command) { //todo zastanowić się nad tym czy void w tej sytuacji jest ok
        patientService.updatePassword(email, command.password());
    }
}
