package com.esray.library_api.models;

import jakarta.persistence.*;
import lombok.*;
import java.util.UUID;

@Entity
@Table(name = "Categories")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Category {

    @Id
    @Column(name = "[key]", columnDefinition = "uniqueidentifier", updatable = false, nullable = false)
    @Builder.Default
    private UUID key = UUID.randomUUID();

    @Column(nullable = false, length = 100, unique = true)
    private String ad;
}
