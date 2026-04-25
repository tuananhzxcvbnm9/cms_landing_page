import Link from 'next/link';

const navItems = [
  { href: '/', label: 'Home' },
  { href: '/pricing', label: 'Pricing' },
  { href: '/faq', label: 'FAQ' },
  { href: '/blog', label: 'Blog' },
  { href: '/contact', label: 'Contact' },
];

export function Navbar() {
  return (
    <header className="border-b bg-white">
      <div className="container-page flex h-16 items-center justify-between">
        <Link href="/" className="text-xl font-bold">Acme CMS</Link>
        <nav className="flex gap-4 text-sm">
          {navItems.map((item) => (
            <Link key={item.href} href={item.href} className="hover:text-blue-600">{item.label}</Link>
          ))}
        </nav>
      </div>
    </header>
  );
}
