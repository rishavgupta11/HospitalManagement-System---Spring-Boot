package com.Hospital.Managment.System.controllers;

import com.Hospital.Managment.System.models.Appointment;
import com.Hospital.Managment.System.service.AppointmentService;
import com.Hospital.Managment.System.service.WebhookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/appointments")
public class AppointmentController {

    @Autowired
    private AppointmentService appointmentService;

    @Autowired
    private WebhookService webhookService;

    @GetMapping
    public List<Appointment> getAllAppointments() {
        System.out.println("Fetching all appointments");
        return appointmentService.getAllAppointments();
    }

    @PostMapping
    public Appointment createAppointment(@RequestBody Appointment appointment) {
        System.out.println("Creating appointment");

        // Prepare the webhook payload
        Map<String, Object> payload = new HashMap<>();
        payload.put("appointmentId", appointment.getId());
        payload.put("patientId", appointment.getPatient());
        payload.put("doctorId", appointment.getDoctor());
        payload.put("appointmentDate", appointment.getDate());

        // Send the webhook
        String webhookUrl = "http://localhost:8080/webhook"; // replace with your actual webhook url
        webhookService.sendWebhook(webhookUrl, payload);

        return appointmentService.createAppointment(appointment);
    }

    @GetMapping("/{id}")
    public Appointment getAppointmentById(@PathVariable Long id) {
        System.out.println("Fetching appointment by ID: " + id);
        Appointment appointment = appointmentService.getAppointmentById(id);
        if (appointment == null) {
            // Optional: throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Appointment not found");
        }
        return appointment;
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAppointment(@PathVariable Long id) {
        System.out.println("Deleting appointment with ID: " + id);
        appointmentService.deleteAppointment(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public Appointment updateAppointment(@PathVariable Long id, @RequestBody Appointment updatedAppointment) {
        System.out.println("Updating appointment with ID: " + id);
        Appointment appointment = appointmentService.updateAppointment(id, updatedAppointment);
        if (appointment == null) {
            // Optional: throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Appointment not found");
        }
        return appointment;
    }
}
