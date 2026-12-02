import { useEffect, useState } from "react";
import { Link } from "react-router-dom";
import { Alert, Button, Grid, Stack, Typography } from "@mui/material";
import Carregando from "../components/Carregando";
import EventoCard from "../components/EventoCard";
import { listarEventos, mensagemDeErro } from "../services/api";

const Home = () => {
  const [eventos, setEventos] = useState([]);
  const [erro, setErro] = useState("");
  const [carregando, setCarregando] = useState(true);

  useEffect(() => {
    listarEventos()
      .then((response) => setEventos(response.data))
      .catch((error) => setErro(mensagemDeErro(error)))
      .finally(() => setCarregando(false));
  }, []);

  if (carregando) {
    return <Carregando />;
  }

  return (
    <>
      <Stack
        direction="row"
        sx={{ justifyContent: "space-between", alignItems: "center", mb: 3 }}
      >
        <Typography variant="h4" component="h1">
          Eventos
        </Typography>
        <Button variant="contained" component={Link} to="/eventos/novo">
          Novo evento
        </Button>
      </Stack>

      {erro && <Alert severity="error">{erro}</Alert>}
      {!erro && eventos.length === 0 && (
        <Alert severity="info">Nenhum evento cadastrado. Crie o primeiro!</Alert>
      )}

      <Grid container spacing={3}>
        {eventos.map((evento) => (
          <Grid key={evento.id} size={{ xs: 12, sm: 6, md: 4 }}>
            <EventoCard evento={evento} />
          </Grid>
        ))}
      </Grid>
    </>
  );
};

export default Home;
