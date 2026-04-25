import { Metadata } from 'next';
import { cmsApi } from '@/services/api';

export const metadata: Metadata = { title: 'Pricing', description: 'Flexible pricing for all company sizes.' };
export const revalidate = 300;

export default async function PricingPage() {
  const plans = await cmsApi.getPricing();
  return (
    <div className="container-page py-10">
      <h1 className="text-3xl font-bold">Pricing</h1>
      <div className="mt-6 grid gap-4 md:grid-cols-3">
        {plans.map((plan) => (
          <div key={plan.id} className="rounded-xl border bg-white p-5">
            <h2 className="font-semibold">{plan.name}</h2>
            <p className="text-2xl font-bold">${plan.price}</p>
            <p className="text-sm text-slate-600">{plan.features}</p>
          </div>
        ))}
      </div>
    </div>
  );
}
