package es.iescamas.programacion.entidad;
import java.util.Objects;
import java.util.UUID;

public final class Usuario {
    private final UUID id;
    private final String nombre;
    private final int edad;
    private final String email;   // normalizado a lower-case
    private final String ciudad;

    public Usuario(String nombre, int edad, String email, String ciudad) {
        this(UUID.randomUUID(), nombre, edad, email, ciudad);
    }

    public Usuario(UUID id, String nombre, int edad, String email, String ciudad) {
        if (id == null) throw new IllegalArgumentException("id invalido");

        this.nombre = validarNoVacio(nombre, "nombre invalido");
        this.edad = validarEdad(edad);
        this.email = validarEmail(email);
        this.ciudad = validarNoVacio(ciudad, "ciudad invalida");
        this.id = id;
    }

    private static String validarNoVacio(String s, String msg) {
        if (s == null || s.isBlank()) throw new IllegalArgumentException(msg);
        return s.trim();
    }

    private static int validarEdad(int e) {
        if (e < 0 || e > 120) throw new IllegalArgumentException("edad invalida");
        return e;
    }

    private static String validarEmail(String email) {
        if (email == null || email.isBlank()) throw new IllegalArgumentException("email invalido");
        String e = email.trim().toLowerCase();

        int at = e.indexOf('@');
        if (at <= 0 || at != e.lastIndexOf('@') || at == e.length() - 1) {
            throw new IllegalArgumentException("email invalido");
        }
        String dominio = e.substring(at + 1);
        if (dominio.isBlank() || !dominio.contains(".")) {
            throw new IllegalArgumentException("email invalido");
        }
        return e;
    }

    public UUID getId() { return id; }
    public String getNombre() { return nombre; }
    public int getEdad() { return edad; }
    public String getEmail() { return email; }
    public String getCiudad() { return ciudad; }

    public String getDominioEmail() {
        return email.substring(email.indexOf('@') + 1);
    }

    @Override
    public String toString() {
        return "Usuario{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", edad=" + edad +
                ", email='" + email + '\'' +
                ", ciudad='" + ciudad + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Usuario)) return false;
        Usuario usuario = (Usuario) o;
        return id.equals(usuario.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
