package dev.emaaraya.springBootIA.handlers;


import dev.emaaraya.springBootIA.api.responses.AppointmentResponse;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class AppointmentInMemoryStore {
    private final Map<UUID, AppointmentResponse> appointments = new ConcurrentHashMap<>();

    // save
    public void save(AppointmentResponse appointment) {
        appointments.put(appointment.id(), appointment);
    }

    // findById
    public AppointmentResponse findById(UUID id) {
        return appointments.get(id);
    }

    // existsByDateTime
    public boolean existsByDateTime(LocalDateTime dateTime) {
        return appointments.values().stream()
                .anyMatch(appointment -> appointment.dateTime().equals(dateTime));
    }
}