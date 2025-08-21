package in.namanarora.dacinc.cotrollers;

import in.namanarora.dacinc.dto.*;
import in.namanarora.dacinc.entity.*;
import in.namanarora.dacinc.services.*;
import jakarta.validation.*;
import lombok.*;
import org.springframework.data.domain.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/dealers")
@RequiredArgsConstructor
public class DealerController {
    private final DealerService service;

    @PostMapping
    public DealerDto create(@Valid @RequestBody DealerDto dto) {
        DealerEntity dealer = new DealerEntity();

        dealer.setName(dto.name());
        dealer.setEmail(dto.email());
        dealer.setSubscriptionType(dto.subscriptionType());
        return toDto(service.create(dealer));
    }

    @GetMapping
    public Page<DealerDto> list(Pageable pageable) {
        return service.list(pageable).map(this::toDto);
    }

    @GetMapping("/{id}")
    public DealerDto get(@PathVariable Long id) {
        return toDto(service.get(id));
    }

    @PutMapping("/{id}")
    public DealerDto update(@PathVariable Long id, @Valid @RequestBody DealerDto dto) {
        DealerEntity update = new DealerEntity();
        update.setName(dto.name());
        update.setEmail(dto.email());
        update.setSubscriptionType(dto.subscriptionType());
        return toDto(service.update(id, update));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    private DealerDto toDto(DealerEntity d) {
        return new DealerDto(d.getName(), d.getEmail(), d.getSubscriptionType());
    }
}
