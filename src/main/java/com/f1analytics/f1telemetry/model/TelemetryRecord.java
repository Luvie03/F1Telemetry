package com.f1analytics.f1telemetry.model;


import com.f1analytics.f1telemetry.dto.TelemetryDto;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.OffsetDateTime;

@Entity
@Table(name = "telemetry_records",indexes = {
        @Index(name = "idx_session_driver",columnList = "sessionKey,driverNumber"),
        @Index(name = "idx_timestamp",columnList = "timestamp")
})
@Getter
@Setter
@NoArgsConstructor
public class TelemetryRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false,columnDefinition = "TimeStamp With Timezones")
    OffsetDateTime timestamp;
    @Column(nullable = false)
    Integer sessionKey;
    @Column(nullable = false)
    private Integer driverNumber;

    private Integer meetingKey;
    private Integer speed;
    private Integer rpm;
    private Integer gear;
    private Double throttle;
    private Integer brake;
    private Integer drs;

    public static TelemetryRecord fromDto(TelemetryDto dto) {
        TelemetryRecord record = new TelemetryRecord();
        record.setTimestamp(dto.timestamp());
        record.setSessionKey(dto.sessionKey());
        record.setDriverNumber(dto.driverNumber());
        record.setMeetingKey(dto.meetingKey());
        record.setSpeed(dto.speed());
        record.setRpm(dto.rpm());
        record.setGear(dto.gear());
        record.setThrottle(dto.throttle());
        record.setBrake(dto.brake());
        record.setDrs(dto.drs());
        return record;
    }
}
