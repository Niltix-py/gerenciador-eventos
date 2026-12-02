const CHAVE = "eventos.sessao";

// A sessão guarda { token, nome, email } no navegador
export const lerSessao = () => {
  try {
    return JSON.parse(localStorage.getItem(CHAVE));
  } catch {
    return null;
  }
};

export const salvarSessao = (sessao) =>
  localStorage.setItem(CHAVE, JSON.stringify(sessao));

export const limparSessao = () => localStorage.removeItem(CHAVE);
