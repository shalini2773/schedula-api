package com.schedula.service;

import com.schedula.model.Event;
import com.schedula.model.Registration;
import com.schedula.model.User;
import com.schedula.repository.EventRepository;
import com.schedula.repository.RegistrationRepository;
import com.schedula.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class RegistrationService {

    @Autowired
    private RegistrationRepository registrationRepository;

    @Autowired
    private EventRepository eventRepository;

    @Autowired
    private UserRepository userRepository;

    private User getLoggedInUser() {
        String username = SecurityContextHolder.getContext()
                .getAuthentication().getName();
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    public String registerForEvent(int eventId) {
        User loggedInUser = getLoggedInUser();

        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new RuntimeException("Event not found"));

        boolean alreadyRegistered = registrationRepository
                .findByEvent_EventIdAndUser_UserId(eventId, loggedInUser.getUserId())
                .isPresent();

        if (alreadyRegistered) {
            throw new RuntimeException("You are already registered for this event");
        }

        Registration registration = new Registration();
        registration.setEvent(event);
        registration.setUser(loggedInUser);
        registration.setStatus("REGISTERED");

        registrationRepository.save(registration);
        return "Successfully registered for event: " + event.getEventName();
    }

    public String cancelRegistration(int eventId) {
        User loggedInUser = getLoggedInUser();

        Registration registration = registrationRepository
                .findByEvent_EventIdAndUser_UserId(eventId, loggedInUser.getUserId())
                .orElseThrow(() -> new RuntimeException("Registration not found"));

        registration.setStatus("CANCELLED");
        registrationRepository.save(registration);
        return "Registration cancelled for event: " + registration.getEvent().getEventName();
    }

    public List<Registration> getEventRegistrations(int eventId) {
        return registrationRepository.findByEvent_EventId(eventId);
    }

    public List<Registration> getMyRegistrations() {
        User loggedInUser = getLoggedInUser();
        return registrationRepository.findByUser_UserId(loggedInUser.getUserId());
    }
}
