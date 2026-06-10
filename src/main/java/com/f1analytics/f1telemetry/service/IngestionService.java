//package com.f1analytics.f1telemetry.service;
//
//import com.f1analytics.f1telemetry.dto.TelemetryDto;
//import org.springframework.http.MediaType;
//import org.springframework.stereotype.Service;
//import org.springframework.web.reactive.function.client.WebClient;
//import reactor.core.publisher.Flux;
//import reactor.util.retry.Retry;
//
//import java.time.Duration;
//@Service
//public class IngestionService {
//    private final WebClient webClient;
//    public IngestionService(WebClient webClient){
//        this.webClient =webClient;
//    }
//
//    public Flux<TelemetryDto> streamLiveCarTelemetry(String sessionKey,Integer driverNumber){
//        return this.webClient.get()
//                .uri(uriBuilder -> uriBuilder
//                        .path("/car_data")
//                        .queryParam("sessionKey",sessionKey)
//                        .queryParam("driverNumber",driverNumber)
//                        .build())
//                .accept(MediaType.APPLICATION_JSON)
//                .retrieve().bodyToFlux(TelemetryDto.class)
//                .retryWhen(Retry.backoff(5, Duration.ofSeconds(2))
//
//                        .doBeforeRetry(retrySignal -> System.out.println("Recconnecting to Open F1.  Attempt: "+retrySignal.totalRetries()+1)));
//    }
//}
package com.f1analytics.f1telemetry.service;

import com.f1analytics.f1telemetry.dto.TelemetryDto;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import java.util.List;

@Service
public class IngestionService {

    private final WebClient webClient;

    public IngestionService(WebClient webClient) {
        this.webClient = webClient;
    }

    /**
     * Downloads the historical array data block from OpenF1 and flattens
     * it into a streamable Flux for our internal cache and controllers.
     */
    public Flux<TelemetryDto> streamLiveCarTelemetry(String sessionKey, Integer driverNumber) {
        return this.webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/car_data") // Notice we use the verified path /car_data directly
                        .queryParam("session_key", sessionKey)
                        .queryParam("driver_number", driverNumber)
                        .build())
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                // 1. Read the incoming response as a single, complete List array block
                .bodyToMono(TelemetryDto[].class)
                // 2. Flatten that static array into a fluid, streamable Flux sequence item-by-item
                .flatMapMany(Flux::fromArray);
    }
}