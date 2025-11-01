package com.esray.library_api.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.esray.library_api.dto.author.AuthorCreateRequest;
import com.esray.library_api.dto.author.AuthorResponse;
import com.esray.library_api.models.Author;

@Mapper(componentModel = "spring")
public interface AuthorMapper 
{
    @Mapping(target = "key", ignore = true)
    Author toEntity(AuthorCreateRequest req);

    AuthorResponse toResponse(Author entity);
}
