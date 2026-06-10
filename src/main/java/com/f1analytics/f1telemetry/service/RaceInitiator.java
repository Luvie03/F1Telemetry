package com.f1analytics.f1telemetry.service;

import com.f1analytics.f1telemetry.dto.TelemetryDto;
import com.f1analytics.f1telemetry.model.TelemetryRecord;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;

@Component
public class RaceInitiator{
    private final IngestionService ingestionService;
    private final TelemetryBatchSaver telemetryBatchSaver;
    private final RaceStateEngine raceStateEngine;

    public RaceInitiator(IngestionService ingestionService,TelemetryBatchSaver telemetryBatchSaver,RaceStateEngine raceStateEngine){
        this.ingestionService=ingestionService;
        this.raceStateEngine=raceStateEngine;
        this.telemetryBatchSaver=telemetryBatchSaver;
    }

    public Flux<TelemetryDto> getLiveDataStream(String sessionKey, Integer driverNumber) {
        return ingestionService.streamLiveCarTelemetry(sessionKey, driverNumber)
                .doOnNext(telemetryFrame -> {
                    raceStateEngine.updateLiveCache(telemetryFrame);

                    telemetryBatchSaver.queueRecord(TelemetryRecord.fromDto(telemetryFrame));
                })
                .doOnError(err -> System.err.println("❌ Error on stream for driver " + driverNumber + ": " + err.getMessage()));

    }


}
