package com.esray.library_api.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.esray.library_api.models.Shelf;
import java.util.List;
import java.util.UUID;

public interface ShelfRepository extends JpaRepository<Shelf, UUID> {

    boolean existsByAdIgnoreCase(String ad);

    List<Shelf> findByAdContainingIgnoreCase(String ad);
}
