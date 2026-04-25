export type SeoMeta = {
  seoTitle: string;
  seoDescription: string;
  seoKeywords?: string;
  canonicalUrl?: string;
  ogImage?: string;
  robotsDirective?: string;
};

export type Page = {
  id: number;
  title: string;
  slug: string;
  type: string;
  body?: string;
  excerpt?: string;
  status: 'DRAFT' | 'PUBLISHED';
  template?: string;
  seo?: SeoMeta;
};

export type Post = {
  id: number;
  title: string;
  slug: string;
  excerpt?: string;
  content: string;
  thumbnail?: string;
  thumbnailAlt?: string;
  authorName?: string;
  status: 'DRAFT' | 'PUBLISHED';
  seo?: SeoMeta;
};

export type ApiResponse<T> = {
  success: boolean;
  data: T;
  message?: string;
};
