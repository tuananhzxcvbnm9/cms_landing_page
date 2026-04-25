import { Metadata } from 'next';
import { notFound } from 'next/navigation';
import { cmsApi } from '@/services/api';
import { JsonLd } from '@/components/seo/JsonLd';
import { env } from '@/lib/env';

export const revalidate = 120;

export async function generateMetadata({ params }: { params: { slug: string } }): Promise<Metadata> {
  try {
    const post = await cmsApi.getPostDetail(params.slug);
    return {
      title: post.seo?.seoTitle || post.title,
      description: post.seo?.seoDescription || post.excerpt,
      alternates: { canonical: post.seo?.canonicalUrl || `${env.siteUrl}/blog/${post.slug}` },
      openGraph: {
        title: post.seo?.seoTitle || post.title,
        description: post.seo?.seoDescription || post.excerpt,
        images: post.seo?.ogImage ? [post.seo.ogImage] : [],
        type: 'article',
      },
      twitter: { card: 'summary_large_image' },
      robots: post.seo?.robotsDirective || 'index,follow',
    };
  } catch {
    return { title: 'Not Found', robots: 'noindex,nofollow' };
  }
}

export default async function BlogDetail({ params }: { params: { slug: string } }) {
  try {
    const post = await cmsApi.getPostDetail(params.slug);
    return (
      <article className="container-page py-10">
        <JsonLd data={{ '@context': 'https://schema.org', '@type': 'Article', headline: post.title, description: post.excerpt, author: { '@type': 'Person', name: post.authorName || 'Admin' } }} />
        <h1 className="text-4xl font-bold">{post.title}</h1>
        <p className="mt-3 text-slate-600">{post.excerpt}</p>
        <div className="prose mt-8 max-w-none" dangerouslySetInnerHTML={{ __html: post.content }} />
      </article>
    );
  } catch {
    notFound();
  }
}
