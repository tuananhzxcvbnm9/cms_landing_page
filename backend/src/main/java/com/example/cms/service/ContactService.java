package com.example.cms.service;

import com.example.cms.dto.ContactSubmissionRequest;
import com.example.cms.entity.ContactSubmission;
import com.example.cms.repository.ContactSubmissionRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class ContactService {

    private final ContactSubmissionRepository contactSubmissionRepository;

    public ContactService(ContactSubmissionRepository contactSubmissionRepository) {
        this.contactSubmissionRepository = contactSubmissionRepository;
    }

    public ContactSubmission create(ContactSubmissionRequest request) {
        ContactSubmission submission = ContactSubmission.builder()
                .name(request.name())
                .email(request.email())
                .company(request.company())
                .message(request.message())
                .createdAt(Instant.now())
                .build();
        return contactSubmissionRepository.save(submission);
    }

    public List<ContactSubmission> listAll() {
        return contactSubmissionRepository.findAll();
    }
}
