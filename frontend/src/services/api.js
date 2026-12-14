import axios from 'axios';
const api = axios.create({ baseURL: import.meta.env.VITE_API_URL || 'http://localhost:8080', headers: { 'Content-Type': 'application/json' } });
api.interceptors.response.use(r => r, e => Promise.reject(new Error(e.response?.data?.message || e.response?.data || e.message || 'Request failed')));
export const authApi = { login: data => api.post('/auth/login', data), register: data => api.post('/auth/register', data) };
export const clubApi = { all: () => api.get('/api/clubs'), create: data => api.post('/api/clubs', data) };
export const eventApi = { all: () => api.get('/events'), create: data => api.post('/api/events', data) };
export const memberApi = { all: () => api.get('/api/members') };
export default api;
