package com.example.cms.mapper;

import com.example.cms.dto.PageDto;
import com.example.cms.dto.PostDto;
import com.example.cms.dto.SeoDto;
import com.example.cms.entity.*;

public final class CmsMapper {
    private CmsMapper() {}

    public static SeoDto toSeoDto(SeoMetadata seo) {
        if (seo == null) return null;
        return new SeoDto(seo.getSeoTitle(), seo.getSeoDescription(), seo.getSeoKeywords(), seo.getCanonicalUrl(), seo.getOgImage(), seo.getRobotsDirective());
    }

    public static SeoMetadata toSeoEntity(SeoDto dto) {
        if (dto == null) return null;
        return SeoMetadata.builder()
                .seoTitle(dto.seoTitle())
                .seoDescription(dto.seoDescription())
                .seoKeywords(dto.seoKeywords())
                .canonicalUrl(dto.canonicalUrl())
                .ogImage(dto.ogImage())
                .robotsDirective(dto.robotsDirective() == null ? "index,follow" : dto.robotsDirective())
                .build();
    }

    public static PageDto toPageDto(Page page) {
        return new PageDto(page.getId(), page.getTitle(), page.getSlug(), page.getType(), page.getBody(), page.getExcerpt(), page.getStatus(), page.getTemplate(), toSeoDto(page.getSeoMetadata()));
    }

    public static PostDto toPostDto(Post post) {
        return new PostDto(post.getId(), post.getTitle(), post.getSlug(), post.getExcerpt(), post.getContent(), post.getThumbnail(), post.getThumbnailAlt(), post.getAuthorName(), post.getStatus(),
                post.getCategory() != null ? post.getCategory().getId() : null,
                post.getTags().stream().map(Tag::getId).collect(java.util.stream.Collectors.toSet()),
                toSeoDto(post.getSeoMetadata()));
    }
}
