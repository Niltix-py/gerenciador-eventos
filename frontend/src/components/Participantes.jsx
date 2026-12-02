import { useEffect, useState } from "react";
import {
  Alert, Button, List, ListItem, ListItemText, Paper, Stack, TextField, Typography,
} from "@mui/material";
import Carregando from "./Carregando";
import {
  adicionarParticipante, listarParticipantes, mensagemDeErro, removerParticipante,
} from "../services/api";

const VAZIO = { nome: "", email: "" };

// onAlterar avisa a página de detalhes para atualizar o total de inscritos
const Participantes = ({ eventoId, onAlterar }) => {
  const [participantes, setParticipantes] = useState([]);
  const [novo, setNovo] = useState(VAZIO);
  const [erro, setErro] = useState("");
  const [carregando, setCarregando] = useState(true);
  const [salvando, setSalvando] = useState(false);

  useEffect(() => {
    listarParticipantes(eventoId)
      .then((response) => setParticipantes(response.data))
      .catch((error) => setErro(mensagemDeErro(error)))
      .finally(() => setCarregando(false));
  }, [eventoId]);

  // Executa a ação na API e depois recarrega a lista
  const executar = async (acao) => {
    setErro("");
    setSalvando(true);
    try {
      await acao();
      const response = await listarParticipantes(eventoId);
      setParticipantes(response.data);
      onAlterar(response.data.length);
      return true;
    } catch (error) {
      setErro(mensagemDeErro(error));
      return false;
    } finally {
      setSalvando(false);
    }
  };

  const handleAdicionar = async (e) => {
    e.preventDefault();
    if (await executar(() => adicionarParticipante(eventoId, novo))) {
      setNovo(VAZIO);
    }
  };

  return (
    <Paper sx={{ p: 3, mt: 3 }}>
      <Typography variant="h6" component="h2" gutterBottom>
        Participantes
      </Typography>
      {erro && <Alert severity="error" sx={{ mb: 2 }}>{erro}</Alert>}

      <Stack
        component="form"
        onSubmit={handleAdicionar}
        direction={{ xs: "column", sm: "row" }}
        spacing={2}
      >
        <TextField
          label="Nome"
          size="small"
          required
          value={novo.nome}
          onChange={(e) => setNovo({ ...novo, nome: e.target.value })}
        />
        <TextField
          label="E-mail"
          type="email"
          size="small"
          required
          value={novo.email}
          onChange={(e) => setNovo({ ...novo, email: e.target.value })}
        />
        <Button type="submit" variant="contained" disabled={salvando}>
          Inscrever
        </Button>
      </Stack>

      {carregando ? (
        <Carregando />
      ) : (
        <List>
          {participantes.map((participante) => (
            <ListItem
              key={participante.id}
              divider
              secondaryAction={
                <Button
                  color="error"
                  size="small"
                  disabled={salvando}
                  aria-label={`Remover ${participante.nome}`}
                  onClick={() => executar(() => removerParticipante(eventoId, participante.id))}
                >
                  Remover
                </Button>
              }
            >
              <ListItemText primary={participante.nome} secondary={participante.email} />
            </ListItem>
          ))}
          {participantes.length === 0 && (
            <Typography color="text.secondary" sx={{ py: 2 }}>
              Nenhum participante inscrito.
            </Typography>
          )}
        </List>
      )}
    </Paper>
  );
};

export default Participantes;
