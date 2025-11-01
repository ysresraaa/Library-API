package com.esray.library_api.models;

import jakarta.persistence.*;
import lombok.*;
import java.util.UUID;

@Entity
@Table(name = "Authors")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Author {

    @Id
    @Column(name = "[key]", columnDefinition = "uniqueidentifier", updatable = false, nullable = false)
    @Builder.Default
    private UUID key = UUID.randomUUID();

    @Column(nullable = false, length = 100)
    private String ad;

    @Column(nullable = false, length = 100)
    private String soyad;

    @Column(length = 2000)
    private String bio;
}
