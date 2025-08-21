package in.namanarora.dacinc.dto;


import in.namanarora.dacinc.enums.*;
import java.math.*;
import java.time.*;

public record PaymentDto(
        Long id,
        Long dealerId,
        BigDecimal amount,
        PaymentMethod method,
        PaymentStatus status,
        Instant createdAt,
        Instant updatedAt
) {}
