package dev.emaaraya.springBootIA.handlers.commands;

import dev.emaaraya.springBootIA.api.responses.AppointmentResponse;
import dev.emaaraya.springBootIA.handlers.commands.ScheduleAppointmentHandler;
import dev.emaaraya.springBootIA.handlers.AppointmentInMemoryStore;
import org.springframework.stereotype.Component;

import java.util.UUID;


@Component
public class ScheduleAppointmentHandlerImpl implements ScheduleAppointmentHandler {

    private final AppointmentInMemoryStore store;

    public ScheduleAppointmentHandlerImpl(AppointmentInMemoryStore store) {
        this.store = store;
    }

    @Override
    public Result handle(Command command) {
        //validation
        if (store.existsByDateTime(command.dateTime())) {
            return new Result.SlotUnavailable(command.dateTime());
        }

        UUID id = UUID.randomUUID();

        store.save(new AppointmentResponse(
                id,
                command.patientId(),
                command.dateTime(),
                command.reason()
        ));

        return new Result.Scheduled(
                id,
                command.patientId(),
                command.dateTime(),
                command.reason()
        );
    }
}