package dev.emaaraya.springBootIA.handlers.commands;

import java.time.LocalDateTime;
import java.util.UUID;

public interface ScheduleAppointmentHandler {

    Result handle(Command command);

    record Command(UUID patientId, LocalDateTime dateTime, String reason) {}

    sealed interface Result permits Result.Scheduled, Result.SlotUnavailable {
        record Scheduled(UUID id, UUID patientId, LocalDateTime dateTime, String reason) implements Result {}
        record SlotUnavailable(LocalDateTime dateTime) implements Result {}
    }
}