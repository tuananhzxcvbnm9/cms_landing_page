# CMS + Landing Page (Spring Boot 3 + Next.js 14)

## 1) Phân tích yêu cầu
- Hệ thống tách **Backend API** và **Frontend SSR** rõ ràng để dễ scale.
- Public site tập trung SEO/SSR, Admin CMS tập trung CRUD nội dung.
- Demo production-ready: có migration, seed data, auth JWT, Docker Compose.

## 2) Vì sao Next.js tốt hơn React SPA cho SEO + SSR
- React SPA render client-side, bot index phụ thuộc JS execution.
- Next.js App Router hỗ trợ **SSR/SSG/ISR**, metadata server-side, sitemap/robots native.
- Tối ưu Core Web Vitals tốt hơn nhờ Server Components + phân tách client bundle.

## 3) Kiến trúc tổng thể
- **Frontend (Next.js 14)**: Public pages SEO + Admin CSR.
- **Backend (Spring Boot 3)**: REST API, JWT auth, RBAC, validation, exception handling.
- **DB (PostgreSQL)**: lưu content, taxonomy, SEO metadata, settings.

## 4) Cấu trúc thư mục backend
```txt
backend/src/main/java/com/example/cms/
  config/           # Security + CORS
  controller/       # Auth, Page, Post, Contact, CMS data
  dto/              # request/response DTO
  entity/           # JPA entities + enums
  exception/        # global exception handling
  mapper/           # entity-dto mapping
  repository/       # JPA repository
  security/         # JWT service/filter/userdetails
  service/          # business logic
backend/src/main/resources/
  application.yml
  db/migration/
```

## 5) Cấu trúc thư mục frontend
```txt
frontend/
  app/              # routes + layouts + metadata + sitemap/robots
  components/       # UI shared + SEO components
  lib/              # env/config
  services/         # API client
  types/            # TS types
  middleware.ts     # admin guard
```

## 6) Database design + quan hệ
- `users` N-N `roles` qua `user_roles`.
- `pages` 1-1 `seo_metadata`, `pages` 1-N `page_sections`.
- `posts` N-1 `categories`, N-N `tags` qua `post_tags`, `posts` 1-1 `seo_metadata`.
- Bảng hỗ trợ: `faqs`, `pricing_plans`, `testimonials`, `site_settings`, `contact_submissions`.

## 7) Content model CMS
- **Page**: title/slug/type/body/excerpt/status/template/seo.
- **PageSection**: sectionType + sortOrder + visible + configJson.
- **Post**: title/slug/excerpt/content/thumbnail/category/tags/status/seo.

## 8) Chiến lược render SSR/SSG/ISR/CSR
- `/` landing: **ISR (revalidate=120s)**.
- `/blog`, `/blog/[slug]`: **ISR** + metadata động.
- `/pricing`, `/faq`, static legal pages: **ISR dài (300~3600s)**.
- `/admin/**`: **CSR** cho dashboard/editor/form nội bộ.

## 9) SEO strategy theo loại trang
- Metadata chuẩn: title/description/canonical/OG/Twitter.
- JSON-LD: Organization (home), Article (blog detail), FAQPage (faq).
- `sitemap.ts` + `robots.ts`.
- `robots: noindex,nofollow` cho admin layout.

## 10) API endpoints
- Auth: `/api/auth/login`, `/api/auth/register`
- Pages: `/api/pages`, `/api/public/pages/slug/{slug}`
- Posts: `/api/posts`, `/api/public/posts`, `/api/public/posts/{slug}`
- CMS data: `/api/categories`, `/api/tags`, `/api/testimonials`, `/api/pricing-plans`, `/api/faqs`, `/api/site-settings`
- Contact: `/api/public/contact-submissions`, `/api/contact-submissions`

## 11) Backend source code theo file
- Xem toàn bộ trong `backend/src/main/java/com/example/cms/**`.
- Tách rõ entity/repository/service/controller/security/config/exception.

## 12) Frontend source code theo file
- Xem toàn bộ trong `frontend/app/**`, `frontend/components/**`, `frontend/services/**`, `frontend/lib/**`, `frontend/types/**`.

## 13) Metadata, sitemap, robots, JSON-LD
- `frontend/app/layout.tsx`: global metadata.
- `frontend/app/blog/[slug]/page.tsx`: `generateMetadata` động.
- `frontend/app/sitemap.ts`, `frontend/app/robots.ts`.
- `frontend/components/seo/JsonLd.tsx` + các trang dùng JSON-LD.

## 14) Auth flow
1. Admin login -> backend verify (Spring Security).
2. Backend trả JWT.
3. Frontend lưu token/cookie và gọi API protected.
4. Backend filter `JwtAuthFilter` validate token và inject security context.

## 15) Seed data
- Flyway `V2__seed_data.sql` tạo role, admin user, page home, category/tag, post, faq, pricing, testimonial, setting.
- Admin demo:
  - Email: `admin@demo.com`
  - Password: `Admin@123`

## 16) Hướng dẫn chạy local
```bash
# Terminal 1 - DB
cd /workspace/cms_landing_page
docker compose up -d db

# Terminal 2 - Backend
cd backend
mvn spring-boot:run

# Terminal 3 - Frontend
cd frontend
npm install
npm run dev
```

## 17) Build production
```bash
cd /workspace/cms_landing_page
docker compose up --build
```

## 18) Gợi ý tối ưu SEO nâng cao
- Thêm Search Console/Bing Webmaster.
- Tự động ping sitemap khi publish.
- Ảnh WebP/AVIF + blur placeholder.
- Internal link engine từ CMS.
- Add schema Product/Offer chi tiết theo plan.

## 19) Gợi ý triển khai production
- VPS: Nginx reverse proxy + SSL + Docker Compose.
- AWS: ECS Fargate + RDS PostgreSQL + CloudFront.
- K8s: tách frontend/backend workloads, HPA, Ingress, cert-manager.
- CI/CD: GitHub Actions build/test/deploy, scan security và migrate DB tự động.
