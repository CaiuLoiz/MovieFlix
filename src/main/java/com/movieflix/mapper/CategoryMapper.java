package com.movieflix.mapper;

import com.movieflix.controller.request.CategoryRequest;
import com.movieflix.controller.response.CategoryResponse;
import com.movieflix.entity.Category;
import lombok.experimental.UtilityClass;

@UtilityClass
public class CategoryMapper {
    public static Category toCategory(CategoryRequest request) {
        return Category
                .builder()
                .name(request.name())
                .build();
    }
    public static CategoryResponse toCategoryResponse(Category response) {
        return CategoryResponse
                .builder()
                .id(response.getId())
                .name(response.getName())
                .build();
    }
}
