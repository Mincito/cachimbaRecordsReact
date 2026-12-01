import {supabase} from './supabaseClient';

export const backendUrl = String(import.meta.env.VITE_BACKEND_URL || '').replace(/\/$/, '');

export async function backendRequest(path, {authenticated = false, ...options} = {}) {
  if (!backendUrl) throw new Error('Falta VITE_BACKEND_URL en el frontend.');
  const headers = new Headers(options.headers || {});
  if (options.body !== undefined && !headers.has('Content-Type')) headers.set('Content-Type', 'application/json');
  if (authenticated) {
    if (!supabase) throw new Error('Falta configurar Supabase Auth.');
    const {data, error} = await supabase.auth.getSession();
    if (error) throw error;
    const token = data?.session?.access_token;
    if (!token) throw new Error('Debes iniciar sesión.');
    headers.set('Authorization', `Bearer ${token}`);
  }
  const response = await fetch(`${backendUrl}${path}`, {...options, headers});
  if (!response.ok) {
    let description = `${response.status} ${response.statusText}`;
    try {const detail = await response.json(); description = detail.detail || detail.message || description;} catch {}
    throw new Error(`API Spring Boot: ${description}`);
  }
  if (response.status === 204) return null;
  return response.json();
}
