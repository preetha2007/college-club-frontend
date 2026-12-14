import { useState } from 'react';
import { Routes, Route, Navigate } from 'react-router-dom';
import Login from './pages/Login';
import Register from './pages/Register';
import Dashboard from './pages/Dashboard';
export default function App(){
 const [session,setSession] = useState(()=>{try{return JSON.parse(localStorage.getItem('clublink-session'))}catch{return null}});
 const signIn = value => {localStorage.setItem('clublink-session',JSON.stringify(value));setSession(value)};
 const signOut = () => {localStorage.removeItem('clublink-session');setSession(null)};
 return <Routes><Route path="/" element={<Navigate to={session?'/dashboard':'/login'} replace/>}/><Route path="/login" element={session?<Navigate to="/dashboard"/>:<Login onLogin={signIn}/>}/><Route path="/register" element={session?<Navigate to="/dashboard"/>:<Register/>}/><Route path="/dashboard" element={session?<Dashboard session={session} onLogout={signOut}/>:<Navigate to="/login"/>}/><Route path="*" element={<Navigate to="/"/>}/></Routes>
}
