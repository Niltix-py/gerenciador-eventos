import { useState } from "react";
import { Link, Navigate } from "react-router-dom";
import { Alert, Button, Paper, Stack, TextField, Typography } from "@mui/material";
import { useAuth } from "../contexts/useAuth";
import { mensagemDeErro } from "../services/api";

// Formulário usado pelas telas de Login e de Registro
const AuthFormulario = ({ titulo, textoBotao, campos, enviar, linkTexto, linkDestino }) => {
  const { usuario, entrar } = useAuth();
  const [dados, setDados] = useState({});
  const [erro, setErro] = useState("");
  const [carregando, setCarregando] = useState(false);

  if (usuario) {
    return <Navigate to="/" replace />;
  }

  const handleSubmit = async (e) => {
    e.preventDefault();
    setErro("");
    setCarregando(true);
    try {
      const response = await enviar(dados);
      entrar(response.data);
    } catch (error) {
      setErro(mensagemDeErro(error));
      setCarregando(false);
    }
  };

  return (
    <Paper component="form" onSubmit={handleSubmit} sx={{ p: 4, maxWidth: 420, mx: "auto" }}>
      <Stack spacing={2}>
        <Typography variant="h5" component="h1">
          {titulo}
        </Typography>
        {erro && <Alert severity="error">{erro}</Alert>}
        {campos.map((campo) => (
          <TextField
            key={campo.name}
            {...campo}
            required
            fullWidth
            value={dados[campo.name] || ""}
            onChange={(e) => setDados({ ...dados, [campo.name]: e.target.value })}
          />
        ))}
        <Button type="submit" variant="contained" size="large" disabled={carregando}>
          {carregando ? "Aguarde..." : textoBotao}
        </Button>
        <Button component={Link} to={linkDestino}>
          {linkTexto}
        </Button>
      </Stack>
    </Paper>
  );
};

export default AuthFormulario;
