import { Navigate, Route, Routes } from "react-router-dom";
import Layout from "./components/Layout";
import RotaProtegida from "./components/RotaProtegida";
import Home from "./pages/Home";
import Login from "./pages/Login";
import Registro from "./pages/Registro";
import EventoDetalhes from "./pages/EventoDetalhes";
import EventoFormulario from "./pages/EventoFormulario";

const App = () => (
  <Routes>
    <Route element={<Layout />}>
      <Route path="/login" element={<Login />} />
      <Route path="/registro" element={<Registro />} />

      {/* Só acessíveis com login */}
      <Route element={<RotaProtegida />}>
        <Route path="/" element={<Home />} />
        <Route path="/eventos/novo" element={<EventoFormulario />} />
        <Route path="/eventos/:id" element={<EventoDetalhes />} />
        <Route path="/eventos/:id/editar" element={<EventoFormulario />} />
      </Route>

      <Route path="*" element={<Navigate to="/" replace />} />
    </Route>
  </Routes>
);

export default App;
