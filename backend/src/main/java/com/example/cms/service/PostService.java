package com.example.cms.service;

import com.example.cms.dto.PostDto;
import com.example.cms.entity.Post;
import com.example.cms.exception.NotFoundException;
import com.example.cms.mapper.CmsMapper;
import com.example.cms.repository.CategoryRepository;
import com.example.cms.repository.PostRepository;
import com.example.cms.repository.TagRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.HashSet;

@Service
public class PostService {

    private final PostRepository postRepository;
    private final CategoryRepository categoryRepository;
    private final TagRepository tagRepository;

    public PostService(PostRepository postRepository, CategoryRepository categoryRepository, TagRepository tagRepository) {
        this.postRepository = postRepository;
        this.categoryRepository = categoryRepository;
        this.tagRepository = tagRepository;
    }

    public org.springframework.data.domain.Page<PostDto> list(int page, int size) {
        return postRepository.findAll(PageRequest.of(page, size)).map(CmsMapper::toPostDto);
    }

    public PostDto findBySlug(String slug) {
        return CmsMapper.toPostDto(postRepository.findBySlug(slug).orElseThrow(() -> new NotFoundException("Post not found")));
    }

    public PostDto upsert(PostDto dto) {
        Post post = dto.id() == null ? new Post() : postRepository.findById(dto.id()).orElse(new Post());
        post.setTitle(dto.title());
        post.setSlug(dto.slug());
        post.setExcerpt(dto.excerpt());
        post.setContent(dto.content());
        post.setThumbnail(dto.thumbnail());
        post.setThumbnailAlt(dto.thumbnailAlt());
        post.setAuthorName(dto.authorName());
        post.setStatus(dto.status());
        post.setSeoMetadata(CmsMapper.toSeoEntity(dto.seo()));
        if (dto.categoryId() != null) {
            post.setCategory(categoryRepository.findById(dto.categoryId()).orElseThrow(() -> new NotFoundException("Category not found")));
        }
        if (dto.tagIds() != null) {
            post.setTags(new HashSet<>(tagRepository.findAllById(dto.tagIds())));
        }
        if (post.getCreatedAt() == null) {
            post.setCreatedAt(Instant.now());
        }
        post.setUpdatedAt(Instant.now());
        if (post.getPublishedAt() == null && post.getStatus().name().equals("PUBLISHED")) {
            post.setPublishedAt(Instant.now());
        }
        return CmsMapper.toPostDto(postRepository.save(post));
    }
}
