package com.esray.library_api.services;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import com.esray.library_api.repositories.ReaderRepository;
import com.esray.library_api.dto.reader.ReaderCreateRequest;
import com.esray.library_api.dto.reader.ReaderResponse;
import com.esray.library_api.models.Reader;
import com.esray.library_api.mapper.ReaderMapper;

@Service
@RequiredArgsConstructor
@Transactional
public class ReaderService {
    private final ReaderRepository repo;
    private final ReaderMapper mapper;

    public List<ReaderResponse> getAll() {
        return repo.findAll().stream().map(mapper::toResponse).collect(Collectors.toList());
    }

    public ReaderResponse getById(UUID key) {
        var entity = repo.findById(key).orElse(null);
        return entity == null ? null : mapper.toResponse(entity);
    }

    public ReaderResponse create(ReaderCreateRequest req) {
        Reader entity = mapper.toEntity(req);
        entity.setKey(UUID.randomUUID());
        repo.save(entity);
        return mapper.toResponse(entity);
    }

    public ReaderResponse update(UUID key, ReaderCreateRequest req) {
        var entity = repo.findById(key).orElse(null);
        if (entity == null) return null;
        entity.setAd(req.getAd());
        entity.setSoyad(req.getSoyad());
        entity.setTelefon(req.getTelefon());
        repo.save(entity);
        return mapper.toResponse(entity);
    }

    public boolean delete(UUID key) {
        if (!repo.existsById(key)) return false;
        repo.deleteById(key);
        return true;
    }
}
