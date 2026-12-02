import AuthFormulario from "../components/AuthFormulario";
import { registrar } from "../services/api";

const CAMPOS = [
  { name: "nome", label: "Nome", autoComplete: "name" },
  { name: "email", label: "E-mail", type: "email", autoComplete: "email" },
  {
    name: "senha",
    label: "Senha",
    type: "password",
    autoComplete: "new-password",
    helperText: "De 6 a 30 caracteres",
  },
];

const Registro = () => (
  <AuthFormulario
    titulo="Criar conta"
    textoBotao="Cadastrar"
    campos={CAMPOS}
    enviar={registrar}
    linkTexto="Já tenho conta"
    linkDestino="/login"
  />
);

export default Registro;
