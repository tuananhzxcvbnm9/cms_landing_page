package com.example.cms.service;

import com.example.cms.dto.PageDto;
import com.example.cms.entity.Page;
import com.example.cms.exception.NotFoundException;
import com.example.cms.mapper.CmsMapper;
import com.example.cms.repository.PageRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class PageService {

    private final PageRepository pageRepository;

    public PageService(PageRepository pageRepository) {
        this.pageRepository = pageRepository;
    }

    public List<PageDto> findAll() {
        return pageRepository.findAll().stream().map(CmsMapper::toPageDto).toList();
    }

    public PageDto findBySlug(String slug) {
        Page page = pageRepository.findBySlug(slug).orElseThrow(() -> new NotFoundException("Page not found"));
        return CmsMapper.toPageDto(page);
    }

    public PageDto upsert(PageDto dto) {
        Page page = dto.id() == null ? new Page() : pageRepository.findById(dto.id()).orElse(new Page());
        page.setTitle(dto.title());
        page.setSlug(dto.slug());
        page.setType(dto.type());
        page.setBody(dto.body());
        page.setExcerpt(dto.excerpt());
        page.setStatus(dto.status());
        page.setTemplate(dto.template());
        page.setSeoMetadata(CmsMapper.toSeoEntity(dto.seo()));
        if (page.getCreatedAt() == null) {
            page.setCreatedAt(Instant.now());
        }
        page.setUpdatedAt(Instant.now());
        return CmsMapper.toPageDto(pageRepository.save(page));
    }
}
