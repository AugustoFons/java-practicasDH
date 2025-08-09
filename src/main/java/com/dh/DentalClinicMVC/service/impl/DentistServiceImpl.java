package com.dh.DentalClinicMVC.service.impl;
import com.dh.DentalClinicMVC.entity.Dentist;
import com.dh.DentalClinicMVC.exception.ResourceNotFoundException;
import com.dh.DentalClinicMVC.repository.IDentistRepository;
import com.dh.DentalClinicMVC.service.IDentistService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class DentistServiceImpl implements IDentistService {

    private IDentistRepository dentistRepository;

    @Autowired
    public DentistServiceImpl(IDentistRepository dentistRepository) {
        this.dentistRepository = dentistRepository;
    }

    @Override
    public Dentist save(Dentist dentist) { // Metodo definido en la interfaz IDentistService
        return dentistRepository.save(dentist); // Metodo de JpaRepository para guardar la entidad en la base de datos
    }

    @Override
    public Optional<Dentist> findById(Long id) {
        return dentistRepository.findById(id);
    }

    @Override
    public void update(Dentist dentist) {
        dentistRepository.save(dentist);
    }

    @Override
    public void delete(Long id) throws ResourceNotFoundException {
        // Buscar por id
        Optional<Dentist> dentistToLookFor = dentistRepository.findById(id);

        if(dentistToLookFor.isPresent()) {
            dentistRepository.delete(dentistToLookFor.get());
        } else {
            throw new ResourceNotFoundException("El odontólogo con id " + id + " no se encontro");
        }
        dentistRepository.deleteById(id);
    }

    @Override
    public List<Dentist> findAll() {
        return dentistRepository.findAll();
    }

    @Override
    public Optional<Dentist> finByRegistration(Integer registration) {
        return dentistRepository.findByRegistration(registration);
    }
}
