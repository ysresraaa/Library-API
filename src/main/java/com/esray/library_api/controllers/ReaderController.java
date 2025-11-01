package com.esray.library_api.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.esray.library_api.services.ReaderService;
import com.esray.library_api.dto.reader.ReaderCreateRequest;
import com.esray.library_api.dto.reader.ReaderResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import java.util.*;

@RestController
@RequestMapping("/api/readers")
@RequiredArgsConstructor
public class ReaderController {
    private final ReaderService service;

    @GetMapping
    public ResponseEntity<?> getAll() {
        var list = service.getAll();
        if (list.isEmpty())
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("message", "Sistemde kayıtlı okur bulunmamaktadır."));
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{key}")
    public ResponseEntity<?> getById(@PathVariable UUID key) {
        var result = service.getById(key);
        if (result == null)
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", "Okur bulunamadı"));
        return ResponseEntity.ok(result);
    }

    @PostMapping
    public ResponseEntity<ReaderResponse> create(@Valid @RequestBody ReaderCreateRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(req));
    }

    @PutMapping("/{key}")
    public ResponseEntity<?> update(@PathVariable UUID key, @Valid @RequestBody ReaderCreateRequest req) {
        var updated = service.update(key, req);
        if (updated == null)
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", "Okur bulunamadı"));
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{key}")
    public ResponseEntity<?> delete(@PathVariable UUID key) {
        boolean deleted = service.delete(key);
        if (!deleted)
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", "Okur bulunamadı"));
        return ResponseEntity.noContent().build();
    }
}
