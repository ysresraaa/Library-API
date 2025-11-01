package com.esray.library_api.models;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "Loans")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Loan {

    @Id
    @Column(name = "[key]", columnDefinition = "uniqueidentifier", updatable = false, nullable = false)
    @Builder.Default
    private UUID key = UUID.randomUUID();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "okurKey", nullable = false)
    private Reader okur;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "kitapKey", nullable = false)
    private Book kitap;

    @Column(nullable = false)
    private LocalDate gelecekTarih;

    @Column(nullable = false)
    @Builder.Default
    private boolean geldi = false;

    private LocalDate gelisTarihi;
}
