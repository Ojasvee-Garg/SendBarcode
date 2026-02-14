package org.ojasveegarg.sendbarcode.controller;

import jakarta.validation.Valid;
import org.ojasveegarg.sendbarcode.dto.SendBarcodeRequest;
import org.ojasveegarg.sendbarcode.dto.SendBarcodeResponse;
import org.ojasveegarg.sendbarcode.service.SendBarcodeService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/barcodes")
public class SendBarcodeController {

    private final SendBarcodeService sendBarcodeService;

    public SendBarcodeController(SendBarcodeService sendBarcodeService) {
        this.sendBarcodeService = sendBarcodeService;
    }

    @PostMapping
    public SendBarcodeResponse sendBarcode(
            @Valid @RequestBody SendBarcodeRequest request
    ) {
        return sendBarcodeService.sendBarcode(request);
    }

}
