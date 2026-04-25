package com.example.cms.controller;

import com.example.cms.dto.ApiResponse;
import com.example.cms.dto.PageDto;
import com.example.cms.service.PageService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class PageController {

    private final PageService pageService;

    public PageController(PageService pageService) {
        this.pageService = pageService;
    }

    @GetMapping("/public/pages/slug/{slug}")
    public ResponseEntity<ApiResponse<PageDto>> getPublicPageBySlug(@PathVariable String slug) {
        return ResponseEntity.ok(ApiResponse.<PageDto>builder().success(true).data(pageService.findBySlug(slug)).build());
    }

    @GetMapping("/pages")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_EDITOR')")
    public ResponseEntity<ApiResponse<List<PageDto>>> getAll() {
        return ResponseEntity.ok(ApiResponse.<List<PageDto>>builder().success(true).data(pageService.findAll()).build());
    }

    @PostMapping("/pages")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_EDITOR')")
    public ResponseEntity<ApiResponse<PageDto>> upsert(@Valid @RequestBody PageDto request) {
        return ResponseEntity.ok(ApiResponse.<PageDto>builder().success(true).data(pageService.upsert(request)).build());
    }
}
