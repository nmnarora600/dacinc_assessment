package in.namanarora.dacinc.repositories;

import in.namanarora.dacinc.entity.*;
import in.namanarora.dacinc.enums.*;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.*;

public interface VehicleRepo extends JpaRepository<VehicleEntity, Long>, JpaSpecificationExecutor<VehicleEntity> {
    @Query("""
     select v from VehicleEntity v
     where v.dealer.subscriptionType = in.namanarora.dacinc.enums.SubscriptionType.PREMIUM
  """)
    Page<VehicleEntity> findAllForPremiumDealers(Pageable pageable);

    Page<VehicleEntity> findByDealerId(Long dealerId, Pageable pageable);
    Page<VehicleEntity> findByStatus(VehicleStatus status, Pageable pageable);
    Page<VehicleEntity> findByModelContainingIgnoreCase(String q, Pageable pageable);

}
