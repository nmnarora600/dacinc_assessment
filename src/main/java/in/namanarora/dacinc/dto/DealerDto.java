package in.namanarora.dacinc.dto;

import in.namanarora.dacinc.enums.*;
import jakarta.validation.constraints.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.misc.NotNull;

public record DealerDto(
        @NotBlank String name,
        @Email String email,
        @NotNull SubscriptionType subscriptionType
) {}