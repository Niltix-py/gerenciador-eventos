export const formatarData = (dataHora) =>
  new Date(dataHora).toLocaleString("pt-BR", {
    dateStyle: "long",
    timeStyle: "short",
  });
