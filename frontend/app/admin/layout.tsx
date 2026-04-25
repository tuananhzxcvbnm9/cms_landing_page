import { Metadata } from 'next';
import Link from 'next/link';

export const metadata: Metadata = {
  title: 'Admin CMS',
  robots: 'noindex,nofollow',
};

const links = [
  ['/admin', 'Dashboard'],
  ['/admin/pages', 'Pages'],
  ['/admin/posts', 'Posts'],
  ['/admin/settings', 'Settings'],
];

export default function AdminLayout({ children }: { children: React.ReactNode }) {
  return (
    <div className="container-page grid gap-6 py-8 md:grid-cols-[220px_1fr]">
      <aside className="rounded-xl border bg-white p-4">
        <h2 className="mb-3 font-semibold">Admin Menu</h2>
        <nav className="space-y-2 text-sm">
          {links.map(([href, label]) => (
            <Link key={href} href={href} className="block rounded px-2 py-1 hover:bg-slate-100">{label}</Link>
          ))}
        </nav>
      </aside>
      <section>{children}</section>
    </div>
  );
}
