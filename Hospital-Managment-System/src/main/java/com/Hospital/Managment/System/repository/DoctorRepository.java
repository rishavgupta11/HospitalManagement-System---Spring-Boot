package com.Hospital.Managment.System.repository;

import com.Hospital.Managment.System.models.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DoctorRepository extends JpaRepository<Doctor, Long> {
    // Example custom query: find by specialty
    // List<Doctor> findBySpecialty(String specialty);
}
