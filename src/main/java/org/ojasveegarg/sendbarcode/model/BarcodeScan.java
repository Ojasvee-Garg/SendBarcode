package org.ojasveegarg.sendbarcode.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

@Entity
@Table(name = "barcode_scan")
public class BarcodeScan {

    @Id
    @Column(nullable = false, unique = true)
    private String scanId;

    @Column(nullable = false)
    private String batchId;

    @Column(nullable = false)
    private String stationId;

    @Column(nullable = false)
    private String barcode;

    @Column(nullable = false)
    private LocalDateTime scannedAt;


    protected BarcodeScan() {}

    public BarcodeScan(
            String scanId,
            String batchId,
            String stationId,
            String barcode,
            LocalDateTime scannedAt) {
        this.scanId = scanId;
        this.batchId = batchId;
        this.stationId = stationId;
        this.barcode = barcode;
        this.scannedAt = scannedAt;
    }

    public String getScanId() {
        return scanId;
    }
    public String getBatchId() {
        return batchId;
    }
    public String getStationId() {
        return stationId;
    }
    public String getBarcode() {
        return barcode;
    }
    public LocalDateTime getScannedAt() {
        return scannedAt;
    }
}
