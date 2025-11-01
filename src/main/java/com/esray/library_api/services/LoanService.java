package com.esray.library_api.services;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.esray.library_api.repositories.BookRepository;
import com.esray.library_api.repositories.LoanRepository;
import com.esray.library_api.repositories.ReaderRepository;
import com.esray.library_api.dto.loan.LoanCreateRequest;
import com.esray.library_api.dto.loan.LoanResponse;
import com.esray.library_api.mapper.LoanMapper;
import com.esray.library_api.models.Book;
import com.esray.library_api.models.Loan;
import com.esray.library_api.models.Reader;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class LoanService {

    private final LoanRepository loanRepo;
    private final BookRepository bookRepo;
    private final ReaderRepository readerRepo;
    private final LoanMapper mapper;

    // 📌 Tüm kayıtları listele
    @Transactional(readOnly = true)
    public List<LoanResponse> getAll() {
        return loanRepo.findAll()
                .stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }

    // 📌 Okura göre ödünçleri getir
    @Transactional(readOnly = true)
    public List<LoanResponse> getByReader(UUID readerKey) {
        Reader reader = readerRepo.findById(readerKey)
                .orElseThrow(() -> new IllegalArgumentException("Okur bulunamadı"));
        return loanRepo.findByOkur(reader)
                .stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }

    // 📌 Belirli bir ödünç kaydını getir
    @Transactional(readOnly = true)
    public LoanResponse getById(UUID key) {
        var entity = loanRepo.findById(key).orElseThrow(() -> new IllegalArgumentException("Kayıt bulunamadı"));
        return mapper.toResponse(entity);
    }

    // 📌 Yeni ödünç kaydı oluştur (Kitap alımı)
    public LoanResponse borrow(LoanCreateRequest req) {
        Book book = bookRepo.findById(req.getKitapKey())
                .orElseThrow(() -> new IllegalArgumentException("Kitap bulunamadı"));
        Reader reader = readerRepo.findById(req.getOkurKey())
                .orElseThrow(() -> new IllegalArgumentException("Okur bulunamadı"));

        // Kitap zaten ödünçte mi kontrol et
        boolean alreadyBorrowed = loanRepo.existsByKitapAndGeldiIsFalse(book);
        if (alreadyBorrowed)
            throw new IllegalStateException("Kitap zaten ödünçte");

        // Yeni kayıt oluştur
        Loan loan = mapper.toEntity(req);
        loan.setKey(UUID.randomUUID());
        loan.setOkur(reader);
        loan.setKitap(book);
        loan.setGeldi(false);
        loan.setGelisTarihi(null);
        loanRepo.save(loan);

        return mapper.toResponse(loan);
    }

    // 📌 Kitap iadesi işlemi
    public LoanResponse returnBook(UUID loanKey) {
        Loan loan = loanRepo.findById(loanKey)
                .orElseThrow(() -> new IllegalArgumentException("Ödünç kaydı bulunamadı"));
        if (loan.isGeldi())
            throw new IllegalStateException("Bu kitap zaten iade edilmiş");

        loan.setGeldi(true);
        loan.setGelisTarihi(LocalDate.now());
        loanRepo.save(loan);
        return mapper.toResponse(loan);
    }

    // 📌 Ödünç kaydını sil
    public boolean delete(UUID key) {
        if (!loanRepo.existsById(key))
            return false;
        loanRepo.deleteById(key);
        return true;
    }
}
