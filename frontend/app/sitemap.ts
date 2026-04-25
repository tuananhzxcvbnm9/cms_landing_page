import { MetadataRoute } from 'next';
import { env } from '@/lib/env';

export default async function sitemap(): Promise<MetadataRoute.Sitemap> {
  const staticRoutes = ['', '/about', '/services', '/pricing', '/faq', '/contact', '/blog', '/privacy-policy', '/terms-of-service'];
  const now = new Date();
  return staticRoutes.map((path) => ({
    url: `${env.siteUrl}${path}`,
    lastModified: now,
    changeFrequency: path === '' ? 'daily' : 'weekly',
    priority: path === '' ? 1 : 0.7,
  }));
}
