package com.example.cms.controller;

import com.example.cms.dto.ApiResponse;
import com.example.cms.dto.PostDto;
import com.example.cms.service.PostService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class PostController {

    private final PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    @GetMapping("/public/posts")
    public ResponseEntity<ApiResponse<org.springframework.data.domain.Page<PostDto>>> listPublic(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return ResponseEntity.ok(ApiResponse.<org.springframework.data.domain.Page<PostDto>>builder().success(true).data(postService.list(page, size)).build());
    }

    @GetMapping("/public/posts/{slug}")
    public ResponseEntity<ApiResponse<PostDto>> detail(@PathVariable String slug) {
        return ResponseEntity.ok(ApiResponse.<PostDto>builder().success(true).data(postService.findBySlug(slug)).build());
    }

    @PostMapping("/posts")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_EDITOR')")
    public ResponseEntity<ApiResponse<PostDto>> upsert(@Valid @RequestBody PostDto request) {
        return ResponseEntity.ok(ApiResponse.<PostDto>builder().success(true).data(postService.upsert(request)).build());
    }
}
