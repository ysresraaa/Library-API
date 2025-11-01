package com.esray.library_api.models;

import jakarta.persistence.*;
import lombok.*;
import java.util.UUID;

@Entity
@Table(name = "BookToShelf")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class BookToShelf {

    @Id
    @Column(name = "[key]", columnDefinition = "uniqueidentifier", updatable = false, nullable = false)
    @Builder.Default
    private UUID key = UUID.randomUUID();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "kitapKey", nullable = false)
    private Book kitap;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "rafKey", nullable = false)
    private Shelf raf;
}
