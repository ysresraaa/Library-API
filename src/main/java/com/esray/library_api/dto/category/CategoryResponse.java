package com.esray.library_api.dto.category;

import lombok.*;
import java.util.UUID;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class CategoryResponse {
    private UUID key;
    private String ad;
}
