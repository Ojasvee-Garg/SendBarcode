package org.ojasveegarg.sendbarcode.service;

import org.ojasveegarg.sendbarcode.dto.SendBarcodeRequest;
import org.ojasveegarg.sendbarcode.dto.SendBarcodeResponse;
import org.ojasveegarg.sendbarcode.event.BarcodeScannedEvent;
import org.ojasveegarg.sendbarcode.model.ActiveBatch;
import org.ojasveegarg.sendbarcode.model.BarcodeScan;
import org.ojasveegarg.sendbarcode.publisher.BarcodeEventPublisher;
import org.ojasveegarg.sendbarcode.repository.ActiveBatchRepository;
import org.ojasveegarg.sendbarcode.repository.BarcodeScanRepository;
import org.ojasveegarg.sendbarcode.transformer.SendBarcodeTransformer;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class SendBarcodeService {

    private final ActiveBatchRepository activeBatchRepository;
    private final BarcodeScanRepository barcodeScanRepository;
    private final SendBarcodeTransformer sendBarcodeTransformer;
    private final BarcodeEventPublisher barcodeEventPublisher;

    public SendBarcodeService(
            ActiveBatchRepository activeBatchRepository,
            BarcodeScanRepository barcodeScanRepository,
            SendBarcodeTransformer sendBarcodeTransformer,
            BarcodeEventPublisher barcodeEventPublisher
    ){
        this.activeBatchRepository = activeBatchRepository;
        this.barcodeScanRepository = barcodeScanRepository;
        this.sendBarcodeTransformer = sendBarcodeTransformer;
        this.barcodeEventPublisher = barcodeEventPublisher;

    }

    public SendBarcodeResponse sendBarcode(SendBarcodeRequest request) {

        // 1) Extract fields from request (stationId, barcode)
        String stationId = request.stationId();
        String barcode = request.barcode();

        // 2) Find active batch for stationId (repository call)
        Optional<ActiveBatch> activeBatch = activeBatchRepository.findByStationIdAndStatus(
                        stationId,
                        ActiveBatch.Status.ACTIVE
                );
        if(activeBatch.isEmpty()){
            return new SendBarcodeResponse(
                    null,
                    null,
                    "No active batch found for stationId=" + stationId,
                    false
            );
        }
        ActiveBatch batch = activeBatch.get();

        String scanId = java.util.UUID.randomUUID().toString();
        java.time.LocalDateTime scannedAt = java.time.LocalDateTime.now();

        BarcodeScan scan = new BarcodeScan(
                scanId,
                batch.getBatchId(),
                stationId,
                barcode,
                scannedAt
        );
        BarcodeScan saved = barcodeScanRepository.save(scan);

        BarcodeScannedEvent event = sendBarcodeTransformer.toEvent(saved);

        barcodeEventPublisher.publish(event);

        return sendBarcodeTransformer.toAcceptedResponse(saved);
    }

}
