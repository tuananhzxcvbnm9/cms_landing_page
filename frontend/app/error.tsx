'use client';

export default function Error({ reset }: { error: Error; reset: () => void }) {
  return (
    <div className="container-page py-20">
      <h1 className="text-3xl font-bold">Oops, something went wrong</h1>
      <button className="mt-4 rounded bg-blue-600 px-4 py-2 text-white" onClick={reset}>Retry</button>
    </div>
  );
}
