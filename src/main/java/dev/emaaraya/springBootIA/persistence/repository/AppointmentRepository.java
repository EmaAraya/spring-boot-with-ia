package dev.emaaraya.springBootIA.persistence.repository;

import dev.emaaraya.springBootIA.persistence.model.AppointmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface AppointmentRepository extends JpaRepository<AppointmentEntity, UUID> {
    boolean existsByDateTime(String dateTime);
}
