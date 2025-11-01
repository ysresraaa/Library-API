package com.esray.library_api.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import com.esray.library_api.dto.book.BookCreateRequest;
import com.esray.library_api.dto.book.BookResponse;
import com.esray.library_api.models.Book;

@Mapper(componentModel = "spring")
public interface BookMapper {

    @Mapping(target = "key", ignore = true)
    @Mapping(target = "kategori", ignore = true)
    @Mapping(target = "yazar", ignore = true)
    Book toEntity(BookCreateRequest req);

    @Mapping(target = "kategoriAd", source = "kategori.ad")
    @Mapping(target = "yazarAd", expression = "java(entity.getYazar().getAd() + \" \" + entity.getYazar().getSoyad())")
    BookResponse toResponse(Book entity);
}
