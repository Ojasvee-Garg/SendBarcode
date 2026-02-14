package org.ojasveegarg.sendbarcode.publisher;

import org.ojasveegarg.sendbarcode.event.BarcodeScannedEvent;

public interface BarcodeEventPublisher {

    void publish(BarcodeScannedEvent event);

}
