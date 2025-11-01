package com.esray.library_api.services;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import com.esray.library_api.repositories.ShelfRepository;
import com.esray.library_api.dto.shelf.ShelfCreateRequest;
import com.esray.library_api.dto.shelf.ShelfResponse;
import com.esray.library_api.models.Shelf;
import com.esray.library_api.mapper.ShelfMapper;

@Service
@RequiredArgsConstructor
@Transactional
public class ShelfService {
    private final ShelfRepository repo;
    private final ShelfMapper mapper;

    public List<ShelfResponse> getAll() {
        return repo.findAll().stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }

    public ShelfResponse getById(UUID key) {
        var entity = repo.findById(key).orElse(null);
        return entity == null ? null : mapper.toResponse(entity);
    }

    public ShelfResponse create(ShelfCreateRequest req) {
        Shelf entity = mapper.toEntity(req);
        entity.setKey(UUID.randomUUID());
        repo.save(entity);
        return mapper.toResponse(entity);
    }

    public ShelfResponse update(UUID key, ShelfCreateRequest req) {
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
