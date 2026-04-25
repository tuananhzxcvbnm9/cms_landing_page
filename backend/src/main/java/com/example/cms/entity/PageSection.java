package com.example.cms.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "page_sections")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PageSection {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "page_id", nullable = false)
    private Page page;

    @Column(nullable = false)
    private String sectionType;

    private String title;
    private String subtitle;

    @Column(columnDefinition = "TEXT")
    private String content;

    private String imageUrl;
    private String buttonText;
    private String buttonLink;

    @Column(nullable = false)
    private Integer sortOrder;

    @Column(nullable = false)
    private Boolean visible;

    @Column(columnDefinition = "TEXT")
    private String configJson;
}
