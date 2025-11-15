package com.Hospital.Managment.System.repository;

import com.Hospital.Managment.System.models.Bill;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BillRepository extends JpaRepository<Bill, Long> {
    // You can add custom queries here if needed, e.g. findByPatientId
}
