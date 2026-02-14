package org.ojasveegarg.sendbarcode.repository;

import org.ojasveegarg.sendbarcode.model.ActiveBatch;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ActiveBatchRepository extends JpaRepository<ActiveBatch, String> {
    Optional<ActiveBatch> findByStationIdAndStatus(String stationId, ActiveBatch.Status status);
}
