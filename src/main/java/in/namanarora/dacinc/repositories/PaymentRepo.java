package in.namanarora.dacinc.repositories;

import in.namanarora.dacinc.entity.*;
import java.time.*;
import java.util.*;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.*;

public interface PaymentRepo extends JpaRepository<PaymentEntity, Long> {
    @Query("select p from PaymentEntity p where p.status = 'PENDING' and p.createdAt <= :threshold")
    List<PaymentEntity> findPendingOlderThan(@Param("threshold") Instant threshold);
}
