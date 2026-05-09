package com.schedula.service;

import com.schedula.dto.EventRequest;
import com.schedula.dto.EventResponse;
import com.schedula.model.Event;
import com.schedula.model.User;
import com.schedula.repository.EventRepository;
import com.schedula.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class EventService {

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

    private EventResponse mapToResponse(Event event) {
        EventResponse response = new EventResponse();
        response.setEventId(event.getEventId());
        response.setEventName(event.getEventName());
        response.setEventDate(event.getEventDate());
        response.setEventTime(event.getEventTime());
        response.setEventLocation(event.getEventLocation());
        response.setDescription(event.getDescription());
        response.setCreatedBy(event.getCreatedBy().getUsername());
        return response;
    }

    public EventResponse createEvent(EventRequest request) {
        User loggedInUser = getLoggedInUser();

        Event event = new Event();
        event.setEventName(request.getEventName());
        event.setEventDate(request.getEventDate());
        event.setEventTime(request.getEventTime());
        event.setEventLocation(request.getEventLocation());
        event.setDescription(request.getDescription());
        event.setCreatedBy(loggedInUser);

        Event saved = eventRepository.save(event);
        return mapToResponse(saved);
    }

    public List<EventResponse> getAllEvents() {
        return eventRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public EventResponse getEventById(int id) {
        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Event not found"));
        return mapToResponse(event);
    }

    public EventResponse updateEvent(int id, EventRequest request) {
        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Event not found"));

        User loggedInUser = getLoggedInUser();
        if (event.getCreatedBy().getUserId() != loggedInUser.getUserId()) {
            throw new RuntimeException("You can only update your own events");
        }

        event.setEventName(request.getEventName());
        event.setEventDate(request.getEventDate());
        event.setEventTime(request.getEventTime());
        event.setEventLocation(request.getEventLocation());
        event.setDescription(request.getDescription());

        Event updated = eventRepository.save(event);
        return mapToResponse(updated);
    }

    public String deleteEvent(int id) {
        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Event not found"));

        User loggedInUser = getLoggedInUser();
        if (event.getCreatedBy().getUserId() != loggedInUser.getUserId()) {
            throw new RuntimeException("You can only delete your own events");
        }

        eventRepository.delete(event);
        return "Event deleted successfully";
    }

    public List<EventResponse> getMyEvents() {
        User loggedInUser = getLoggedInUser();
        return eventRepository.findByCreatedBy_UserId(loggedInUser.getUserId())
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
}