package com.esray.library_api.dto.bookToShelf;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import java.util.UUID;

@Getter @Setter
public class BookToShelfCreateRequest {
    @NotNull(message = "Kitap anahtarı boş olamaz")
    private UUID kitapKey;

    @NotNull(message = "Raf anahtarı boş olamaz")
    private UUID rafKey;
}
