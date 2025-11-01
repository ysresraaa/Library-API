package com.esray.library_api.repositories;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import com.esray.library_api.models.Loan;
import com.esray.library_api.models.Book;
import com.esray.library_api.models.Reader;

public interface LoanRepository extends JpaRepository<Loan, UUID> {

    boolean existsByKitapAndGeldiIsFalse(Book kitap);

    List<Loan> findByOkur(Reader okur);

    // Belirli bir tarih aralığında alınan ödünçler
    List<Loan> findByGelecekTarihBetween(LocalDate start, LocalDate end);

    // Henüz iade edilmemiş kitaplar
    List<Loan> findByGeldiFalse();

    // Gecikmiş ödünçler
    List<Loan> findByGelecekTarihBeforeAndGeldiFalse(LocalDate tarih);
}
