package dev.emaaraya.springBootIA.providers;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;


@Component
public class EmailNotificationProviderImpl implements NotificationProvider {

    private static final Logger log = LoggerFactory.getLogger(EmailNotificationProviderImpl.class);

    @Override
    public void notifySchedule(Confirmation confirmation) {
        log.info("Enviando correo de confirmacion para el paciente: {}, cita: {} el dia {}",

                confirmation.patientId(),
                confirmation.appointmentId(),
                confirmation.dateTime()

        );
    }
}