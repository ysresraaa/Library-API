package com.esray.library_api.dto.book;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import java.util.UUID;

@Getter
@Setter
public class BookCreateRequest {

    @NotBlank(message = "Kitap adı boş olamaz")
    private String ad;

    @NotNull(message = "Kategori seçilmelidir")
    private UUID kategoriKey;

    @NotNull(message = "Yazar seçilmelidir")
    private UUID yazarKey;
}
