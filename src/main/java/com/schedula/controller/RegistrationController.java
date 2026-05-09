package com.schedula.controller;

import com.schedula.model.Registration;
import com.schedula.service.RegistrationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/registrations")
public class RegistrationController {

    @Autowired
    private RegistrationService registrationService;

    @PostMapping("/{eventId}")
    public ResponseEntity<String> registerForEvent(
            @PathVariable int eventId) {
        return ResponseEntity.ok(
            registrationService.registerForEvent(eventId));
    }

    @PutMapping("/cancel/{eventId}")
    public ResponseEntity<String> cancelRegistration(
            @PathVariable int eventId) {
        return ResponseEntity.ok(
            registrationService.cancelRegistration(eventId));
    }

    @GetMapping("/event/{eventId}")
    public ResponseEntity<List<Registration>> getEventRegistrations(
            @PathVariable int eventId) {
        return ResponseEntity.ok(
            registrationService.getEventRegistrations(eventId));
    }

    @GetMapping("/my-registrations")
    public ResponseEntity<List<Registration>> getMyRegistrations() {
        return ResponseEntity.ok(
            registrationService.getMyRegistrations());
    }
}
