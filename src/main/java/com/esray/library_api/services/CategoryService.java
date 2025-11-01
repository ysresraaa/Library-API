package com.esray.library_api.services;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import com.esray.library_api.repositories.CategoryRepository;
import com.esray.library_api.dto.category.CategoryCreateRequest;
import com.esray.library_api.dto.category.CategoryResponse;
import com.esray.library_api.models.Category;
import com.esray.library_api.mapper.CategoryMapper;

@Service
@RequiredArgsConstructor
@Transactional
public class CategoryService {
    private final CategoryRepository repo;
    private final CategoryMapper mapper;

    public List<CategoryResponse> getAll() {
        return repo.findAll().stream().map(mapper::toResponse).collect(Collectors.toList());
    }

    public CategoryResponse getById(UUID key) {
        var entity = repo.findById(key).orElse(null);
        return entity == null ? null : mapper.toResponse(entity);
    }

    public CategoryResponse create(CategoryCreateRequest req) {
        Category entity = mapper.toEntity(req);
        entity.setKey(UUID.randomUUID());
        repo.save(entity);
        return mapper.toResponse(entity);
    }

    public CategoryResponse update(UUID key, CategoryCreateRequest req) {
        var entity = repo.findById(key).orElse(null);
        if (entity == null) return null;
        entity.setAd(req.getAd());
        repo.save(entity);
        return mapper.toResponse(entity);
    }

    public boolean delete(UUID key) {
        if (!repo.existsById(key)) return false;
        repo.deleteById(key);
        return true;
    }
}
