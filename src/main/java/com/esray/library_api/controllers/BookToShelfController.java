package com.esray.library_api.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.esray.library_api.services.BookToShelfService;
import com.esray.library_api.dto.bookToShelf.*;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import java.util.*;

@RestController
@RequestMapping("/api/book-to-shelf")
@RequiredArgsConstructor
public class BookToShelfController {
    private final BookToShelfService service;

    @GetMapping
    public ResponseEntity<?> getAll() {
        var list = service.getAll();
        if (list.isEmpty())
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("message", "Hiçbir kitap raf ilişkisi bulunmamaktadır."));
        return ResponseEntity.ok(list);
    }

    @PostMapping
    public ResponseEntity<BookToShelfResponse> create(@Valid @RequestBody BookToShelfCreateRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(req));
    }

    @DeleteMapping("/{key}")
    public ResponseEntity<?> delete(@PathVariable UUID key) {
        service.delete(key);
        return ResponseEntity.noContent().build();
    }
}
