package com.esray.library_api.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import com.esray.library_api.dto.reader.ReaderCreateRequest;
import com.esray.library_api.dto.reader.ReaderResponse;
import com.esray.library_api.models.Reader;

@Mapper(componentModel = "spring")
public interface ReaderMapper {

    @Mapping(target = "key", ignore = true)
    Reader toEntity(ReaderCreateRequest req);

    ReaderResponse toResponse(Reader entity);
}
