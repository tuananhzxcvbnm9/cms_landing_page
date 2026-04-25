package com.example.cms.controller;

import com.example.cms.dto.ApiResponse;
import com.example.cms.dto.ContactSubmissionRequest;
import com.example.cms.entity.ContactSubmission;
import com.example.cms.service.ContactService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ContactController {

    private final ContactService contactService;

    public ContactController(ContactService contactService) {
        this.contactService = contactService;
    }

    @PostMapping("/public/contact-submissions")
    public ResponseEntity<ApiResponse<ContactSubmission>> submit(@Valid @RequestBody ContactSubmissionRequest request) {
        return ResponseEntity.ok(ApiResponse.<ContactSubmission>builder().success(true).data(contactService.create(request)).message("Submitted").build());
    }

    @GetMapping("/contact-submissions")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_EDITOR')")
    public ResponseEntity<ApiResponse<List<ContactSubmission>>> list() {
        return ResponseEntity.ok(ApiResponse.<List<ContactSubmission>>builder().success(true).data(contactService.listAll()).build());
    }
}
