package com.dh.DentalClinicMVC.controller;

import com.dh.DentalClinicMVC.entity.Dentist;
import com.dh.DentalClinicMVC.exception.ResourceNotFoundException;
import com.dh.DentalClinicMVC.service.IDentistService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/odontologos")
public class DentistController {

    private IDentistService iDentistService;

    @Autowired
    public DentistController(IDentistService iDentistService) {
        this.iDentistService = iDentistService;
    }

    // Ver odontologo por ID
    @GetMapping("/{id}")
    public ResponseEntity<Dentist> findById(@PathVariable Long id) {
        Optional<Dentist> dentist = iDentistService.findById(id);

        if(dentist.isPresent()) {
            return ResponseEntity.ok(dentist.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<Dentist> save(@RequestBody Dentist dentist) {
        return ResponseEntity.ok(iDentistService.save(dentist));
    }

    @PutMapping
    public ResponseEntity<String> update(@RequestBody Dentist dentist) {
        Optional<Dentist> dentistToLookFor = iDentistService.findById(dentist.getId());

        if (dentistToLookFor.isPresent()) {
            iDentistService.update(dentist);
            return ResponseEntity.ok("Odontologo actualizado correctamente");
        } else {
            return ResponseEntity.ok().body("El odontólogo no se pudo actualizar");
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) throws ResourceNotFoundException {
            iDentistService.delete(id);
            return ResponseEntity.ok().body("Se elimino el odontologo de id: " + id);
    }

    @GetMapping
    public ResponseEntity<List<Dentist>> findAll() {
        return ResponseEntity.ok(iDentistService.findAll());
    }

    @GetMapping("/registration/{registration}")
    public ResponseEntity<Dentist> findByRegistration(@PathVariable  Integer registration) throws Exception {
        Optional<Dentist> dentist = iDentistService.finByRegistration(registration);

        if(dentist.isPresent()) {
            return ResponseEntity.ok(dentist.get());
        } else {
            throw new Exception("El odontólogo de matricula " + registration + " no se pudo encontrar");
        }
    }
}
