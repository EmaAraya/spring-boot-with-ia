package dev.emaaraya.springBootIA.api.controllers;

import dev.emaaraya.springBootIA.api.requests.CreateAppointmentRequest;
import dev.emaaraya.springBootIA.api.responses.AppointmentResponse;
import dev.emaaraya.springBootIA.handlers.commands.ScheduleAppointmentHandler;
import dev.emaaraya.springBootIA.handlers.queries.GetAppointmentByIdHandler;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@RestController
@RequestMapping("/appointments")
public class AppointmentController {

    private final ScheduleAppointmentHandler scheduleAppointmentHandler;
    private final GetAppointmentByIdHandler getAppointmentByIdHandler;

    private final Map<UUID, AppointmentResponse> store = new ConcurrentHashMap<>();

    public AppointmentController(ScheduleAppointmentHandler scheduleAppointmentHandler, GetAppointmentByIdHandler getAppointmentByIdHandler) {
        this.scheduleAppointmentHandler = scheduleAppointmentHandler;
        this.getAppointmentByIdHandler = getAppointmentByIdHandler;
    }

    @PostMapping
    public ResponseEntity<AppointmentResponse> schedule(
            @Valid @RequestBody CreateAppointmentRequest request
    ) {
        ScheduleAppointmentHandler.Command command = new ScheduleAppointmentHandler.Command(
                request.patientId(),
                request.dateTime(),
                request.reason()
        );

        ScheduleAppointmentHandler.Result result = scheduleAppointmentHandler.handle(command);
        return switch (result) {
            case ScheduleAppointmentHandler.Result.Scheduled scheduled -> {
                AppointmentResponse response = new AppointmentResponse(
                        scheduled.id(),
                        scheduled.patientId(),
                        scheduled.dateTime(),
                        scheduled.reason()
                );
                yield ResponseEntity.created(URI.create("/appointments/" + scheduled.id())).body(response);
            }
            case ScheduleAppointmentHandler.Result.SlotUnavailable _ ->
                ResponseEntity.status(HttpStatus.CONFLICT).build();

        };
    }

    @GetMapping("/{id}")
    public ResponseEntity<AppointmentResponse> getAppointment(@PathVariable UUID id) {
        GetAppointmentByIdHandler.Query query = new GetAppointmentByIdHandler.Query(id);
        GetAppointmentByIdHandler.Result result = getAppointmentByIdHandler.handle(query);
        return switch (result) {
            case GetAppointmentByIdHandler.Result.Found found -> {
                AppointmentResponse response = new AppointmentResponse(
                        found.id(),
                        found.patientId(),
                        found.dateTime(),
                        found.reason()
                );
                yield ResponseEntity.ok(response);
            }
            case GetAppointmentByIdHandler.Result.NotFound _ -> {
                yield ResponseEntity.notFound().build();
            }
        };
    }
}