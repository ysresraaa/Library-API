package com.esray.library_api.dto.bookToShelf;

import lombok.*;
import java.util.UUID;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class BookToShelfResponse {
    private UUID key;
    private String kitapAd;
    private String rafAd;
}
