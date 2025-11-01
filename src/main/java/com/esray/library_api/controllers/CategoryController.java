package com.esray.library_api.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.esray.library_api.services.CategoryService;
import com.esray.library_api.dto.category.CategoryCreateRequest;
import com.esray.library_api.dto.category.CategoryResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import java.util.*;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategoryController {
    private final CategoryService service;

    @GetMapping
    public ResponseEntity<?> getAll() {
        var list = service.getAll();
        if (list.isEmpty())
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("message", "Sistemde kayıtlı kategori bulunmamaktadır."));
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{key}")
    public ResponseEntity<?> getById(@PathVariable UUID key) {
        var result = service.getById(key);
        if (result == null)
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", "Kategori bulunamadı"));
        return ResponseEntity.ok(result);
    }

    @PostMapping
    public ResponseEntity<CategoryResponse> create(@Valid @RequestBody CategoryCreateRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(req));
    }

    @PutMapping("/{key}")
    public ResponseEntity<?> update(@PathVariable UUID key, @Valid @RequestBody CategoryCreateRequest req) {
        var updated = service.update(key, req);
        if (updated == null)
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", "Kategori bulunamadı"));
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{key}")
    public ResponseEntity<?> delete(@PathVariable UUID key) {
        boolean deleted = service.delete(key);
        if (!deleted)
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", "Kategori bulunamadı"));
        return ResponseEntity.noContent().build();
    }
}
