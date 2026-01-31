package es.iescamas.programacion.ej5;
public class GestorUsuario {

    public static String generarInforme(Usuario[] usuarios) {
        if (usuarios == null) {
            throw new IllegalArgumentException("array null");
        }

        StringBuilder sb = new StringBuilder();
        sb.append("INFORME USUARIOS\n");
        sb.append("================\n");

        int contador = 0;

        for (Usuario usuario : usuarios) {
            if (usuario == null) {
                continue;
            }

            contador++;

            sb.append(contador).append(") ")
              .append(usuario.getNombre()).append(" (")
              .append(usuario.getEdad()).append(") - ")
              .append(usuario.getEmail()).append(" - ")
              .append(usuario.getCiudad()).append("\n");
        }

        sb.append("TOTAL: ").append(contador);

        return sb.toString();
    }
}