import Image from 'next/image';
import Link from 'next/link';
import { cmsApi } from '@/services/api';
import { JsonLd } from '@/components/seo/JsonLd';
import { env } from '@/lib/env';

export const revalidate = 120;

export default async function HomePage() {
  const [posts, pricing, faqs, testimonials] = await Promise.all([
    cmsApi.getPosts(0, 3),
    cmsApi.getPricing(),
    cmsApi.getFaqs(),
    cmsApi.getTestimonials(),
  ]);

  return (
    <div className="container-page py-12">
      <JsonLd data={{ '@context': 'https://schema.org', '@type': 'Organization', name: env.siteName, url: env.siteUrl }} />
      <section className="grid gap-8 md:grid-cols-2">
        <div>
          <h1 className="text-4xl font-bold">CMS + Landing Page SEO/SSR Demo</h1>
          <p className="mt-4 text-slate-600">Xây dựng với Spring Boot 3 + Next.js 14 App Router, tối ưu index và tốc độ.</p>
          <Link href="/contact" className="mt-6 inline-block rounded bg-blue-600 px-5 py-3 text-white">Book Demo</Link>
        </div>
        <Image src="https://images.unsplash.com/photo-1460925895917-afdab827c52f" width={800} height={500} alt="Dashboard preview" className="rounded-xl object-cover" />
      </section>

      <section className="mt-16">
        <h2 className="text-2xl font-semibold">Pricing</h2>
        <div className="mt-4 grid gap-4 md:grid-cols-2">
          {pricing.map((plan) => (
            <article key={plan.id} className="rounded-xl border bg-white p-5">
              <h3 className="text-lg font-semibold">{plan.name}</h3>
              <p className="mt-2 text-3xl font-bold">${plan.price}</p>
              <p className="text-sm text-slate-500">/{plan.billingCycle}</p>
              <p className="mt-2 text-sm">{plan.features}</p>
            </article>
          ))}
        </div>
      </section>

      <section className="mt-16">
        <h2 className="text-2xl font-semibold">Testimonials</h2>
        <div className="mt-4 grid gap-4 md:grid-cols-2">
          {testimonials.map((item) => (
            <article key={item.id} className="rounded-xl border bg-white p-5">
              <p>“{item.quote}”</p>
              <p className="mt-2 text-sm text-slate-600">{item.customerName} - {item.customerTitle}</p>
            </article>
          ))}
        </div>
      </section>

      <section className="mt-16">
        <h2 className="text-2xl font-semibold">FAQ</h2>
        <div className="mt-4 space-y-3">
          {faqs.map((faq) => (
            <article key={faq.id} className="rounded-xl border bg-white p-4">
              <h3 className="font-medium">{faq.question}</h3>
              <p className="mt-1 text-sm text-slate-600">{faq.answer}</p>
            </article>
          ))}
        </div>
      </section>

      <section className="mt-16">
        <h2 className="text-2xl font-semibold">Latest Blog</h2>
        <div className="mt-4 grid gap-4 md:grid-cols-3">
          {posts.content.map((post) => (
            <article key={post.id} className="rounded-xl border bg-white p-4">
              <h3 className="font-semibold">{post.title}</h3>
              <p className="mt-2 text-sm text-slate-600">{post.excerpt}</p>
              <Link href={`/blog/${post.slug}`} className="mt-3 inline-block text-sm text-blue-600">Read more</Link>
            </article>
          ))}
        </div>
      </section>
    </div>
  );
}
