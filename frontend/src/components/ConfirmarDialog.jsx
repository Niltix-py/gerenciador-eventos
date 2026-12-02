import {
  Button, Dialog, DialogActions, DialogContent, DialogContentText, DialogTitle,
} from "@mui/material";

const ConfirmarDialog = ({ aberto, titulo, texto, carregando, onConfirmar, onCancelar }) => (
  <Dialog open={aberto} onClose={onCancelar}>
    <DialogTitle>{titulo}</DialogTitle>
    <DialogContent>
      <DialogContentText>{texto}</DialogContentText>
    </DialogContent>
    <DialogActions>
      <Button onClick={onCancelar}>Cancelar</Button>
      <Button color="error" variant="contained" onClick={onConfirmar} disabled={carregando}>
        {carregando ? "Excluindo..." : "Excluir"}
      </Button>
    </DialogActions>
  </Dialog>
);

export default ConfirmarDialog;
