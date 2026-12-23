package com.rxfulfillment.intake.api;

import java.time.Instant;

public record PrescriptionResponse(
        String id,
        String patientId,
        String medicationId,
        Integer quantity,
        String pharmacyId,
        String status,
        Instant receivedAt) {
}
