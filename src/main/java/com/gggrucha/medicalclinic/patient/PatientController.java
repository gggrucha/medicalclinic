package com.gggrucha.medicalclinic.patient;

import com.gggrucha.medicalclinic.patient.dto.*;
import com.gggrucha.medicalclinic.patient.dto.ChangePasswordCommand;
import com.gggrucha.medicalclinic.patient.dto.CreatePatientRequest;
import com.gggrucha.medicalclinic.patient.dto.PatientDTO;
import com.gggrucha.medicalclinic.patient.dto.UpdatePatientRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.Set;

@RestController
@RequestMapping("/patients")
@RequiredArgsConstructor
public class PatientController {

    private final PatientService patientService;

    @GetMapping("/{email}")
    public PatientDTO findByEmail(@PathVariable String email) {
        return patientService.findByEmail(email);
    }

    @GetMapping
    public Set<PatientDTO> findAllPatients() {
        return patientService.findAllPatients();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PatientDTO addPatient(@RequestBody CreatePatientRequest patientRequest) {
        return patientService.addPatient(patientRequest);
    }

    @DeleteMapping("/{email}")
    public PatientDTO deletePatient(@PathVariable String email) {
        return patientService.deletePatientByEmail(email);
    }

    @PutMapping("/{email}")
    @ResponseStatus(HttpStatus.CREATED)
    public PatientDTO updatePatient(@PathVariable String email, @RequestBody UpdatePatientRequest updatedPatient) {
        return patientService.updatePatient(email, updatedPatient);
    }

    @PatchMapping("/{email}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void updatePassword(@PathVariable String email, @RequestBody ChangePasswordCommand command) {
        patientService.updatePassword(email, command.password());
    }
}
