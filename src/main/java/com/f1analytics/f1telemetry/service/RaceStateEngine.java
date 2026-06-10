package com.f1analytics.f1telemetry.service;

import com.f1analytics.f1telemetry.dto.TelemetryDto;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class RaceStateEngine {
    private final Map<Integer, TelemetryDto> liveDriverTelemetry=new ConcurrentHashMap<>();

    public void updateLiveCache(TelemetryDto telemetry){
        if(telemetry!=null && telemetry.driverNumber()!=null){
            liveDriverTelemetry.put(telemetry.driverNumber(),telemetry);
        }
    }

    public TelemetryDto getDriverTelemetry(Integer driverNumber){
        return liveDriverTelemetry.get(driverNumber);
    }

    public Map<Integer,TelemetryDto> getAllDriverState() {
        return liveDriverTelemetry;
    }

}
