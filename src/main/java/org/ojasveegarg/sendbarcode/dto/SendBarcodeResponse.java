package org.ojasveegarg.sendbarcode.dto;

public record SendBarcodeResponse(
        String scanId,
        String batchId,
        String message,
        boolean accepted
) {
}
