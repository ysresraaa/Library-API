package com.esray.library_api.dto.shelf;

import lombok.*;
import java.util.UUID;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ShelfResponse {
    private UUID key;
    private String ad;
}
