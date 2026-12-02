import axios from "axios";
import { lerSessao } from "../utils/sessao";

const api = axios.create({
  baseURL: import.meta.env.VITE_API_URL || "http://localhost:8080",
});

// Envia o token JWT em todas as requisições, quando há login
api.interceptors.request.use((config) => {
  const sessao = lerSessao();
  if (sessao) {
    config.headers.Authorization = `Bearer ${sessao.token}`;
  }
  return config;
});

// Token expirado ou inválido: avisa o AuthProvider para encerrar a sessão
api.interceptors.response.use(
  (response) => response,
  (error) => {
    const rotaDeLogin = error.config?.url?.startsWith("/auth/");
    if (error.response?.status === 401 && !rotaDeLogin) {
      window.dispatchEvent(new Event("sessao-expirada"));
    }
    return Promise.reject(error);
  }
);

export const login = (dados) => api.post("/auth/login", dados);
export const registrar = (dados) => api.post("/auth/register", dados);

export const listarEventos = () => api.get("/eventos");
export const buscarEvento = (id) => api.get(`/eventos/${id}`);
export const criarEvento = (evento) => api.post("/eventos", evento);
export const atualizarEvento = (id, evento) => api.put(`/eventos/${id}`, evento);
export const excluirEvento = (id) => api.delete(`/eventos/${id}`);

export const listarParticipantes = (eventoId) =>
  api.get(`/eventos/${eventoId}/participantes`);
export const adicionarParticipante = (eventoId, participante) =>
  api.post(`/eventos/${eventoId}/participantes`, participante);
export const removerParticipante = (eventoId, id) =>
  api.delete(`/eventos/${eventoId}/participantes/${id}`);

// Usa a mensagem enviada pela API; sem resposta, o servidor está fora do ar
export const mensagemDeErro = (error) => {
  if (!error.response) {
    return "Não foi possível conectar ao servidor.";
  }
  return error.response.data?.mensagem || "Ocorreu um erro inesperado.";
};
