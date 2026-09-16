package dev.emaaraya.springBootIA.handlers.commands;

import dev.emaaraya.springBootIA.api.responses.AppointmentResponse;
import dev.emaaraya.springBootIA.handlers.commands.ScheduleAppointmentHandler;
import dev.emaaraya.springBootIA.handlers.AppointmentInMemoryStore;
import dev.emaaraya.springBootIA.persistence.model.AppointmentEntity;
import dev.emaaraya.springBootIA.persistence.repository.AppointmentRepository;
import dev.emaaraya.springBootIA.providers.NotificationProvider;
import org.springframework.stereotype.Component;

import java.util.UUID;


@Component
public class ScheduleAppointmentHandlerImpl implements ScheduleAppointmentHandler {

    private final AppointmentRepository repository;
    private final NotificationProvider notificationProvider;

    public ScheduleAppointmentHandlerImpl(AppointmentRepository repository, NotificationProvider notificationProvider) {
        this.repository = repository;
        this.notificationProvider = notificationProvider;
    }

    @Override
    public Result handle(Command command) {
        //validation
        if (repository.existsByDateTime(command.dateTime())) {
            return new Result.SlotUnavailable(command.dateTime());
        }



        var saved = repository.save(new AppointmentEntity(
                command.patientId(),
                command.dateTime(),
                command.reason()
        ));

        notificationProvider.notifySchedule(new NotificationProvider.Confirmation(saved.getId(), command.patientId(), command.dateTime())
        );
        return new Result.Scheduled(
                saved.getId(),
                saved.getPatientId(),
                saved.getDateTime(),
                saved.getReason()
        );
    }
}