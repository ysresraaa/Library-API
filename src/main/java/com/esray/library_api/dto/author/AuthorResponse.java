package com.esray.library_api.dto.author;

import java.util.UUID;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class AuthorResponse {
  private UUID key;
  private String ad;
  private String soyad;
  private String bio;
}
