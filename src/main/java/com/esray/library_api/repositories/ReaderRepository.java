package com.esray.library_api.repositories;

import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import com.esray.library_api.models.Reader;

public interface ReaderRepository extends JpaRepository<Reader, UUID> {

    // Ad veya soyadla arama
    List<Reader> findByAdContainingIgnoreCaseOrSoyadContainingIgnoreCase(String ad, String soyad);

    // Telefon numarasına göre sorgulama
    Reader findByTelefon(String telefon);

    // Aynı telefon kayıtlı mı
    boolean existsByTelefon(String telefon);
}
