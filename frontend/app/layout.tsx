import type { Metadata } from 'next';
import './globals.css';
import { Navbar } from '@/components/shared/Navbar';
import { Footer } from '@/components/shared/Footer';
import { env } from '@/lib/env';

export const metadata: Metadata = {
  metadataBase: new URL(env.siteUrl),
  title: {
    default: 'Acme CMS Demo',
    template: '%s | Acme CMS Demo',
  },
  description: 'Production-ready CMS + Landing Page demo with strong SEO and SSR.',
  openGraph: {
    type: 'website',
    siteName: 'Acme CMS Demo',
    title: 'Acme CMS Demo',
    description: 'Production-ready CMS + Landing Page demo with strong SEO and SSR.',
  },
  twitter: {
    card: 'summary_large_image',
  },
};

export default function RootLayout({ children }: { children: React.ReactNode }) {
  return (
    <html lang="en">
      <body>
        <Navbar />
        <main>{children}</main>
        <Footer />
      </body>
    </html>
  );
}
