import { Link, Outlet } from "react-router-dom";
import { AppBar, Box, Button, Container, Toolbar, Typography } from "@mui/material";
import { useAuth } from "../contexts/useAuth";

const Layout = () => {
  const { usuario, sair } = useAuth();

  return (
    <>
      <AppBar position="static" elevation={0}>
        <Toolbar sx={{ gap: 1, flexWrap: "wrap" }}>
          <Typography
            variant="h6"
            component={Link}
            to="/"
            sx={{ flexGrow: 1, color: "inherit", textDecoration: "none" }}
          >
            Gerenciador de Eventos
          </Typography>
          {usuario ? (
            <>
              <Typography variant="body2">Olá, {usuario.nome}</Typography>
              <Button color="inherit" component={Link} to="/eventos/novo">
                Novo evento
              </Button>
              <Button color="inherit" onClick={sair}>
                Sair
              </Button>
            </>
          ) : (
            <>
              <Button color="inherit" component={Link} to="/login">
                Entrar
              </Button>
              <Button color="inherit" component={Link} to="/registro">
                Criar conta
              </Button>
            </>
          )}
        </Toolbar>
      </AppBar>
      <Container maxWidth="lg">
        <Box component="main" sx={{ py: 4 }}>
          <Outlet />
        </Box>
      </Container>
    </>
  );
};

export default Layout;
