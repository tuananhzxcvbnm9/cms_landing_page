import Link from 'next/link';
import { cmsApi } from '@/services/api';

export const revalidate = 120;

export default async function BlogPage() {
  const data = await cmsApi.getPosts(0, 12);

  return (
    <div className="container-page py-10">
      <h1 className="text-3xl font-bold">Blog</h1>
      <div className="mt-6 grid gap-4 md:grid-cols-2">
        {data.content.map((post) => (
          <article key={post.id} className="rounded-xl border bg-white p-5">
            <h2 className="text-xl font-semibold">{post.title}</h2>
            <p className="mt-2 text-slate-600">{post.excerpt}</p>
            <Link href={`/blog/${post.slug}`} className="mt-3 inline-block text-blue-600">Read article</Link>
          </article>
        ))}
      </div>
    </div>
  );
}
