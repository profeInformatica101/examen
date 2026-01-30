package es.iescamas.programacion.entidad;


import static org.junit.jupiter.api.Assertions.*;

import java.util.UUID;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class UsuarioTest {

    @Test
    @DisplayName("Crea usuario válido y normaliza email a minúsculas")
    void creaUsuarioValido_normalizaEmail() {
        Usuario u = new Usuario("  Ana María  ", 20, "  ANA@IES.COM  ", "  Sevilla  ");

        assertEquals("Ana María", u.getNombre());
        assertEquals(20, u.getEdad());
        assertEquals("ana@ies.com", u.getEmail());     // normalizado a lower-case
        assertEquals("Sevilla", u.getCiudad());
    }

    @Test
    @DisplayName("Dominio del email se obtiene correctamente")
    void dominioEmail_ok() {
        Usuario u = new Usuario("Luis", 18, "luis@gmail.com", "Camas");
        assertEquals("gmail.com", u.getDominioEmail());
    }

    @Test
    @DisplayName("Nombre inválido: null o vacío lanza excepción")
    void nombreInvalido_lanzaExcepcion() {
        assertThrows(IllegalArgumentException.class,
                () -> new Usuario(null, 20, "a@b.com", "Sevilla"));

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> new Usuario("   ", 20, "a@b.com", "Sevilla"));

        assertEquals("nombre invalido", ex.getMessage());
    }

    @Test
    @DisplayName("Edad inválida: menor que 0 o mayor que 120 lanza excepción")
    void edadInvalida_lanzaExcepcion() {
        IllegalArgumentException ex1 = assertThrows(IllegalArgumentException.class,
                () -> new Usuario("Ana", -1, "a@b.com", "Sevilla"));
        assertEquals("edad invalida", ex1.getMessage());

        IllegalArgumentException ex2 = assertThrows(IllegalArgumentException.class,
                () -> new Usuario("Ana", 121, "a@b.com", "Sevilla"));
        assertEquals("edad invalida", ex2.getMessage());
    }

    @Test
    @DisplayName("Ciudad inválida: null o vacía lanza excepción")
    void ciudadInvalida_lanzaExcepcion() {
        assertThrows(IllegalArgumentException.class,
                () -> new Usuario("Ana", 20, "a@b.com", null));

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> new Usuario("Ana", 20, "a@b.com", "   "));
        assertEquals("ciudad invalida", ex.getMessage());
    }

    @Test
    @DisplayName("Email inválido: null o vacío lanza excepción")
    void emailNullOVacio_lanzaExcepcion() {
        assertThrows(IllegalArgumentException.class,
                () -> new Usuario("Ana", 20, null, "Sevilla"));

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> new Usuario("Ana", 20, "   ", "Sevilla"));
        assertEquals("email invalido", ex.getMessage());
    }

    @Test
    @DisplayName("Email inválido: sin @ lanza excepción")
    void emailSinArroba_lanzaExcepcion() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> new Usuario("Ana", 20, "anagmail.com", "Sevilla"));
        assertEquals("email invalido", ex.getMessage());
    }

    @Test
    @DisplayName("Email inválido: múltiples @ lanza excepción")
    void emailMultipleArroba_lanzaExcepcion() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> new Usuario("Ana", 20, "ana@@gmail.com", "Sevilla"));
        assertEquals("email invalido", ex.getMessage());
    }

    @Test
    @DisplayName("Email inválido: sin dominio lanza excepción")
    void emailSinDominio_lanzaExcepcion() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> new Usuario("Ana", 20, "ana@", "Sevilla"));
        assertEquals("email invalido", ex.getMessage());
    }

    @Test
    @DisplayName("Email inválido: dominio sin punto lanza excepción")
    void emailDominioSinPunto_lanzaExcepcion() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> new Usuario("Ana", 20, "ana@gmail", "Sevilla"));
        assertEquals("email invalido", ex.getMessage());
    }

    @Test
    @DisplayName("equals/hashCode dependen del id: mismo id => iguales")
    void equalsPorId_mismoId() {
        UUID id = UUID.randomUUID();

        Usuario u1 = new Usuario(id, "Ana", 20, "ana@gmail.com", "Sevilla");
        Usuario u2 = new Usuario(id, "Otra", 99, "distinto@otro.com", "Camas");

        assertEquals(u1, u2);
        assertEquals(u1.hashCode(), u2.hashCode());
    }

    @Test
    @DisplayName("equals/hashCode dependen del id: ids distintos => distintos")
    void equalsPorId_idDistinto() {
        Usuario u1 = new Usuario(UUID.randomUUID(), "Ana", 20, "ana@gmail.com", "Sevilla");
        Usuario u2 = new Usuario(UUID.randomUUID(), "Ana", 20, "ana@gmail.com", "Sevilla");

        assertNotEquals(u1, u2);
    }

    @Test
    @DisplayName("Constructor con id null lanza excepción")
    void idNull_lanzaExcepcion() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> new Usuario(null, "Ana", 20, "ana@gmail.com", "Sevilla"));
        assertEquals("id invalido", ex.getMessage());
    }
}
