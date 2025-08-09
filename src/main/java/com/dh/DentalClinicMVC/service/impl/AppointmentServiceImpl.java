package com.dh.DentalClinicMVC.service.impl;
import com.dh.DentalClinicMVC.dto.AppointmentDTO;
import com.dh.DentalClinicMVC.entity.Appointment;
import com.dh.DentalClinicMVC.entity.Dentist;
import com.dh.DentalClinicMVC.entity.Patient;
import com.dh.DentalClinicMVC.exception.ResourceNotFoundException;
import com.dh.DentalClinicMVC.repository.IAppointmentRepository;
import com.dh.DentalClinicMVC.service.IAppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class AppointmentServiceImpl implements IAppointmentService {

    private IAppointmentRepository appointmentRepository;

    @Autowired
    public AppointmentServiceImpl(IAppointmentRepository appointmentRepository) {
        this.appointmentRepository = appointmentRepository;
    }

    @Override
    public AppointmentDTO save(AppointmentDTO appointmentDTO) {
        //mapear nuestras entidades como DTO a mano
        //instanciar una entidad de turno
        Appointment appointmentEntity = new Appointment();

        //instanciar un paciente
        Patient patientEntity = new Patient();
        patientEntity.setId(appointmentDTO.getPatient_id());

        //instanciar un odontólogo
        Dentist dentistEntity = new Dentist();
        dentistEntity.setId(appointmentDTO.getDentist_id());

        //seteamos el paciente y el odontólogo a nuestra entidad turno
        appointmentEntity.setPatient(patientEntity);
        appointmentEntity.setDentist(dentistEntity);

        //convertir el string del turnoDto que es la fecha a LocalDate
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate date = LocalDate.parse(appointmentDTO.getDate(), formatter);

        //setear la fecha
        appointmentEntity.setDate(date);

        //persistir en la BD
        appointmentRepository.save(appointmentEntity);

        //vamos a trabajar con el DTO que debemos devolver
        //generar una instancia de turno DTO
        AppointmentDTO appointmentDTOToReturn = new AppointmentDTO();

        //le seteamos los datos de la entidad que persistimos
        appointmentDTOToReturn.setId(appointmentEntity.getId());
        appointmentDTOToReturn.setDate(appointmentEntity.getDate().toString());
        appointmentDTOToReturn.setDentist_id(appointmentEntity.getDentist().getId());
        appointmentDTOToReturn.setPatient_id(appointmentEntity.getPatient().getId());

        return appointmentDTOToReturn;
    }

    @Override
    public Optional<AppointmentDTO> findById(Long id) throws ResourceNotFoundException {
        // Buscar entidad por id en la base de datos
        Optional<Appointment> appointmentToLookFor = appointmentRepository.findById(id);

        Optional<AppointmentDTO> appointmentDTO;

        if (appointmentToLookFor.isPresent()) {
            // Recuperamos la entidad que se encontró y la guardamos
            Appointment appointment = appointmentToLookFor.get();

            // Crear instancia DTO para devolver
            AppointmentDTO appointmentToReturn = new AppointmentDTO();
            appointmentToReturn.setId((appointment.getId()));
            appointmentToReturn.setPatient_id(appointment.getPatient().getId());
            appointmentToReturn.setDentist_id(appointment.getDentist().getId());
            appointmentToReturn.setDate(appointment.getDate().toString());

            // Devolvemos el DTO
            appointmentDTO = Optional.of(appointmentToReturn);
            return appointmentDTO;


        } else {
            throw new ResourceNotFoundException("No se encuentra el turno con id " + id);
        }

    }

    @Override
    public AppointmentDTO update(AppointmentDTO appointmentDTO) throws Exception {

        //chequeo que el turno a actualizar exista
        if(appointmentRepository.findById(appointmentDTO.getId()).isPresent()) {

            //buscar la entidad en la BD
            Optional<Appointment> appointmentEntity = appointmentRepository.findById(appointmentDTO.getId());

            //instanciar un paciente
            Patient patientEntity = new Patient();
            patientEntity.setId(appointmentDTO.getPatient_id());

            //instanciar un odontólogo
            Dentist dentistEntity = new Dentist();
            dentistEntity.setId(appointmentDTO.getDentist_id());

            //seteamos el paciente y el odontólogo a nuestra entidad turno
            appointmentEntity.get().setPatient(patientEntity);
            appointmentEntity.get().setDentist(dentistEntity);

            //convertir el string del turnoDto que es la fecha a LocalDate
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            LocalDate date = LocalDate.parse(appointmentDTO.getDate(), formatter);

            //setear la fecha
            appointmentEntity.get().setDate(date);

            //persistir en la BD
            appointmentRepository.save(appointmentEntity.get());

            //vamos a trabajar sobre la respuesta (dto) a devolver
            AppointmentDTO appointmentDTOToReturn = new AppointmentDTO();
            appointmentDTOToReturn.setId(appointmentEntity.get().getId());
            appointmentDTOToReturn.setPatient_id(appointmentEntity.get().getPatient().getId());
            appointmentDTOToReturn.setDentist_id(appointmentEntity.get().getDentist().getId());
            appointmentDTOToReturn.setDate(appointmentEntity.get().getDate().toString());

            return appointmentDTOToReturn;
        } else {
            throw new Exception("No se pudo actualizar el turno");
        }
    }

    @Override
    public Optional<AppointmentDTO> delete(Long id) throws ResourceNotFoundException {
        // Buscar entidad por ID en la db y guardarla
        Optional<Appointment> appointmentToLookFor = appointmentRepository.findById(id);
        Optional<AppointmentDTO> appointmentDTO;

         if(appointmentToLookFor.isPresent()) {
             // Si existe, recuperar y guardar.
             Appointment appointment = appointmentToLookFor.get();

             // Eliminar entidad
             AppointmentDTO appointmentDTOToReturn = new AppointmentDTO();
             appointmentDTOToReturn.setId((appointment.getId()));
             appointmentDTOToReturn.setDentist_id(appointment.getDentist().getId());
             appointmentDTOToReturn.setPatient_id(appointment.getPatient().getId());
             appointmentDTOToReturn.setDate(appointment.getDate().toString());

             appointmentDTO = Optional.of(appointmentDTOToReturn);
             return appointmentDTO;

         } else {
             // Lanzar exception
             throw new ResourceNotFoundException("El turno con id " + id + " no se encontro");
         }
    }

    @Override
    public List<AppointmentDTO> findAll() {
        // Traemos las entidades de la DB y las guardamos en una lista
        List<Appointment> appointments = appointmentRepository.findAll();
        List<AppointmentDTO> appointmentDTOS = new ArrayList<>();

        // Recorremos la lista de entidades y las convertimos a DTO
        for (Appointment appointment: appointments) {
            appointmentDTOS.add(new AppointmentDTO(appointment.getId(),appointment.getPatient().getId(),
                    appointment.getDentist().getId(), appointment.getDate().toString()));
        }
        return appointmentDTOS;
    }
}
