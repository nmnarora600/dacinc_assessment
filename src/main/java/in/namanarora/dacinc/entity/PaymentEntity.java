package in.namanarora.dacinc.entity;

import in.namanarora.dacinc.enums.*;
import jakarta.persistence.*;
import java.math.*;
import java.time.*;
import lombok.*;

@Entity
@Table(name="payments")
@Data
@NoArgsConstructor @AllArgsConstructor @Builder
public class PaymentEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional=false, fetch=FetchType.LAZY)
    @JoinColumn(name="dealer_id")
    private DealerEntity dealer;

    @Column(nullable=false) private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    @Column(nullable=false) private PaymentMethod method;

    @Enumerated(EnumType.STRING)
    @Column(nullable=false) private PaymentStatus status;

    @Column(nullable=false) private Instant createdAt;
    private Instant updatedAt;

    @PrePersist void onCreate(){ createdAt = Instant.now(); status = PaymentStatus.PENDING; }
    @PreUpdate  void onUpdate(){ updatedAt = Instant.now(); }
}