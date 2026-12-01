import {createContext, useContext, useEffect, useState} from 'react';
import {supabase} from '../services/supabaseClient';
import {backendRequest, backendUrl} from '../services/backendApi';

const AuthContext = createContext(null);
export function AuthProvider({children}) {
  const [session, setSession] = useState(null);
  const [checking, setChecking] = useState(true);
  const [role, setRole] = useState(null);
  const [loadingRole, setLoadingRole] = useState(false);

  useEffect(() => {
    if (!supabase) {setChecking(false); return;}
    let active = true;
    supabase.auth.getSession().then(({data}) => {
      if (active) {setSession(data.session); setChecking(false);}
    }).catch(() => {if (active) setChecking(false);});
    const {data:{subscription}} = supabase.auth.onAuthStateChange((_event, nextSession) => {
      if (active) {setSession(nextSession); setChecking(false);}
    });
    return () => {active = false; subscription.unsubscribe();};
  }, []);

  useEffect(() => {
    let active = true;
    setRole(null);
    if (!session?.access_token || !backendUrl) {setLoadingRole(false); return;}
    setLoadingRole(true);
    backendRequest('/api/me', {authenticated:true}).then(profile => {
      if (active) setRole(profile.role);
    }).catch(() => {if (active) setRole(null);}).finally(() => {if (active) setLoadingRole(false);});
    return () => {active = false;};
  }, [session?.access_token]);

  return <AuthContext.Provider value={{session, user:session?.user ?? null, role, checking, loadingRole}}>{children}</AuthContext.Provider>;
}
export function useAuth() {return useContext(AuthContext);}
