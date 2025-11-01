package com.esray.library_api.dto.loan;

import lombok.*;
import java.time.LocalDate;
import java.util.UUID;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class LoanResponse {
    private UUID key;
    private String okurAdSoyad;
    private String kitapAd;
    private LocalDate gelecekTarih;
    private boolean geldi;
    private LocalDate gelisTarihi;
}
