'use client';

import { useEffect, useState } from 'react';
import { env } from '@/lib/env';

export default function AdminPagesPage() {
  const [items, setItems] = useState<Array<{ id: number; title: string; slug: string; status: string }>>([]);

  useEffect(() => {
    fetch(`${env.apiBaseUrl}/pages`, { headers: { Authorization: `Bearer ${localStorage.getItem('token') ?? ''}` } })
      .then((res) => res.json())
      .then((json) => setItems(json.data || []))
      .catch(() => setItems([]));
  }, []);

  return (
    <div className="rounded-xl border bg-white p-6">
      <h1 className="text-xl font-semibold">Manage Pages</h1>
      <ul className="mt-4 space-y-2 text-sm">
        {items.map((item) => <li key={item.id}>{item.title} ({item.slug}) - {item.status}</li>)}
      </ul>
    </div>
  );
}
