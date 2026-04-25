import { Metadata } from 'next';
import { cmsApi } from '@/services/api';
import { JsonLd } from '@/components/seo/JsonLd';

export const metadata: Metadata = { title: 'FAQ', description: 'Frequently asked questions.' };
export const revalidate = 300;

export default async function FaqPage() {
  const faqs = await cmsApi.getFaqs();
  return (
    <div className="container-page py-10">
      <JsonLd data={{ '@context': 'https://schema.org', '@type': 'FAQPage', mainEntity: faqs.map((item) => ({ '@type': 'Question', name: item.question, acceptedAnswer: { '@type': 'Answer', text: item.answer } })) }} />
      <h1 className="text-3xl font-bold">FAQ</h1>
      <div className="mt-6 space-y-4">
        {faqs.map((faq) => (
          <article key={faq.id} className="rounded border bg-white p-4">
            <h2 className="font-semibold">{faq.question}</h2>
            <p className="mt-2 text-slate-600">{faq.answer}</p>
          </article>
        ))}
      </div>
    </div>
  );
}
