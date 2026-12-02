import AuthFormulario from "../components/AuthFormulario";
import { login } from "../services/api";

const CAMPOS = [
  { name: "email", label: "E-mail", type: "email", autoComplete: "email" },
  { name: "senha", label: "Senha", type: "password", autoComplete: "current-password" },
];

const Login = () => (
  <AuthFormulario
    titulo="Entrar"
    textoBotao="Entrar"
    campos={CAMPOS}
    enviar={login}
    linkTexto="Ainda não tenho conta"
    linkDestino="/registro"
  />
);

export default Login;
