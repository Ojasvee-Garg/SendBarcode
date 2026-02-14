package org.ojasveegarg.sendbarcode.model;

import jakarta.persistence.*;

@Entity
@Table(name = "active_batch")
public class ActiveBatch {

    @Id
    private String batchId;

    @Column(nullable = false)
    private String stationId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status status;

    protected ActiveBatch() {}

    public ActiveBatch(String batchId, String stationId, Status status) {
        this.batchId = batchId;
        this.stationId = stationId;
        this.status = status;
    }
    public String getBatchId() {return batchId;}
    public String getStationId() {return stationId;}
    public Status getStatus() {return status;}

    public enum Status {
        ACTIVE,
        INACTIVE
    }
}
