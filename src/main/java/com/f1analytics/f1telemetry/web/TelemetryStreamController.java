package com.f1analytics.f1telemetry.web;

import com.f1analytics.f1telemetry.dto.TelemetryDto;
import com.f1analytics.f1telemetry.service.RaceInitiator;
import com.f1analytics.f1telemetry.service.RaceStateEngine;
import org.springframework.http.MediaType;
import org.springframework.http.codec.ServerSentEvent;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/api/telemetry")
@CrossOrigin(origins = "*")
public class TelemetryStreamController {
    private final RaceInitiator raceInitiator;
    private final RaceStateEngine raceStateEngine;

    public TelemetryStreamController(RaceInitiator raceInitiator,RaceStateEngine raceStateEngine){
        this.raceInitiator=raceInitiator;
        this.raceStateEngine=raceStateEngine;
    }

    @GetMapping(value = "/stream/{sessionKey}/{driverNumber}",produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<ServerSentEvent<TelemetryDto>> streamDriverTelemetry(@PathVariable String sessionKey,
                                                                     @PathVariable Integer driverNumber){
        return raceInitiator.getLiveDataStream(sessionKey,driverNumber)
                .map(frame ->ServerSentEvent.<TelemetryDto>builder()
                        .id(String.valueOf(System.currentTimeMillis()))
                        .event("telemetry-update")
                        .data(frame)
                        .build());
    }

    @GetMapping("/latest/{driverNumber}")
    public TelemetryDto getLatestDriverState(@PathVariable Integer driverNumber){
        return raceStateEngine.getDriverTelemetry(driverNumber);
    }
}
