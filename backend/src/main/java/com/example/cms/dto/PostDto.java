package com.example.cms.dto;

import com.example.cms.entity.enums.ContentStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Set;

public record PostDto(
        Long id,
        @NotBlank String title,
        @NotBlank String slug,
        String excerpt,
        @NotBlank String content,
        String thumbnail,
        String thumbnailAlt,
        String authorName,
        @NotNull ContentStatus status,
        Long categoryId,
        Set<Long> tagIds,
        SeoDto seo
) {}
