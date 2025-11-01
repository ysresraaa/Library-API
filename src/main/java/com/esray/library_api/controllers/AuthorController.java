package com.esray.library_api.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.esray.library_api.services.AuthorService;
import com.esray.library_api.dto.author.AuthorCreateRequest;
import com.esray.library_api.dto.author.AuthorResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import java.util.*;

@RestController
@RequestMapping("/api/authors")
@RequiredArgsConstructor
public class AuthorController {
    private final AuthorService service;

    @GetMapping
    public ResponseEntity<?> getAll() {
        var query = service.getAll();
        if (query == null || query.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("message", "Sistemde kayıtlı yazar bulunmamaktadır."));
        }
        return ResponseEntity.ok(query);
    }

    @GetMapping("/{key}")
    public ResponseEntity<?> getById(@PathVariable UUID key) {
        var result = service.getById(key);
        if (result == null)
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", "Yazar bulunamadı"));
        return ResponseEntity.ok(result);
    }

    @PostMapping
    public ResponseEntity<AuthorResponse> create(@Valid @RequestBody AuthorCreateRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(req));
    }

    @PutMapping("/{key}")
    public ResponseEntity<?> update(@PathVariable UUID key, @Valid @RequestBody AuthorCreateRequest req) {
        var updated = service.update(key, req);
        if (updated == null)
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", "Yazar bulunamadı"));
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{key}")
    public ResponseEntity<?> delete(@PathVariable UUID key) {
        boolean deleted = service.delete(key);
        if (!deleted)
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", "Yazar bulunamadı"));
        return ResponseEntity.noContent().build();
    }
}
