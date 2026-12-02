import { createContext, useContext } from "react";

export const AuthContext = createContext(null);

// Hook para acessar { usuario, entrar, sair } em qualquer componente
export const useAuth = () => useContext(AuthContext);
