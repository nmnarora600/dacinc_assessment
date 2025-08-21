package in.namanarora.dacinc.dto;

import in.namanarora.dacinc.enums.*;
import jakarta.validation.constraints.*;
import java.math.*;

public record VehicleDto(
        @NotNull Long dealerId,
        @NotBlank String model,
        @NotNull @Positive BigDecimal price,
        @NotNull VehicleStatus status
) {}