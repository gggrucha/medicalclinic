package com.gggrucha.github.medicalclinic.patient;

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
    Patient findByEmail(@PathVariable String email) { //taka sama nazwa zmiennej jak pathvariable, w innym wypadku trzeba zrobic PV("nazwa")
        return patientService.findByEmail(email);
    }

    @GetMapping
    Set<Patient> findAllPatients(){
        return patientService.findAllPatients();
    }

    @PostMapping //post
    @ResponseStatus(HttpStatus.CREATED)
    Patient addPatient(@RequestBody Patient patient) { //todo będzie zwrócony patient zamiast voida !!!!!!!!!!!!!!!!! w każdych
        //todo wstępna walidacja danych
        patientService.addPatient(patient);
        return patient;
    }

    @DeleteMapping("/{email}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void deletePatient(@PathVariable String email) throws Exception { //todo ROZKMINA: czy to może być void?
        patientService.deletePatientByEmail(email);
    } //todo exception handling

    @PutMapping("/{email}") //wybrałem put, ponieważ jest idempotentny, w przeciwieństwie do patch
    Patient updatePatient(@PathVariable String email, @RequestBody Patient updatedPatient) { //todo będzie kiedyś sprawdzanie czy poprawne w @RequestBody -> czy wszystkie dane znajdują się w body żądania http
        System.out.println(updatedPatient.getEmail() + updatedPatient.getFirstName());
        try {
            patientService.updatePatient(email, updatedPatient);
        } catch (Exception e) {
            throw new RuntimeException(e); //todo zerknąć na tą obsługę błędu
        }
        return updatedPatient;
    }

    @PatchMapping("/{email}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void updatePassword(@PathVariable String email, @RequestBody ChangePasswordCommand command) { //todo zastanowić się nad tym czy void w tej sytuacji jest ok
        patientService.updatePassword(email, command.password());
    }
}
