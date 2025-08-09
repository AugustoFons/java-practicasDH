package com.dh.DentalClinicMVC.repository;

import com.dh.DentalClinicMVC.entity.Dentist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface IDentistRepository extends JpaRepository<Dentist, Long> {

    // Seleccionar los dentistas con matrícula igual a la matrícula recibida en el primer parametro del metodo

    // HQL
    // @Query("SELECT d FROM Dentist d WHERE d.registration = ?1")
    // Optional<Dentist> findByRegistration(Integer registration);

    // JPA
    Optional<Dentist> findByRegistration(Integer registration);
}
