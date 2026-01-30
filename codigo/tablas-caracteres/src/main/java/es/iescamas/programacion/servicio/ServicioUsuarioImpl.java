package es.iescamas.programacion.servicio;

import java.util.Locale;
import java.util.Random;

import com.github.javafaker.Faker;

import es.iescamas.programacion.entidad.Usuario;

public class ServicioUsuarioImpl implements ServicioUsuario {
    private final Faker faker = new Faker(new Locale("es", "ES"));
    private final Random random = new Random();

    private Usuario[][] tabla = new Usuario[20][30];

	public ServicioUsuarioImpl() {
		inicializarTablaConFaker();
	}
	

	@Override
	public String[][] tablaNombresNormalizados() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public double edadMedia() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public Usuario usuarioMayorEdad() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String normalizarTexto(String texto) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String dominioEmail(String email) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean ciudadValida(String ciudad) {
		// TODO Auto-generated method stub
		return false;
	}

	
	 /**
     * Rellena toda la tabla 20x30 con Usuarios usando Faker.
     * Genera:
     * - nombre: faker.name().fullName()
     * - edad: 14..70
     * - email: basado en nombre + dominio aleatorio
     * - ciudad: faker.address().city()
     *
     * Además, deja un pequeño % de celdas a null para probar robustez.
     */
    private void inicializarTablaConFaker() {
        String[] dominios = {"gmail.com", "outlook.com", "iescamas.es", "yahoo.es", "proton.me"};

        for (int f = 0; f < tabla.length; f++) {
            for (int c = 0; c < tabla[f].length; c++) {

                // 8% de celdas null (para probar que el código ignora nulls)
                if (random.nextInt(100) < 8) {
                    tabla[f][c] = null;
                    continue;
                }

                String nombre = faker.name().fullName();

                // Edad razonable (ajusta a tu nivel)
                int edad = faker.number().numberBetween(14, 71);

                // Ciudad
                String ciudad = faker.address().city();

                // Email "realista": nombre + dominio
                String dominio = dominios[random.nextInt(dominios.length)];
                String email = generarEmailDesdeNombre(nombre, dominio);

                tabla[f][c] = new Usuario(nombre, edad, email, ciudad);
            }
        }
    }

    /**
     * Genera un email a partir del nombre:
     * - minúsculas
     * - quita espacios
     * - quita caracteres raros simples
     */
    private String generarEmailDesdeNombre(String nombreCompleto, String dominio) {
        String base = nombreCompleto
                .trim()
                .toLowerCase()
                .replace(" ", ".")
                .replace("'", "")
                .replace("-", ".")
                .replace("á", "a")
                .replace("é", "e")
                .replace("í", "i")
                .replace("ó", "o")
                .replace("ú", "u")
                .replace("ü", "u")
                .replace("ñ", "n");

        // evita dobles puntos (por si había varios espacios)
        while (base.contains("..")) base = base.replace("..", ".");

        // si quedara vacío por algo raro, fallback:
        if (base.isBlank()) base = "usuario" + faker.number().digits(5);

        return base + "@" + dominio;
    }

    // ======================================================
    // Implementación de la interfaz (pendiente / ejemplo)
    // ======================================================

    @Override
    public void setTabla(Usuario[][] tabla) {
        if (tabla == null) throw new IllegalArgumentException("tabla null");
        this.tabla = tabla;
    }

    @Override
    public Usuario[][] getTabla() {
        return tabla;
    }

}
