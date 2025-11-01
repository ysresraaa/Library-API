package com.esray.library_api.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.esray.library_api.services.BookService;
import com.esray.library_api.dto.book.BookCreateRequest;
import com.esray.library_api.dto.book.BookResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import java.util.*;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {
    private final BookService service;

    @GetMapping
    public ResponseEntity<?> getAll() {
        var list = service.getAll();
        if (list.isEmpty())
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("message", "Sistemde kayıtlı kitap bulunmamaktadır."));
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{key}")
    public ResponseEntity<?> getById(@PathVariable UUID key) {
        var result = service.getById(key);
        if (result == null)
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", "Kitap bulunamadı"));
        return ResponseEntity.ok(result);
    }

    @PostMapping
    public ResponseEntity<BookResponse> create(@Valid @RequestBody BookCreateRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(req));
    }

    @PutMapping("/{key}")
    public ResponseEntity<?> update(@PathVariable UUID key, @Valid @RequestBody BookCreateRequest req) {
        var updated = service.update(key, req);
        if (updated == null)
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", "Kitap bulunamadı"));
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{key}")
    public ResponseEntity<?> delete(@PathVariable UUID key) {
        boolean deleted = service.delete(key);
        if (!deleted)
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", "Kitap bulunamadı"));
        return ResponseEntity.noContent().build();
    }
}
