package com.esray.library_api.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import com.esray.library_api.dto.shelf.ShelfCreateRequest;
import com.esray.library_api.dto.shelf.ShelfResponse;
import com.esray.library_api.models.Shelf;

@Mapper(componentModel = "spring")
public interface ShelfMapper {

    @Mapping(target = "key", ignore = true)
    Shelf toEntity(ShelfCreateRequest req);

    ShelfResponse toResponse(Shelf entity);
}
