package com.example.cms.repository;

import com.example.cms.entity.Page;
import com.example.cms.entity.enums.ContentStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PageRepository extends JpaRepository<Page, Long> {
    Optional<Page> findBySlug(String slug);
    List<Page> findByStatus(ContentStatus status);
}
