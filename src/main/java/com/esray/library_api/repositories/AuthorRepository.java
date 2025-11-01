package com.esray.library_api.repositories;

import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import com.esray.library_api.models.Author;

public interface AuthorRepository extends JpaRepository<Author, UUID> {

    // Ada göre arama (case-insensitive)
    List<Author> findByAdIgnoreCase(String ad);

    // Ada veya soyada göre arama
    List<Author> findByAdContainingIgnoreCaseOrSoyadContainingIgnoreCase(String ad, String soyad);

    // Aynı ad-soyad kombinasyonu var mı?
    boolean existsByAdIgnoreCaseAndSoyadIgnoreCase(String ad, String soyad);
}
