package in.namanarora.dacinc.services;

import in.namanarora.dacinc.entity.*;
import in.namanarora.dacinc.enums.*;
import in.namanarora.dacinc.repositories.*;
import jakarta.transaction.*;
import java.math.*;
import java.time.*;
import java.util.*;
import lombok.*;
import org.springframework.stereotype.*;

@Service
@RequiredArgsConstructor
public class PaymentService {
    private final PaymentRepo repo;
    private final DealerRepo dealerRepo;

    @Transactional
    public PaymentEntity initiate(Long dealerId, BigDecimal amount, PaymentMethod method) {
        DealerEntity dealer = dealerRepo.findById(dealerId)
                .orElseThrow(() -> new NoSuchElementException("Dealer not found with id " + dealerId));

        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }

        PaymentEntity p = PaymentEntity.builder()
                .dealer(dealer)
                .amount(amount)
                .method(method)
                .status(PaymentStatus.PENDING)
                .createdAt(Instant.now())
                .build();

        return repo.save(p);
    }

    @Transactional
    public PaymentEntity markSuccess(Long id) {
        PaymentEntity p = repo.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Payment not found with id " + id));

        p.setStatus(PaymentStatus.SUCCESS);
        p.setUpdatedAt(Instant.now());
        return repo.save(p);
    }

    public PaymentEntity get(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Payment not found with id " + id));
    }

    public List<PaymentEntity> listAll() {
        return repo.findAll();
    }
}
