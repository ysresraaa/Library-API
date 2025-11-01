package com.esray.library_api.models;

import jakarta.persistence.*;
import lombok.*;
import java.util.UUID;

@Entity
@Table(name = "Shelves")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Shelf {

    @Id
    @Column(name = "[key]", columnDefinition = "uniqueidentifier", updatable = false, nullable = false)
    @Builder.Default
    private UUID key = UUID.randomUUID();

    @Column(nullable = false, length = 100)
    private String ad;
}
