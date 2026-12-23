package com.rxfulfillment.intake.service;

import com.rxfulfillment.intake.api.PrescriptionRequest;
import com.rxfulfillment.intake.api.PrescriptionResponse;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class PrescriptionService {

    private final Map<String, PrescriptionResponse> store = new ConcurrentHashMap<>();

    public PrescriptionResponse create(PrescriptionRequest request) {
        String id = UUID.randomUUID().toString();
        PrescriptionResponse saved = new PrescriptionResponse(
                id,
                request.patientID(),
                request.medicationCode(),
                request.quantity(),
                request.pharmacyId(),
                "RECEIVED",
                Instant.now());
        store.put(id, saved);
        return saved;
    }
}
