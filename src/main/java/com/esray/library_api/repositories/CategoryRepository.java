package com.esray.library_api.repositories;

import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import com.esray.library_api.models.Category;

public interface CategoryRepository extends JpaRepository<Category, UUID> {

    // Ada göre arama
    List<Category> findByAdContainingIgnoreCase(String ad);

    // Aynı ad var mı kontrolü
    boolean existsByAdIgnoreCase(String ad);
}
