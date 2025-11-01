package com.esray.library_api.dto.loan;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;
import java.util.UUID;

@Getter @Setter
public class LoanCreateRequest {
    @NotNull(message = "Okur anahtarı boş olamaz")
    private UUID okurKey;

    @NotNull(message = "Kitap anahtarı boş olamaz")
    private UUID kitapKey;

    @NotNull(message = "Gelecek tarih boş olamaz")
    private LocalDate gelecekTarih;
}
