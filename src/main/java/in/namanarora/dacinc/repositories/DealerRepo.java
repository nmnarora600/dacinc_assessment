package in.namanarora.dacinc.repositories;

import in.namanarora.dacinc.entity.*;
import java.util.*;
import org.springframework.data.jpa.repository.*;

public interface DealerRepo extends JpaRepository<DealerEntity, Long> {
    Optional<DealerEntity> findByEmail(String email);
}