package org.ojasveegarg.sendbarcode.dto;

import jakarta.validation.constraints.NotBlank;

public record SendBarcodeRequest(
        @NotBlank String stationId,
        @NotBlank String barcode
) {
}
