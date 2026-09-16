package dev.emaaraya.springBootIA.handlers.queries;

import dev.emaaraya.springBootIA.handlers.AppointmentInMemoryStore;
import dev.emaaraya.springBootIA.persistence.repository.AppointmentRepository;
import org.springframework.stereotype.Component;

import java.util.Optional;
@Component
public class GetAppointmentByIdHandlerImpl implements GetAppointmentByIdHandler {

    private final AppointmentRepository repository;

    public GetAppointmentByIdHandlerImpl(AppointmentRepository repository) {
        this.repository = repository;
    }

    @Override
    public Result handle(Query query) {
        return repository.findById(query.id())
                .<Result>map(a ->
                        new Result.Found(a.getId(), a.getPatientId(), a.getDateTime(), a.getReason())
                )
                .orElseGet(() -> new Result.NotFound(query.id()));
    }
}