package com.f1analytics.f1telemetry.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.OffsetDateTime;

public record TelemetryDto(
        @JsonProperty("brake") Integer brake,

        // Explicit format pattern to cleanly isolate the microsecond +00:00 timezone offset string
        @JsonProperty("date")
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSSSSXXX")
        OffsetDateTime timestamp,

        @JsonProperty("driver_number") Integer driverNumber,
        @JsonProperty("drs") Integer drs,
        @JsonProperty("meeting_key") Integer meetingKey,
        @JsonProperty("n_gear") Integer gear,
        @JsonProperty("rpm") Integer rpm,
        @JsonProperty("session_key") Integer sessionKey,
        @JsonProperty("speed") Integer speed,
        @JsonProperty("throttle") Double throttle
) {}