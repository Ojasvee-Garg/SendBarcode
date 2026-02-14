package org.ojasveegarg.sendbarcode.publisher;

import org.ojasveegarg.sendbarcode.event.BarcodeScannedEvent;
import org.springframework.stereotype.Component;

@Component
public class LoggingBarcodeEventPublisher implements BarcodeEventPublisher {

    @Override
    public void publish(BarcodeScannedEvent event) {
        System.out.println("Publishing BarcodeScannedEvent:");
        System.out.println("ScanId=" + event.getScanId()
                + ", BatchId=" + event.getBatchId()
                + ", StationId=" + event.getStationId()
                + ", Barcode=" + event.getBarcode());
    }

}
