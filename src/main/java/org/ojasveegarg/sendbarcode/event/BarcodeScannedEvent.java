package org.ojasveegarg.sendbarcode.event;

import java.time.LocalDateTime;

public class BarcodeScannedEvent {

    private final String scanId;
    private final String batchId;
    private final String stationId;
    private final String barcode;
    private final LocalDateTime scannedAt;

    public BarcodeScannedEvent(
            String scanId,
            String batchId,
            String stationId,
            String barcode,
            LocalDateTime scannedAt
    ) {
        this.scanId = scanId;
        this.batchId = batchId;
        this.stationId = stationId;
        this.barcode = barcode;
        this.scannedAt = scannedAt;
    }

    public String getScanId() { return scanId; }
    public String getBatchId() { return batchId; }
    public String getStationId() { return stationId; }
    public String getBarcode() { return barcode; }
    public LocalDateTime getScannedAt() { return scannedAt; }
}
