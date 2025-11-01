package com.esray.library_api.dto.reader;

import lombok.*;
import java.util.UUID;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ReaderResponse {
    private UUID key;
    private String ad;
    private String soyad;
    private String telefon;
}
