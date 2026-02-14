package org.ojasveegarg.sendbarcode.config;

import org.ojasveegarg.sendbarcode.model.ActiveBatch;
import org.ojasveegarg.sendbarcode.repository.ActiveBatchRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

    private final ActiveBatchRepository activeBatchRepository;

    public DataSeeder(ActiveBatchRepository activeBatchRepository) {
        this.activeBatchRepository = activeBatchRepository;
    }

    @Override
    public void run(String... args){
        activeBatchRepository.save(new ActiveBatch("BATCH-001", "STATION-1", ActiveBatch.Status.ACTIVE));
    }

}
