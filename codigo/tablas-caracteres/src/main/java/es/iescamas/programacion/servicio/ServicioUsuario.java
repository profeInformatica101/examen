package es.iescamas.programacion.servicio;

import es.iescamas.programacion.entidad.Usuario;

/**
 * INTERFAZ DE SERVICIO - EXAMEN (90 minutos)
 *
 * Se trabaja con una tabla 2x2 de Usuario (Usuario[][]) que será
 * rellenada automáticamente con datos de prueba (por ejemplo, Faker).
 *
 * El objetivo es evaluar:
 * - Recorridos correctos de tablas
 * - Tratamiento y normalización de Strings
 * - Validación de datos
 * - Código claro, sin duplicaciones
 *
 * REGLAS GENERALES:
 * - Si un String de entrada es null -> IllegalArgumentException("texto null")
 * - Si la tabla es null -> IllegalArgumentException("tabla null")
 * - Si una celda de la tabla es null, se ignora (no debe provocar error)
 * - No usar streams ni expresiones lambda (solo bucles clásicos)
 */
public interface ServicioUsuario {

    // =========================
    // A) CONFIGURACIÓN DE TABLA
    // =========================

    /**
     * Guarda internamente la tabla de usuarios.
     * La tabla debe ser EXACTAMENTE de tamaño 2x2.
     *
     * @param tabla tabla 2x2 de Usuario
     * @throws IllegalArgumentException si tabla es null o no es 2x2
     */
    void setTabla(Usuario[][] tabla);

    /**
     * Devuelve la tabla almacenada.
     *
     * @return tabla 2x2 de Usuario
     */
    Usuario[][] getTabla();

    // =========================
    // B) MÉTODOS DE TABLAS (3)
    // =========================

    /**
     * Devuelve una nueva tabla 2x2 de String con los nombres
     * de los usuarios NORMALIZADOS (trim + espacios simples + Title Case).
     *
     * Si una celda es null, devuelve "" en esa posición.
     *
     * @return tabla 2x2 de nombres normalizados
     */
    String[][] tablaNombresNormalizados();

    /**
     * Calcula y devuelve la edad media de los usuarios no nulos.
     *
     * Si no hay ningún usuario válido, devuelve 0.0
     *
     * @return edad media
     */
    double edadMedia();

    /**
     * Devuelve el usuario de mayor edad.
     *
     * En caso de empate, se devuelve el primero encontrado
     * recorriendo la tabla por filas.
     *
     * Si no hay usuarios, devuelve null.
     *
     * @return usuario de mayor edad o null
     */
    Usuario usuarioMayorEdad();

    // =========================
    // C) MÉTODOS DE STRINGS (3)
    // =========================

    /**
     * Normaliza un texto:
     * - Elimina espacios iniciales y finales
     * - Reduce múltiples espacios internos a uno solo
     *
     * @param texto texto a normalizar
     * @return texto normalizado
     * @throws IllegalArgumentException si texto es null ("texto null")
     * @throws IllegalArgumentException si queda vacío ("texto vacio")
     */
    String normalizarTexto(String texto);

    /**
     * Devuelve el dominio del email en minúsculas.
     *
     * Ejemplo:
     * "  Ana@IES.COM  " -> "ies.com"
     *
     * Debe validar que el email:
     * - Contiene exactamente un '@'
     * - Tiene dominio válido
     *
     * @param email email del usuario
     * @return dominio en minúsculas
     * @throws IllegalArgumentException si email es inválido ("email invalido")
     */
    String dominioEmail(String email);

    /**
     * Comprueba si una ciudad es válida.
     *
     * Una ciudad es válida si:
     * - Tras normalizar, solo contiene letras y espacios
     *   (se permiten acentos y ñ)
     * - Cada palabra tiene longitud >= 2
     *
     * @param ciudad nombre de la ciudad
     * @return true si es válida, false en caso contrario
     * @throws IllegalArgumentException si ciudad es null ("texto null")
     */
    boolean ciudadValida(String ciudad);
}
