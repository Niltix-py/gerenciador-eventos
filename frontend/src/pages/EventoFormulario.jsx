import { useEffect, useState } from "react";
import { Link, useNavigate, useParams } from "react-router-dom";
import { Alert, Button, Paper, Stack, TextField, Typography } from "@mui/material";
import Carregando from "../components/Carregando";
import {
  atualizarEvento, buscarEvento, criarEvento, mensagemDeErro,
} from "../services/api";

const VAZIO = { titulo: "", descricao: "", local: "", dataHora: "", capacidade: "" };

// Com :id na rota edita o evento; sem :id cria um novo
const EventoFormulario = () => {
  const { id } = useParams();
  const navigate = useNavigate();
  const [evento, setEvento] = useState(VAZIO);
  const [erro, setErro] = useState("");
  const [carregando, setCarregando] = useState(Boolean(id));
  const [salvando, setSalvando] = useState(false);

  useEffect(() => {
    if (!id) {
      setEvento(VAZIO);
      return;
    }
    buscarEvento(id)
      .then(({ data }) =>
        setEvento({
          titulo: data.titulo,
          descricao: data.descricao || "",
          local: data.local,
          dataHora: data.dataHora.slice(0, 16), // formato do campo datetime-local
          capacidade: data.capacidade,
        })
      )
      .catch((error) => setErro(mensagemDeErro(error)))
      .finally(() => setCarregando(false));
  }, [id]);

  const handleChange = (e) => setEvento({ ...evento, [e.target.name]: e.target.value });

  const handleSubmit = async (e) => {
    e.preventDefault();
    setErro("");
    setSalvando(true);
    try {
      const dados = { ...evento, capacidade: Number(evento.capacidade) };
      const response = id ? await atualizarEvento(id, dados) : await criarEvento(dados);
      navigate(`/eventos/${response.data.id}`);
    } catch (error) {
      setErro(mensagemDeErro(error));
      setSalvando(false);
    }
  };

  if (carregando) {
    return <Carregando />;
  }

  return (
    <Paper component="form" onSubmit={handleSubmit} sx={{ p: 4, maxWidth: 640, mx: "auto" }}>
      <Stack spacing={2}>
        <Typography variant="h5" component="h1">
          {id ? "Editar evento" : "Novo evento"}
        </Typography>
        {erro && <Alert severity="error">{erro}</Alert>}
        <TextField
          label="Título" name="titulo" required
          value={evento.titulo} onChange={handleChange}
          slotProps={{ htmlInput: { maxLength: 100 } }}
        />
        <TextField
          label="Descrição" name="descricao" multiline minRows={3}
          value={evento.descricao} onChange={handleChange}
          slotProps={{ htmlInput: { maxLength: 1000 } }}
        />
        <TextField
          label="Local" name="local" required
          value={evento.local} onChange={handleChange}
          slotProps={{ htmlInput: { maxLength: 150 } }}
        />
        <TextField
          label="Data e hora" name="dataHora" type="datetime-local" required
          value={evento.dataHora} onChange={handleChange}
          slotProps={{ inputLabel: { shrink: true } }}
        />
        <TextField
          label="Capacidade" name="capacidade" type="number" required
          value={evento.capacidade} onChange={handleChange}
          slotProps={{ htmlInput: { min: 1, max: 100000 } }}
        />
        <Stack direction="row" spacing={2} sx={{ justifyContent: "flex-end" }}>
          <Button component={Link} to={id ? `/eventos/${id}` : "/"}>
            Cancelar
          </Button>
          <Button type="submit" variant="contained" disabled={salvando}>
            {salvando ? "Salvando..." : "Salvar"}
          </Button>
        </Stack>
      </Stack>
    </Paper>
  );
};

export default EventoFormulario;
