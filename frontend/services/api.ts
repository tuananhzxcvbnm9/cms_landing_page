import { env } from '@/lib/env';
import { ApiResponse, Page, Post } from '@/types/cms';

async function getJson<T>(path: string, revalidateSeconds = 60): Promise<T> {
  const res = await fetch(`${env.apiBaseUrl}${path}`, {
    next: { revalidate: revalidateSeconds },
    headers: { 'Content-Type': 'application/json' },
  });
  if (!res.ok) throw new Error(`Request failed: ${path}`);
  const body: ApiResponse<T> = await res.json();
  return body.data;
}

export const cmsApi = {
  getPageBySlug: (slug: string) => getJson<Page>(`/public/pages/slug/${encodeURIComponent(slug)}`, 120),
  getPosts: (page = 0, size = 6) => getJson<{ content: Post[]; totalPages: number }>(`/public/posts?page=${page}&size=${size}`, 120),
  getPostDetail: (slug: string) => getJson<Post>(`/public/posts/${encodeURIComponent(slug)}`, 120),
  getFaqs: () => getJson<Array<{ id: number; question: string; answer: string }>>('/public/faqs', 300),
  getPricing: () => getJson<Array<{ id: number; name: string; price: number; billingCycle?: string; features?: string }>>('/public/pricing-plans', 300),
  getTestimonials: () => getJson<Array<{ id: number; customerName: string; customerTitle?: string; quote: string }>>('/public/testimonials', 300),
};
