package com.esray.library_api.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.esray.library_api.models.BookToShelf;
import com.esray.library_api.models.Shelf;
import com.esray.library_api.models.Book;
import java.util.List;
import java.util.UUID;

public interface BookToShelfRepository extends JpaRepository<BookToShelf, UUID> {
    List<BookToShelf> findByRaf(Shelf raf);
    List<BookToShelf> findByKitap(Book kitap);
    boolean existsByRafAndKitap(Shelf raf, Book kitap);
}
