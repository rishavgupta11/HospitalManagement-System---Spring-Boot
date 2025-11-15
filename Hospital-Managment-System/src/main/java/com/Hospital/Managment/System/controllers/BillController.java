package com.Hospital.Managment.System.controllers;

import com.Hospital.Managment.System.models.Bill;
import com.Hospital.Managment.System.service.BillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/bills")
public class BillController {

    @Autowired
    private BillService billService;

    @GetMapping
    public List<Bill> getAllBills() {
        System.out.println("Fetching the bills");
        return billService.getAllBills();
    }

    @PostMapping
    public Bill createBill(@RequestBody Bill bill) {
        System.out.println("Creating bill");
        return billService.createBill(bill);
    }

    @GetMapping("/{id}")
    public Bill getBillById(@PathVariable Long id) {
        System.out.println("Fetching bill by ID: " + id);
        Bill bill = billService.getBillById(id);
        if(bill == null) {
            // Optional: Handle not found (e.g., throw new ResponseStatusException(404, "Bill not found"));
        }
        return bill;
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBill(@PathVariable Long id) {
        System.out.println("Deleting bill with ID: " + id);
        billService.deleteBill(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public Bill updateBill(@PathVariable Long id, @RequestBody Bill updatedBill) {
        System.out.println("Updating bill with ID: " + id);
        Bill bill = billService.updateBill(id, updatedBill);
        if (bill == null) {
            // Optional: Handle not found (e.g., throw new ResponseStatusException(404, "Bill not found"));
        }
        return bill;
    }
}
