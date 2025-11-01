package com.esray.library_api.services;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import com.esray.library_api.repositories.AuthorRepository;
import com.esray.library_api.dto.author.AuthorCreateRequest;
import com.esray.library_api.dto.author.AuthorResponse;
import com.esray.library_api.models.Author;
import com.esray.library_api.mapper.AuthorMapper;

@Service
@RequiredArgsConstructor
@Transactional
public class AuthorService {
    private final AuthorRepository repo;
    private final AuthorMapper mapper;

    public List<AuthorResponse> getAll() {
        return repo.findAll()
                   .stream()
                   .map(mapper::toResponse)
                   .collect(Collectors.toList());
    }

    public AuthorResponse getById(UUID key) {
        var entity = repo.findById(key).orElse(null);
        return entity == null ? null : mapper.toResponse(entity);
    }

    public AuthorResponse create(AuthorCreateRequest req) {
        Author entity = mapper.toEntity(req);
        entity.setKey(UUID.randomUUID());
        repo.save(entity);
        return mapper.toResponse(entity);
    }

    public AuthorResponse update(UUID key, AuthorCreateRequest req) {
        var entity = repo.findById(key).orElse(null);
        if (entity == null) return null;
        entity.setAd(req.getAd());
        entity.setSoyad(req.getSoyad());
        entity.setBio(req.getBio());
        repo.save(entity);
        return mapper.toResponse(entity);
    }

    public boolean delete(UUID key) {
        if (!repo.existsById(key)) return false;
        repo.deleteById(key);
        return true;
    }
}
