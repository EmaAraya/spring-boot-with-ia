package dev.emaaraya.springBootIA.handlers.commands;

import dev.emaaraya.springBootIA.api.responses.AppointmentResponse;
import dev.emaaraya.springBootIA.handlers.commands.ScheduleAppointmentHandler;
import dev.emaaraya.springBootIA.handlers.AppointmentInMemoryStore;
import dev.emaaraya.springBootIA.providers.NotificationProvider;
import org.springframework.stereotype.Component;

import java.util.UUID;


@Component
public class ScheduleAppointmentHandlerImpl implements ScheduleAppointmentHandler {

    private final AppointmentInMemoryStore store;
    private final NotificationProvider notificationProvider;

    public ScheduleAppointmentHandlerImpl(AppointmentInMemoryStore store, NotificationProvider notificationProvider) {
        this.store = store;
        this.notificationProvider = notificationProvider;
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
        notificationProvider.notifySchedule(new NotificationProvider.Confirmation(id, command.patientId(), command.dateTime())
        );
        return new Result.Scheduled(
                id,
                command.patientId(),
                command.dateTime(),
                command.reason()
        );
    }
}