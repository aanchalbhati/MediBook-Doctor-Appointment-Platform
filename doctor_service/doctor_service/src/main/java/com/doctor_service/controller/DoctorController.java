package com.doctor_service.controller;

import com.doctor_service.entity.Doctor;
import com.doctor_service.entity.DoctorAppointmentSchedule;
import com.doctor_service.entity.TimeSlots;
import com.doctor_service.repository.DoctorRepository;
import org.apache.hc.core5.http.HttpStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/doctor")
public class DoctorController {


    @Autowired
    private DoctorRepository doctorRepository;


    // Save doctor with schedule and slots
    @PostMapping("/create-profile")
    public ResponseEntity<Doctor> createDoctor(@RequestBody Doctor doctor) {
        // http://localhost:8080/api/doctor/create-profile
        // set doctor reference inside schedules
        if (doctor.getAppointmentSchedules() != null) {
            for (DoctorAppointmentSchedule schedule : doctor.getAppointmentSchedules()) {
                schedule.setDoctor(doctor);

                if (schedule.getTimeSlots() != null) {
                    for (TimeSlots slots : schedule.getTimeSlots()) {

                        slots.setDoctorAppointmentSchedule(schedule);
                    }
                }
                ;
            }

            Doctor savedDoctor = doctorRepository.save(doctor);
            return new ResponseEntity<>(savedDoctor, HttpStatusCode.valueOf(HttpStatus.SC_CREATED));
        }
        return null;
    }
}





