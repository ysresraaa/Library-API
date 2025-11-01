package com.esray.library_api.services;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import com.esray.library_api.repositories.BookRepository;
import com.esray.library_api.repositories.AuthorRepository;
import com.esray.library_api.repositories.CategoryRepository;
import com.esray.library_api.dto.book.BookCreateRequest;
import com.esray.library_api.dto.book.BookResponse;
import com.esray.library_api.mapper.BookMapper;

@Service
@RequiredArgsConstructor
@Transactional
public class BookService {
    private final BookRepository repo;
    private final AuthorRepository authorRepo;
    private final CategoryRepository categoryRepo;
    private final BookMapper mapper;

    public List<BookResponse> getAll() {
        return repo.findAll().stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }

    public BookResponse getById(UUID key) {
        var entity = repo.findById(key)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Kitap bulunamadı"));
        return mapper.toResponse(entity);
    }

    public BookResponse create(BookCreateRequest req) {
        var author = authorRepo.findById(req.getYazarKey())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Yazar bulunamadı"));
        var category = categoryRepo.findById(req.getKategoriKey())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Kategori bulunamadı"));

        var entity = mapper.toEntity(req);
        entity.setKey(UUID.randomUUID());
        entity.setYazar(author);
        entity.setKategori(category);
        repo.save(entity);

        return mapper.toResponse(entity);
    }

    public BookResponse update(UUID key, BookCreateRequest req) {
        var entity = repo.findById(key)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Kitap bulunamadı"));

        var author = authorRepo.findById(req.getYazarKey())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Yazar bulunamadı"));
        var category = categoryRepo.findById(req.getKategoriKey())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Kategori bulunamadı"));

        entity.setAd(req.getAd());
        entity.setYazar(author);
        entity.setKategori(category);
        repo.save(entity);

        return mapper.toResponse(entity);
    }

    public boolean delete(UUID key) {
        if (!repo.existsById(key))
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Kitap bulunamadı");

        repo.deleteById(key);
        return true;
    }
}

