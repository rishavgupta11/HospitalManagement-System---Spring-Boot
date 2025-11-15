package com.Hospital.Managment.System.service;

import com.Hospital.Managment.System.models.Appointment;
import com.Hospital.Managment.System.repository.AppointmentRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class AppointmentService {

    private static final Logger logger = LoggerFactory.getLogger(AppointmentService.class);

    @Autowired
    private AppointmentRepository appointmentRepository;

    public List<Appointment> getAllAppointments() {
        try {
            return appointmentRepository.findAll();
        } catch (Exception e) {
            logger.error("Error fetching all appointments: {}", e.getMessage());
            return List.of();
        }
    }

    public Appointment getAppointmentById(Long id) {
        try {
            Optional<Appointment> appointment = appointmentRepository.findById(id);
            return appointment.orElse(null);
        } catch (Exception e) {
            logger.error("Error fetching appointment with ID {}: {}", id, e.getMessage());
            return null;
        }
    }

    @Transactional
    public Appointment createAppointment(Appointment appointment) {
        try {
            return appointmentRepository.save(appointment);
        } catch (Exception e) {
            logger.error("Error creating appointment: {}", e.getMessage());
            return null;
        }
    }

    @Transactional
    public void deleteAppointment(Long id) {
        try {
            appointmentRepository.deleteById(id);
        } catch (Exception e) {
            logger.error("Error deleting appointment with ID {}: {}", id, e.getMessage());
        }
    }

    @Transactional
    public Appointment updateAppointment(Long id, Appointment updatedAppointment) {
        try {
            Optional<Appointment> existingAppointment = appointmentRepository.findById(id);
            if (existingAppointment.isPresent()) {
                Appointment a = existingAppointment.get();
                a.setDate(updatedAppointment.getDate());
                a.setPatient(updatedAppointment.getPatient());
                a.setDoctor(updatedAppointment.getDoctor());
                return appointmentRepository.save(a);
            } else {
                logger.error("Appointment with ID {} not found", id);
                return null;
            }
        } catch (Exception e) {
            logger.error("Error updating appointment: {}", e.getMessage());
            return null;
        }
    }
}