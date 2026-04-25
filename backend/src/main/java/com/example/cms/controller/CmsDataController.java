package com.example.cms.controller;

import com.example.cms.dto.ApiResponse;
import com.example.cms.entity.*;
import com.example.cms.repository.*;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class CmsDataController {

    private final CategoryRepository categoryRepository;
    private final TagRepository tagRepository;
    private final TestimonialRepository testimonialRepository;
    private final PricingPlanRepository pricingPlanRepository;
    private final FaqRepository faqRepository;
    private final SiteSettingRepository siteSettingRepository;

    public CmsDataController(CategoryRepository categoryRepository, TagRepository tagRepository, TestimonialRepository testimonialRepository,
                             PricingPlanRepository pricingPlanRepository, FaqRepository faqRepository, SiteSettingRepository siteSettingRepository) {
        this.categoryRepository = categoryRepository;
        this.tagRepository = tagRepository;
        this.testimonialRepository = testimonialRepository;
        this.pricingPlanRepository = pricingPlanRepository;
        this.faqRepository = faqRepository;
        this.siteSettingRepository = siteSettingRepository;
    }

    @GetMapping("/public/categories")
    public ResponseEntity<ApiResponse<List<Category>>> categoriesPublic() {
        return ResponseEntity.ok(ApiResponse.<List<Category>>builder().success(true).data(categoryRepository.findAll()).build());
    }

    @GetMapping("/public/tags")
    public ResponseEntity<ApiResponse<List<Tag>>> tagsPublic() {
        return ResponseEntity.ok(ApiResponse.<List<Tag>>builder().success(true).data(tagRepository.findAll()).build());
    }

    @GetMapping("/public/testimonials")
    public ResponseEntity<ApiResponse<List<Testimonial>>> testimonialsPublic() {
        return ResponseEntity.ok(ApiResponse.<List<Testimonial>>builder().success(true).data(testimonialRepository.findAll()).build());
    }

    @GetMapping("/public/pricing-plans")
    public ResponseEntity<ApiResponse<List<PricingPlan>>> pricingPublic() {
        return ResponseEntity.ok(ApiResponse.<List<PricingPlan>>builder().success(true).data(pricingPlanRepository.findAll()).build());
    }

    @GetMapping("/public/faqs")
    public ResponseEntity<ApiResponse<List<Faq>>> faqPublic() {
        return ResponseEntity.ok(ApiResponse.<List<Faq>>builder().success(true).data(faqRepository.findAll()).build());
    }

    @GetMapping("/public/site-settings")
    public ResponseEntity<ApiResponse<List<SiteSetting>>> settingsPublic() {
        return ResponseEntity.ok(ApiResponse.<List<SiteSetting>>builder().success(true).data(siteSettingRepository.findAll()).build());
    }

    @PostMapping("/categories")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_EDITOR')")
    public ResponseEntity<ApiResponse<Category>> upsertCategory(@RequestBody Category category) {
        return ResponseEntity.ok(ApiResponse.<Category>builder().success(true).data(categoryRepository.save(category)).build());
    }

    @PostMapping("/tags")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_EDITOR')")
    public ResponseEntity<ApiResponse<Tag>> upsertTag(@RequestBody Tag tag) {
        return ResponseEntity.ok(ApiResponse.<Tag>builder().success(true).data(tagRepository.save(tag)).build());
    }

    @PostMapping("/testimonials")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_EDITOR')")
    public ResponseEntity<ApiResponse<Testimonial>> upsertTestimonial(@RequestBody Testimonial testimonial) {
        return ResponseEntity.ok(ApiResponse.<Testimonial>builder().success(true).data(testimonialRepository.save(testimonial)).build());
    }

    @PostMapping("/pricing-plans")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_EDITOR')")
    public ResponseEntity<ApiResponse<PricingPlan>> upsertPricing(@RequestBody PricingPlan plan) {
        return ResponseEntity.ok(ApiResponse.<PricingPlan>builder().success(true).data(pricingPlanRepository.save(plan)).build());
    }

    @PostMapping("/faqs")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_EDITOR')")
    public ResponseEntity<ApiResponse<Faq>> upsertFaq(@RequestBody Faq faq) {
        return ResponseEntity.ok(ApiResponse.<Faq>builder().success(true).data(faqRepository.save(faq)).build());
    }

    @PostMapping("/site-settings")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_EDITOR')")
    public ResponseEntity<ApiResponse<SiteSetting>> upsertSetting(@RequestBody SiteSetting setting) {
        return ResponseEntity.ok(ApiResponse.<SiteSetting>builder().success(true).data(siteSettingRepository.save(setting)).build());
    }
}
