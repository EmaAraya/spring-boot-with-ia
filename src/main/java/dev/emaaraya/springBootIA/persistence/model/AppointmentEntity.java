package dev.emaaraya.springBootIA.persistence.model;

import jakarta.persistence.*;

@Entity
@Table(name = "appointments")
public class AppointmentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    private String patientId;
    private String dateTime;
    private String reason;

    public AppointmentEntity() {
    }

    public AppointmentEntity(String patientId, String dateTime, String reason) {
        this.patientId = patientId;
        this.dateTime = dateTime;
        this.reason = reason;
    }

    public String getId() {
        return id;
    }

    public String getPatientId() {
        return patientId;
    }

    public String getReason() {
        return reason;
    }

    public String getDateTime() {
        return dateTime;
    }
}