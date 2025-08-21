package in.namanarora.dacinc.services;

import in.namanarora.dacinc.entity.*;
import in.namanarora.dacinc.repositories.*;
import java.util.*;
import lombok.*;
import org.springframework.data.domain.*;
import org.springframework.stereotype.*;

@Service
@RequiredArgsConstructor
public class DealerService {
    private final DealerRepo repo;

    public DealerEntity create(DealerEntity d) {
        // check unique email
        repo.findByEmail(d.getEmail()).ifPresent(existing -> {
            throw new IllegalArgumentException("Dealer with email already exists: " + d.getEmail());
        });
        return repo.save(d);
    }

    public DealerEntity get(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Dealer not found with id " + id));
    }

    public DealerEntity update(Long id, DealerEntity update) {
        DealerEntity existing = get(id);
        existing.setName(update.getName());
        existing.setEmail(update.getEmail());
        existing.setSubscriptionType(update.getSubscriptionType());
        return repo.save(existing);
    }

    public void delete(Long id) {
        if (!repo.existsById(id)) {
            throw new NoSuchElementException("Dealer not found with id " + id);
        }
        repo.deleteById(id);
    }

    public Page<DealerEntity> list(Pageable p) {
        return repo.findAll(p);
    }
}

