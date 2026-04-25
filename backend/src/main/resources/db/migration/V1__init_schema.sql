CREATE TABLE roles (
  id BIGSERIAL PRIMARY KEY,
  name VARCHAR(64) UNIQUE NOT NULL
);

CREATE TABLE users (
  id BIGSERIAL PRIMARY KEY,
  email VARCHAR(100) UNIQUE NOT NULL,
  full_name VARCHAR(150) NOT NULL,
  password_hash VARCHAR(255) NOT NULL,
  created_at TIMESTAMP NOT NULL
);

CREATE TABLE user_roles (
  user_id BIGINT NOT NULL REFERENCES users(id) ON DELETE CASCADE,
  role_id BIGINT NOT NULL REFERENCES roles(id) ON DELETE CASCADE,
  PRIMARY KEY (user_id, role_id)
);

CREATE TABLE seo_metadata (
  id BIGSERIAL PRIMARY KEY,
  seo_title VARCHAR(255) NOT NULL,
  seo_description VARCHAR(500) NOT NULL,
  seo_keywords VARCHAR(255),
  canonical_url VARCHAR(255),
  og_image VARCHAR(255),
  robots_directive VARCHAR(255)
);

CREATE TABLE pages (
  id BIGSERIAL PRIMARY KEY,
  title VARCHAR(255) NOT NULL,
  slug VARCHAR(255) UNIQUE NOT NULL,
  type VARCHAR(30) NOT NULL,
  body TEXT,
  excerpt VARCHAR(255),
  status VARCHAR(20) NOT NULL,
  template VARCHAR(255),
  seo_metadata_id BIGINT REFERENCES seo_metadata(id),
  created_at TIMESTAMP NOT NULL,
  updated_at TIMESTAMP NOT NULL
);

CREATE TABLE page_sections (
  id BIGSERIAL PRIMARY KEY,
  page_id BIGINT NOT NULL REFERENCES pages(id) ON DELETE CASCADE,
  section_type VARCHAR(100) NOT NULL,
  title VARCHAR(255),
  subtitle VARCHAR(255),
  content TEXT,
  image_url VARCHAR(255),
  button_text VARCHAR(255),
  button_link VARCHAR(255),
  sort_order INT NOT NULL,
  visible BOOLEAN NOT NULL,
  config_json TEXT
);

CREATE TABLE categories (
  id BIGSERIAL PRIMARY KEY,
  name VARCHAR(255) UNIQUE NOT NULL,
  slug VARCHAR(255) UNIQUE NOT NULL
);

CREATE TABLE tags (
  id BIGSERIAL PRIMARY KEY,
  name VARCHAR(255) UNIQUE NOT NULL,
  slug VARCHAR(255) UNIQUE NOT NULL
);

CREATE TABLE posts (
  id BIGSERIAL PRIMARY KEY,
  title VARCHAR(255) NOT NULL,
  slug VARCHAR(255) UNIQUE NOT NULL,
  excerpt VARCHAR(500),
  content TEXT NOT NULL,
  thumbnail VARCHAR(255),
  thumbnail_alt VARCHAR(255),
  author_name VARCHAR(255),
  status VARCHAR(20) NOT NULL,
  category_id BIGINT REFERENCES categories(id),
  seo_metadata_id BIGINT REFERENCES seo_metadata(id),
  created_at TIMESTAMP NOT NULL,
  updated_at TIMESTAMP NOT NULL,
  published_at TIMESTAMP
);

CREATE TABLE post_tags (
  post_id BIGINT NOT NULL REFERENCES posts(id) ON DELETE CASCADE,
  tag_id BIGINT NOT NULL REFERENCES tags(id) ON DELETE CASCADE,
  PRIMARY KEY(post_id, tag_id)
);

CREATE TABLE testimonials (
  id BIGSERIAL PRIMARY KEY,
  customer_name VARCHAR(255) NOT NULL,
  customer_title VARCHAR(255),
  quote VARCHAR(1000) NOT NULL,
  rating INT,
  visible BOOLEAN
);

CREATE TABLE pricing_plans (
  id BIGSERIAL PRIMARY KEY,
  name VARCHAR(255) NOT NULL,
  price NUMERIC(10,2) NOT NULL,
  billing_cycle VARCHAR(100),
  features VARCHAR(1000),
  highlighted BOOLEAN,
  sort_order INT,
  visible BOOLEAN
);

CREATE TABLE faqs (
  id BIGSERIAL PRIMARY KEY,
  question VARCHAR(255) NOT NULL,
  answer VARCHAR(2000) NOT NULL,
  sort_order INT,
  visible BOOLEAN
);

CREATE TABLE contact_submissions (
  id BIGSERIAL PRIMARY KEY,
  name VARCHAR(255) NOT NULL,
  email VARCHAR(255) NOT NULL,
  company VARCHAR(255),
  message VARCHAR(3000) NOT NULL,
  created_at TIMESTAMP NOT NULL
);

CREATE TABLE site_settings (
  id BIGSERIAL PRIMARY KEY,
  setting_key VARCHAR(255) UNIQUE NOT NULL,
  setting_value TEXT
);
