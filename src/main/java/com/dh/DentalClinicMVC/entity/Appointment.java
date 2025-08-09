package com.dh.DentalClinicMVC.entity;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity // La entidad se mapea a una tabla en la base de datos
@Table(name = "appointments") // Se le asigna un nombre a la tabla
public class Appointment {

    @Id // Define este campo como la clave primaria de la tabla
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Hace que el ID se genere automáticamente (autoincremental)
    @Column(name = "appointment_id") // Le asigna un nombre a la columna
    private Long id;

    // Muchos turnos para un paciente
    @ManyToOne
    private Patient patient;

    // Muchos turnos para un dentista
    @ManyToOne
    private Dentist dentist;

    @Column(name = "date")
    private LocalDate date;

    public Appointment() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    public Dentist getDentist() {
        return dentist;
    }

    public void setDentist(Dentist dentist) {
        this.dentist = dentist;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }
}
