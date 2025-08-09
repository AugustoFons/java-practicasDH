/*package com.dh.DentalClinicMVC.controller;
import com.dh.DentalClinicMVC.model.Dentist;
import com.dh.DentalClinicMVC.model.Patient;
import com.dh.DentalClinicMVC.service.impl.PatientServiceImpl;
import com.dh.DentalClinicMVC.service.impl.DentistServiceImpl;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/inicio")
public class IndexController {

    private final PatientServiceImpl patientServiceImpl;

    private final DentistServiceImpl dentistServiceImpl;

    public IndexController(PatientServiceImpl patientServiceImpl, DentistServiceImpl dentistServiceImpl) {
        this.patientServiceImpl = patientServiceImpl;
        this.dentistServiceImpl = dentistServiceImpl;
    }

    // ejemplo: http://localhost:8080/patient?email=augustofons@gmail.com
    @GetMapping
    public String findPatientByEmail(Model model, @RequestParam("email") String email, @RequestParam("id") Integer id) {
        Patient patient = patientServiceImpl.findByEmail(email);

        Dentist dentist = dentistServiceImpl.findById(id);
        model.addAttribute("patientName", patient.getName());
        model.addAttribute("patientLastName", patient.getLastName());

        model.addAttribute("dentistName", dentist.getName());
        model.addAttribute("dentistLastName", dentist.getLastName());
        model.addAttribute("registration", dentist.getRegistration());

        return "inicio";
    };
}*/
