package com.Hospital.Managment.System.service;

import com.Hospital.Managment.System.models.Doctor;
import com.Hospital.Managment.System.repository.DoctorRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class DoctorService {

    private static final Logger logger = LoggerFactory.getLogger(DoctorService.class);

    @Autowired
    private DoctorRepository doctorRepository;

    public List<Doctor> getAllDoctors() {
        try {
            return doctorRepository.findAll();
        } catch (Exception e) {
            logger.error("Error fetching all doctors: {}", e.getMessage());
            return List.of();
        }
    }

    public Doctor getDoctorById(Long id) {
        try {
            Optional<Doctor> doctor = doctorRepository.findById(id);
            return doctor.orElse(null);
        } catch (Exception e) {
            logger.error("Error fetching doctor with ID {}: {}", id, e.getMessage());
            return null;
        }
    }

    @Transactional
    public Doctor createDoctor(Doctor doctor) {
        try {
            return doctorRepository.save(doctor);
        } catch (Exception e) {
            logger.error("Error creating doctor: {}", e.getMessage());
            return null;
        }
    }

    @Transactional
    public void deleteDoctor(Long id) {
        try {
            doctorRepository.deleteById(id);
        } catch (Exception e) {
            logger.error("Error deleting doctor with ID {}: {}", id, e.getMessage());
        }
    }

    @Transactional
    public Doctor updateDoctor(Long id, Doctor updatedDoctor) {
        try {
            Optional<Doctor> existingDoctor = doctorRepository.findById(id);
            if (existingDoctor.isPresent()) {
                Doctor d = existingDoctor.get();
                d.setName(updatedDoctor.getName());
                d.setSpeciality(updatedDoctor.getSpeciality());
                return doctorRepository.save(d);
            } else {
                logger.error("Doctor with ID {} not found", id);
                return null;
            }
        } catch (Exception e) {
            logger.error("Error updating doctor with ID {}: {}", id, e.getMessage());
            return null;
        }
    }
}