package com.rxfulfillment.intake.api;

public record PrescriptionRequest(
        String patientID,
        String medicationCode,
        Integer quantity,
        String pharmacyId) {
}
