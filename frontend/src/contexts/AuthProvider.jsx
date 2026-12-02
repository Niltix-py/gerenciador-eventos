import { useEffect, useState } from "react";
import { AuthContext } from "./useAuth";
import { lerSessao, limparSessao, salvarSessao } from "../utils/sessao";

const AuthProvider = ({ children }) => {
  const [usuario, setUsuario] = useState(lerSessao);

  const entrar = (sessao) => {
    salvarSessao(sessao);
    setUsuario(sessao);
  };

  const sair = () => {
    limparSessao();
    setUsuario(null);
  };

  useEffect(() => {
    window.addEventListener("sessao-expirada", sair);
    return () => window.removeEventListener("sessao-expirada", sair);
  }, []);

  return (
    <AuthContext.Provider value={{ usuario, entrar, sair }}>
      {children}
    </AuthContext.Provider>
  );
};

export default AuthProvider;
