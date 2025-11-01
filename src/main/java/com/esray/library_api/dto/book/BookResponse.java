package com.esray.library_api.dto.book;

import lombok.*;
import java.util.UUID;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class BookResponse {
    private UUID key;
    private String ad;
    private String kategoriAd;
    private String yazarAd;
}
