import { Navigate, Outlet } from "react-router-dom";
import { useAuth } from "../contexts/useAuth";

const RotaProtegida = () => {
  const { usuario } = useAuth();
  return usuario ? <Outlet /> : <Navigate to="/login" replace />;
};

export default RotaProtegida;
