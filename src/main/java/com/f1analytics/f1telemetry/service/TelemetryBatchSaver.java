package com.f1analytics.f1telemetry.service;

import com.f1analytics.f1telemetry.model.TelemetryRecord;
import com.f1analytics.f1telemetry.repository.TelemetryRepository;
import jakarta.transaction.Transactional;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;

@Service
public class TelemetryBatchSaver {
    private final TelemetryRepository telemetryRepository;
    private final ConcurrentLinkedQueue<TelemetryRecord> buffer = new ConcurrentLinkedQueue<>();
    private final static int BATCH_SIZE = 500;
    public TelemetryBatchSaver(TelemetryRepository telemetryRepository){
        this.telemetryRepository=telemetryRepository;
    }
    public void queueRecord(TelemetryRecord record){
        this.buffer.add(record);
        if(this.buffer.size()>=BATCH_SIZE){
            flushBatch();
        }
    }

    @Scheduled(fixedDelay = 2000)
    public void scheduledFlush(){
        if(!this.buffer.isEmpty()){
            flushBatch();
        }
    }
    @Transactional
    public synchronized void flushBatch(){
        if(buffer.isEmpty()) return;
        List<TelemetryRecord> batchToSave=new ArrayList<>();
        TelemetryRecord record;
        while((record=buffer.poll())!=null && batchToSave.size()<BATCH_SIZE){
            batchToSave.add(record);
        }
        if(!batchToSave.isEmpty()){
            try {
                telemetryRepository.saveAll(batchToSave);
            }catch (Exception e){
                System.err.println("Db Insert Batch Failure"+e.getMessage());
            }
        }
    }
}
