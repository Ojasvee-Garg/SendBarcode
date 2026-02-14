package org.ojasveegarg.sendbarcode.repository;

import org.ojasveegarg.sendbarcode.model.BarcodeScan;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BarcodeScanRepository extends JpaRepository<BarcodeScan, String> {
}
