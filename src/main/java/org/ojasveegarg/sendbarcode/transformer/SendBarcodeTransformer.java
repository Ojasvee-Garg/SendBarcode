package org.ojasveegarg.sendbarcode.transformer;

import org.ojasveegarg.sendbarcode.dto.SendBarcodeResponse;
import org.ojasveegarg.sendbarcode.event.BarcodeScannedEvent;
import org.ojasveegarg.sendbarcode.model.ActiveBatch;
import org.ojasveegarg.sendbarcode.model.BarcodeScan;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class SendBarcodeTransformer {

    public BarcodeScan toScan(
            String scanId,
            String stationId,
            ActiveBatch batch,
            String barcode,
            LocalDateTime scannedAt
    ) {
        return new BarcodeScan(
                scanId,
                batch.getBatchId(),
                stationId,
                barcode,
                scannedAt
        );
    }

    public SendBarcodeResponse toAcceptedResponse(BarcodeScan saved) {
        return new SendBarcodeResponse(
                saved.getScanId(),
                saved.getBatchId(),
                "ACCEPTED",
                true
        );
    }

    public SendBarcodeResponse toRejectedResponse(String message) {
        return new SendBarcodeResponse(
                null,
                null,
                message,
                false
        );
    }

    public BarcodeScannedEvent toEvent(BarcodeScan saved) {
        return new BarcodeScannedEvent(
                saved.getScanId(),
                saved.getBatchId(),
                saved.getStationId(),
                saved.getBarcode(),
                saved.getScannedAt()
        );
    }
}

