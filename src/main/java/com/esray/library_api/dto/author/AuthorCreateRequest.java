package com.esray.library_api.dto.author;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class AuthorCreateRequest {
    @NotBlank(message = "boş değer olamaz")
    private String ad;

    @NotBlank(message = "boş değer olamaz")
    private String soyad;

    private String bio;
}
