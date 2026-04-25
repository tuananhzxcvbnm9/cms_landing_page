package com.example.cms.dto;

public record SeoDto(
        String seoTitle,
        String seoDescription,
        String seoKeywords,
        String canonicalUrl,
        String ogImage,
        String robotsDirective
) {}
