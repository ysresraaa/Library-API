package com.esray.library_api.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import com.esray.library_api.dto.bookToShelf.BookToShelfCreateRequest;
import com.esray.library_api.dto.bookToShelf.BookToShelfResponse;
import com.esray.library_api.models.BookToShelf;

@Mapper(componentModel = "spring")
public interface BookToShelfMapper {
    @Mapping(target = "key", ignore = true)
    @Mapping(target = "kitap", ignore = true)
    @Mapping(target = "raf", ignore = true)
    BookToShelf toEntity(BookToShelfCreateRequest req);

    @Mapping(target = "kitapAd", source = "kitap.ad")
    @Mapping(target = "rafAd", source = "raf.ad")
    BookToShelfResponse toResponse(BookToShelf entity);
}
