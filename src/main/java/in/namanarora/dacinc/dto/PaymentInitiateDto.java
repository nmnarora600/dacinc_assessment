package in.namanarora.dacinc.dto;

import in.namanarora.dacinc.enums.*;
import jakarta.validation.constraints.*;
import java.math.*;

public record PaymentInitiateDto(
        @NotNull Long dealerId,
        @NotNull @Positive BigDecimal amount,
        @NotNull PaymentMethod method
) {}
