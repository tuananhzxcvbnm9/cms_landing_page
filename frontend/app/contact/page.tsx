'use client';

import { useState } from 'react';
import { env } from '@/lib/env';

export default function ContactPage() {
  const [loading, setLoading] = useState(false);
  const [message, setMessage] = useState<string | null>(null);

  async function submit(formData: FormData) {
    setLoading(true);
    setMessage(null);
    const payload = Object.fromEntries(formData.entries());
    const res = await fetch(`${env.apiBaseUrl}/public/contact-submissions`, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(payload),
    });
    setLoading(false);
    setMessage(res.ok ? 'Đã gửi liên hệ thành công.' : 'Gửi thất bại, vui lòng thử lại.');
  }

  return (
    <div className="container-page py-10">
      <h1 className="text-3xl font-bold">Contact</h1>
      <form action={submit} className="mt-6 space-y-4 rounded border bg-white p-6">
        <input name="name" className="w-full rounded border p-2" placeholder="Your name" required />
        <input name="email" type="email" className="w-full rounded border p-2" placeholder="Email" required />
        <input name="company" className="w-full rounded border p-2" placeholder="Company" />
        <textarea name="message" className="w-full rounded border p-2" placeholder="Message" required rows={5} />
        <button disabled={loading} className="rounded bg-blue-600 px-4 py-2 text-white">{loading ? 'Submitting...' : 'Submit'}</button>
        {message && <p className="text-sm">{message}</p>}
      </form>
    </div>
  );
}
