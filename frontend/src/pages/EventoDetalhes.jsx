import { useEffect, useState } from "react";
import { Link, useNavigate, useParams } from "react-router-dom";
import { Alert, Button, Paper, Stack, Typography } from "@mui/material";
import Carregando from "../components/Carregando";
import ConfirmarDialog from "../components/ConfirmarDialog";
import Participantes from "../components/Participantes";
import { buscarEvento, excluirEvento, mensagemDeErro } from "../services/api";
import { formatarData } from "../utils/data";

const EventoDetalhes = () => {
  const { id } = useParams();
  const navigate = useNavigate();
  const [evento, setEvento] = useState(null);
  const [erro, setErro] = useState("");
  const [confirmando, setConfirmando] = useState(false);
  const [excluindo, setExcluindo] = useState(false);

  useEffect(() => {
    buscarEvento(id)
      .then((response) => setEvento(response.data))
      .catch((error) => setErro(mensagemDeErro(error)));
  }, [id]);

  const handleExcluir = async () => {
    setExcluindo(true);
    try {
      await excluirEvento(id);
      navigate("/");
    } catch (error) {
      setErro(mensagemDeErro(error));
      setConfirmando(false);
      setExcluindo(false);
    }
  };

  if (!evento) {
    return erro ? <Alert severity="error">{erro}</Alert> : <Carregando />;
  }

  return (
    <>
      <Button component={Link} to="/" sx={{ mb: 2 }}>
        Voltar
      </Button>
      {erro && <Alert severity="error" sx={{ mb: 2 }}>{erro}</Alert>}

      <Paper sx={{ p: 3 }}>
        <Typography variant="h4" component="h1" gutterBottom sx={{ overflowWrap: "anywhere" }}>
          {evento.titulo}
        </Typography>
        <Typography>
          <strong>Quando:</strong> {formatarData(evento.dataHora)}
        </Typography>
        <Typography>
          <strong>Onde:</strong> {evento.local}
        </Typography>
        <Typography>
          <strong>Organização:</strong> {evento.organizadorNome}
        </Typography>
        <Typography>
          <strong>Inscritos:</strong> {evento.totalParticipantes} de {evento.capacidade}
        </Typography>
        {evento.descricao && (
          <Typography sx={{ mt: 2, whiteSpace: "pre-line", overflowWrap: "anywhere" }}>
            {evento.descricao}
          </Typography>
        )}

        {evento.souOrganizador && (
          <Stack direction="row" spacing={2} sx={{ mt: 3 }}>
            <Button variant="contained" component={Link} to={`/eventos/${id}/editar`}>
              Editar
            </Button>
            <Button color="error" variant="outlined" onClick={() => setConfirmando(true)}>
              Excluir
            </Button>
          </Stack>
        )}
      </Paper>

      {evento.souOrganizador && (
        <Participantes
          eventoId={id}
          onAlterar={(total) => setEvento({ ...evento, totalParticipantes: total })}
        />
      )}

      <ConfirmarDialog
        aberto={confirmando}
        titulo="Excluir evento?"
        texto="O evento e todos os participantes serão removidos. Essa ação não pode ser desfeita."
        carregando={excluindo}
        onConfirmar={handleExcluir}
        onCancelar={() => setConfirmando(false)}
      />
    </>
  );
};

export default EventoDetalhes;
