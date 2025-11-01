package com.esray.library_api.repositories;

import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import com.esray.library_api.models.Book;
import com.esray.library_api.models.Author;
import com.esray.library_api.models.Category;

public interface BookRepository extends JpaRepository<Book, UUID>, JpaSpecificationExecutor<Book> {

    // Ada göre filtreleme
    List<Book> findByAdContainingIgnoreCase(String ad);

    // Kategoriye göre kitaplar
    List<Book> findByKategori(Category kategori);

    // Yazara göre kitaplar
    List<Book> findByYazar(Author yazar);

    // Aynı isimde kitap var mı (case-insensitive)
    boolean existsByAdIgnoreCase(String ad);

    // Kategori veya yazar bazlı arama (combined)
    List<Book> findByKategoriOrYazar(Category kategori, Author yazar);
}
