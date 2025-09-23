package controlador;

import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;
import modelo.Palabra;
import modelo.PalabraDao;

public class Validar {

    private PalabraDao palabraDAO;
    private Palabra palabraSeleccionada;
    private char[] palabraOculta;
    private int intentosRestantes;
    private Set<Character> letrasUsadas; // Para controlar letras repetidas

    public Validar() {
        PalabraDao PalabraDAO = new PalabraDao();
        intentosRestantes = 6;
        letrasUsadas = new HashSet<>();
        seleccionarPalabraAleatoria();
    }

    private void seleccionarPalabraAleatoria() {
        List<Palabra> listaPalabras = palabraDAO.listar();
        if (!listaPalabras.isEmpty()) {
            Random rand = new Random();
            palabraSeleccionada = listaPalabras.get(rand.nextInt(listaPalabras.size()));
            palabraOculta = new char[palabraSeleccionada.getPalabra().length()];
            for (int i = 0; i < palabraOculta.length; i++) {
                palabraOculta[i] = '_';
            }
        }
    }

    // Validar letra
    public boolean validarLetra(char letra) {
        letra = Character.toLowerCase(letra);
        if (!Character.isLetter(letra)) {
            return false; // No es letra
        }
        if (letrasUsadas.contains(letra)) {
            return false; // Ya fue usada
        }
        letrasUsadas.add(letra);
        return true;
    }

    // Intentar adivinar una letra
    public boolean intentarLetra(char letra) {
        letra = Character.toLowerCase(letra);
        boolean acierto = false;
        for (int i = 0; i < palabraSeleccionada.getPalabra().length(); i++) {
            if (Character.toLowerCase(palabraSeleccionada.getPalabra().charAt(i)) == letra) {
                palabraOculta[i] = palabraSeleccionada.getPalabra().charAt(i);
                acierto = true;
            }
        }
        if (!acierto) {
            intentosRestantes--;
        }
        return acierto;
    }

    // Otros métodos como mostrarPalabraOculta(), isGanado(), isPerdido(), obtenerPistas()...
}
