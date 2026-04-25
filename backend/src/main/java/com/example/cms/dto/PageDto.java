package com.example.cms.dto;

import com.example.cms.entity.enums.ContentStatus;
import com.example.cms.entity.enums.PageType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record PageDto(
        Long id,
        @NotBlank String title,
        @NotBlank String slug,
        @NotNull PageType type,
        String body,
        String excerpt,
        @NotNull ContentStatus status,
        String template,
        SeoDto seo
) {}
