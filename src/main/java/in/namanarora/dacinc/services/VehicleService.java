package in.namanarora.dacinc.services;

import in.namanarora.dacinc.entity.*;
import in.namanarora.dacinc.enums.*;
import in.namanarora.dacinc.repositories.*;
import java.util.*;
import lombok.*;
import org.springframework.data.domain.*;
import org.springframework.stereotype.*;

@Service
@RequiredArgsConstructor
public class VehicleService {
    private final VehicleRepo repo;
    private final DealerRepo dealerRepo;

    public VehicleEntity create(VehicleEntity v, Long dealerId) {
        DealerEntity dealer = dealerRepo.findById(dealerId)
                .orElseThrow(() -> new NoSuchElementException("Dealer not found with id " + dealerId));
        v.setDealer(dealer);
        return repo.save(v);
    }

    public VehicleEntity get(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Vehicle not found with id " + id));
    }

    public VehicleEntity update(Long id, VehicleEntity update) {
        VehicleEntity existing = get(id);
        existing.setModel(update.getModel());
        existing.setPrice(update.getPrice());
        existing.setStatus(update.getStatus());
        return repo.save(existing);
    }

    public void delete(Long id) {
        if (!repo.existsById(id)) {
            throw new NoSuchElementException("Vehicle not found with id " + id);
        }
        repo.deleteById(id);
    }

    public Page<VehicleEntity> list(Pageable p) {
        return repo.findAll(p);
    }

    public Page<VehicleEntity> listPremium(Pageable p) {
        return repo.findAllForPremiumDealers(p);
    }

    public Page<VehicleEntity> listByDealer(Long dealerId, Pageable p) {
        return repo.findByDealerId(dealerId, p);
    }

    public Page<VehicleEntity> listByStatus(VehicleStatus status, Pageable p) {
        return repo.findByStatus(status, p);
    }

    public Page<VehicleEntity> search(String q, Pageable p) {
        return repo.findByModelContainingIgnoreCase(q, p);
    }

}
