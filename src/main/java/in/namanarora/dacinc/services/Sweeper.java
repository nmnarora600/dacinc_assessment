package in.namanarora.dacinc.services;

import in.namanarora.dacinc.enums.*;
import in.namanarora.dacinc.repositories.*;
import jakarta.transaction.*;
import java.time.*;
import lombok.*;
import org.springframework.scheduling.annotation.*;
import org.springframework.stereotype.*;

@Component
@RequiredArgsConstructor
public class Sweeper {
    private final PaymentRepo repo;

    @Scheduled(fixedRate = 1000) // every 1s
    @Transactional
    public void sweep() {
        Instant threshold = Instant.now().minusSeconds(4);
        var pendings = repo.findPendingOlderThan(threshold);
        pendings.forEach(p -> p.setStatus(PaymentStatus.SUCCESS));
        // flush by transaction end
    }
}
