package in.namanarora.dacinc.entity;

import in.namanarora.dacinc.enums.*;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "dealers")
@Data @NoArgsConstructor
@AllArgsConstructor @Builder
public class DealerEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false) private String name;
    @Column(nullable=false, unique=true) private String email;

    @Enumerated(EnumType.STRING)
    @Column(nullable=false) private SubscriptionType subscriptionType;

}