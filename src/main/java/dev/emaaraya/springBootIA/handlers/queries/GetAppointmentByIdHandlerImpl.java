package dev.emaaraya.springBootIA.handlers.queries;

import dev.emaaraya.springBootIA.handlers.AppointmentInMemoryStore;
import org.springframework.stereotype.Component;

import java.util.Optional;
@Component
public class GetAppointmentByIdHandlerImpl implements GetAppointmentByIdHandler {

    private final AppointmentInMemoryStore store;

    public GetAppointmentByIdHandlerImpl(AppointmentInMemoryStore store) {
        this.store = store;
    }

    @Override
    public Result handle(Query query) {
        return Optional.ofNullable(store.findById(query.id()))
                .<Result>map(a -> new Result.Found(
                        a.id(),
                        a.patientId(),
                        a.dateTime(),
                        a.reason()
                ))
                .orElseGet(() -> new Result.NotFound(query.id()));
    }
}