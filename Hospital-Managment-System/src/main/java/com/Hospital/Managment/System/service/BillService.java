package com.Hospital.Managment.System.service;

import com.Hospital.Managment.System.models.Bill;
import com.Hospital.Managment.System.repository.BillRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BillService {

    private static final Logger logger = LoggerFactory.getLogger(BillService.class);

    @Autowired
    private BillRepository billRepository;

    public List<Bill> getAllBills() {
        try {
            return billRepository.findAll();
        } catch (Exception e) {
            logger.error("Error fetching all bills: {}", e.getMessage());
            return null;
        }
    }

    public Bill getBillById(Long id) {
        try {
            Optional<Bill> bill = billRepository.findById(id);
            return bill.orElse(null);
        } catch (Exception e) {
            logger.error("Error fetching bill with ID {}: {}", id, e.getMessage());
            return null;
        }
    }

    public Bill createBill(Bill bill) {
        try {
            billRepository.save(bill);
        } catch (Exception e) {
            logger.error("Error creating bill: {}", e.getMessage());
            return null;
        }
        return bill;
    }

    public void deleteBill(Long id) {
        try {
            billRepository.deleteById(id);
        } catch (Exception e) {
            logger.error("Error deleting bill with ID {}: {}", id, e.getMessage());
        }
    }

    public Bill updateBill(Long id, Bill updatedBill) {
        try {
            Optional<Bill> existingBill = billRepository.findById(id);
            if (existingBill.isPresent()) {
                Bill b = existingBill.get();
                b.setAmount(updatedBill.getAmount());
                b.setPatient(updatedBill.getPatient());
                b.setDate(updatedBill.getDate());
                return billRepository.save(b);
            } else {
                logger.error("Bill with ID {} not found", id);
                return null;
            }
        } catch (Exception e) {
            logger.error("Error updating bill: {}", e.getMessage());
            return null;
        }
    }
}
