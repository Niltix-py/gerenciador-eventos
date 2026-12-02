import { Link } from "react-router-dom";
import {
  Button, Card, CardActions, CardContent, Chip, Stack, Typography,
} from "@mui/material";
import { formatarData } from "../utils/data";

const EventoCard = ({ evento }) => {
  const lotado = evento.totalParticipantes >= evento.capacidade;

  return (
    <Card sx={{ height: "100%", display: "flex", flexDirection: "column" }}>
      <CardContent sx={{ flexGrow: 1 }}>
        <Typography variant="h6" component="h2" gutterBottom sx={{ overflowWrap: "anywhere" }}>
          {evento.titulo}
        </Typography>
        <Typography variant="body2" color="text.secondary">
          {formatarData(evento.dataHora)}
        </Typography>
        <Typography variant="body2" color="text.secondary" gutterBottom>
          {evento.local}
        </Typography>
        <Stack direction="row" spacing={1} sx={{ mt: 2 }}>
          <Chip
            size="small"
            color={lotado ? "error" : "success"}
            label={`${evento.totalParticipantes}/${evento.capacidade} inscritos`}
          />
          {evento.souOrganizador && <Chip size="small" variant="outlined" label="Meu evento" />}
        </Stack>
      </CardContent>
      <CardActions>
        <Button component={Link} to={`/eventos/${evento.id}`}>
          Ver detalhes
        </Button>
      </CardActions>
    </Card>
  );
};

export default EventoCard;
