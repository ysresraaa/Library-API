package com.esray.library_api.dto.shelf;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class ShelfCreateRequest {
    @NotBlank(message = "Raf adı boş olamaz")
    private String ad;
}
