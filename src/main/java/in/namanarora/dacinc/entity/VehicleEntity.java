package in.namanarora.dacinc.entity;

import in.namanarora.dacinc.enums.*;
import jakarta.persistence.*;
import java.math.*;
import lombok.*;

@Entity
@Table(name="vehicles")
@Data
@NoArgsConstructor @AllArgsConstructor @Builder
public class VehicleEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional=false, fetch=FetchType.LAZY)
    @JoinColumn(name="dealer_id")
    private DealerEntity dealer;

    @Column(nullable=false) private String model;
    @Column(nullable=false) private BigDecimal price;

    @Enumerated(EnumType.STRING)
    @Column(nullable=false) private VehicleStatus status;
}