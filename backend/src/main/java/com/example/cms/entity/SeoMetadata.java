package com.example.cms.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "seo_metadata")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SeoMetadata {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String seoTitle;

    @Column(nullable = false, length = 500)
    private String seoDescription;

    private String seoKeywords;
    private String canonicalUrl;
    private String ogImage;

    @Builder.Default
    private String robotsDirective = "index,follow";
}
