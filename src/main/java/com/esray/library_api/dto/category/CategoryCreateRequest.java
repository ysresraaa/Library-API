package com.esray.library_api.dto.category;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class CategoryCreateRequest {
    @NotBlank(message = "Kategori adı boş olamaz")
    private String ad;
}
