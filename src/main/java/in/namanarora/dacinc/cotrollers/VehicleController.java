package in.namanarora.dacinc.cotrollers;

import in.namanarora.dacinc.dto.*;
import in.namanarora.dacinc.entity.*;
import in.namanarora.dacinc.enums.*;
import in.namanarora.dacinc.services.*;
import jakarta.validation.*;
import lombok.*;
import org.springframework.data.domain.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/vehicles")
@RequiredArgsConstructor
public class VehicleController {
    private final VehicleService service;

    @PostMapping
    public VehicleDto create(@Valid @RequestBody VehicleDto dto) {
        VehicleEntity v = new VehicleEntity();
        v.setModel(dto.model());
        v.setPrice(dto.price());
        v.setStatus(dto.status());
        return toDto(service.create(v, dto.dealerId()));
    }

    @GetMapping
    public Page<VehicleDto> list(Pageable pageable,
                                 @RequestParam(required = false) Long dealerId,
                                 @RequestParam(required = false) VehicleStatus status,
                                 @RequestParam(required = false) String q) {
        // Filtering logic (extend in repo/service as needed)
        if (dealerId != null) {
            return service.listByDealer(dealerId, pageable).map(this::toDto);
        }
        if (status != null) {
            return service.listByStatus(status, pageable).map(this::toDto);
        }
        if (q != null && !q.isBlank()) {
            return service.search(q, pageable).map(this::toDto);
        }
        return service.list(pageable).map(this::toDto);
    }

    @GetMapping("/{id}")
    public VehicleDto get(@PathVariable Long id) {
        return toDto(service.get(id));
    }

    @PutMapping("/{id}")
    public VehicleDto update(@PathVariable Long id, @Valid @RequestBody VehicleDto dto) {
        VehicleEntity update = new VehicleEntity();
        update.setModel(dto.model());
        update.setPrice(dto.price());
        update.setStatus(dto.status());
        return toDto(service.update(id, update));
    }

    @GetMapping("/premium")
    public Page<VehicleDto> listPremium(Pageable pageable) {
        return service.listPremium(pageable).map(this::toDto);
    }

    private VehicleDto toDto(VehicleEntity v) {
        return new VehicleDto( v.getDealer().getId(), v.getModel(), v.getPrice(), v.getStatus());
    }
}
