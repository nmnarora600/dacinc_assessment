package in.namanarora.dacinc.cotrollers;

import in.namanarora.dacinc.dto.*;
import in.namanarora.dacinc.entity.*;
import in.namanarora.dacinc.services.*;
import jakarta.validation.*;
import java.util.*;
import lombok.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {
    private final PaymentService service;

    @PostMapping("/initiate")
    public PaymentDto initiate(@Valid @RequestBody PaymentInitiateDto dto) {
        PaymentEntity p = service.initiate(dto.dealerId(), dto.amount(), dto.method());

        return toDto(p);
    }

    @GetMapping("/{id}")
    public PaymentDto get(@PathVariable Long id) {
        return toDto(service.get(id));
    }

    @GetMapping
    public List<PaymentDto> list() {
        return service.listAll().stream().map(this::toDto).toList();
    }

    private PaymentDto toDto(PaymentEntity p) {
        return new PaymentDto(
                p.getId(),
                p.getDealer().getId(),
                p.getAmount(),
                p.getMethod(),
                p.getStatus(),
                p.getCreatedAt(),
                p.getUpdatedAt()
        );
    }
}
