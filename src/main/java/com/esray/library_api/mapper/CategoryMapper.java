package com.esray.library_api.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import com.esray.library_api.dto.category.CategoryCreateRequest;
import com.esray.library_api.dto.category.CategoryResponse;
import com.esray.library_api.models.Category;

@Mapper(componentModel = "spring")
public interface CategoryMapper {

    @Mapping(target = "key", ignore = true)
    Category toEntity(CategoryCreateRequest req);

    CategoryResponse toResponse(Category entity);
}
