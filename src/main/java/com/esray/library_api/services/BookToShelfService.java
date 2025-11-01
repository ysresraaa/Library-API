package com.esray.library_api.services;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import com.esray.library_api.repositories.BookToShelfRepository;
import com.esray.library_api.repositories.BookRepository;
import com.esray.library_api.repositories.ShelfRepository;
import com.esray.library_api.models.BookToShelf;
import com.esray.library_api.dto.bookToShelf.*;
import com.esray.library_api.mapper.BookToShelfMapper;
import com.esray.library_api.models.Book;
import com.esray.library_api.models.Shelf;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

@Service
@RequiredArgsConstructor
@Transactional
public class BookToShelfService {
    private final BookToShelfRepository repo;
    private final BookRepository bookRepo;
    private final ShelfRepository shelfRepo;
    private final BookToShelfMapper mapper;

    public List<BookToShelfResponse> getAll() {
        return repo.findAll().stream().map(mapper::toResponse).collect(Collectors.toList());
    }

    public BookToShelfResponse create(BookToShelfCreateRequest req) {
        Book book = bookRepo.findById(req.getKitapKey())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Kitap bulunamadı"));
        Shelf shelf = shelfRepo.findById(req.getRafKey())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Raf bulunamadı"));

        if (repo.existsByRafAndKitap(shelf, book))
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Bu kitap zaten bu rafta kayıtlı");

        BookToShelf entity = mapper.toEntity(req);
        entity.setKey(UUID.randomUUID());
        entity.setKitap(book);
        entity.setRaf(shelf);
        repo.save(entity);

        return mapper.toResponse(entity);
    }

    public boolean delete(UUID key) {
        if (!repo.existsById(key))
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Kayıt bulunamadı");
        repo.deleteById(key);
        return true;
    }
}
