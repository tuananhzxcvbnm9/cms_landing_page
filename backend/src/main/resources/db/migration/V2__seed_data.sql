INSERT INTO roles(name) VALUES ('ROLE_ADMIN'), ('ROLE_EDITOR'), ('ROLE_USER');

INSERT INTO users(email, full_name, password_hash, created_at)
VALUES ('admin@demo.com', 'Demo Admin', '$2a$10$wOdkpA7m9xWjgnyWU6vYre5Ey0YgUxj5hbRLK3lULD5uUup7o/ll6', NOW());
-- password: Admin@123

INSERT INTO user_roles(user_id, role_id)
SELECT 1, id FROM roles WHERE name='ROLE_ADMIN';

INSERT INTO site_settings(setting_key, setting_value) VALUES
('site_name', 'Acme CMS Demo'),
('site_url', 'https://example.com'),
('company_name', 'Acme Inc.'),
('company_email', 'hello@example.com');

INSERT INTO seo_metadata(seo_title, seo_description, seo_keywords, canonical_url, og_image, robots_directive)
VALUES ('Acme CMS Landing', 'High performance CMS + Landing page demo', 'cms,landing,page,seo', 'https://example.com', 'https://images.unsplash.com/photo-1460925895917-afdab827c52f', 'index,follow');

INSERT INTO pages(title, slug, type, body, excerpt, status, template, seo_metadata_id, created_at, updated_at)
VALUES ('Home', '/', 'LANDING', 'Welcome to Acme', 'Landing page', 'PUBLISHED', 'default', 1, NOW(), NOW());

INSERT INTO categories(name, slug) VALUES ('Engineering', 'engineering'), ('Marketing', 'marketing');
INSERT INTO tags(name, slug) VALUES ('Next.js', 'nextjs'), ('Spring Boot', 'spring-boot');

INSERT INTO seo_metadata(seo_title, seo_description, seo_keywords, canonical_url, og_image, robots_directive)
VALUES ('How SSR + CMS drives SEO', 'Guide for SEO with SSR and CMS', 'seo,ssr,isr', 'https://example.com/blog/how-ssr-cms-drives-seo', 'https://images.unsplash.com/photo-1498050108023-c5249f4df085', 'index,follow');

INSERT INTO posts(title, slug, excerpt, content, thumbnail, thumbnail_alt, author_name, status, category_id, seo_metadata_id, created_at, updated_at, published_at)
VALUES ('How SSR + CMS drives SEO', 'how-ssr-cms-drives-seo', 'Why SSR matters for organic growth',
'Long-form article body goes here...', 'https://images.unsplash.com/photo-1498050108023-c5249f4df085', 'Developer coding', 'Admin', 'PUBLISHED', 1, 2, NOW(), NOW(), NOW());

INSERT INTO post_tags(post_id, tag_id) VALUES (1, 1), (1, 2);

INSERT INTO testimonials(customer_name, customer_title, quote, rating, visible) VALUES
('Jane Doe', 'CMO at Globex', 'This CMS cut our publishing time by 60%.', 5, true);

INSERT INTO pricing_plans(name, price, billing_cycle, features, highlighted, sort_order, visible) VALUES
('Starter', 29.00, 'month', 'Landing page CMS, blog, SEO metadata', false, 1, true),
('Growth', 99.00, 'month', 'Everything in Starter + advanced analytics', true, 2, true);

INSERT INTO faqs(question, answer, sort_order, visible) VALUES
('Can I manage content without coding?', 'Yes, editors can manage sections and pages from the CMS panel.', 1, true),
('Is this SEO friendly?', 'Yes, with SSR/ISR, metadata and JSON-LD support.', 2, true);
