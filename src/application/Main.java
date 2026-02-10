package application;

import java.util.ArrayList;
import java.util.List;

public class Main {

    static int CURRENT_YEAR = 2026;

    public static void main(String[] args) {

        // Definición de constantes para saludo y año actual.

        final String GREETING_MESSAGE = "¡Hola, bienvenid@!";

        // Crear un arreglo de nombres de 5 estudiantes.

        String[] studentNames = {"Carlos", "Luciana", "Nijhyreth", "Carolina", "JuanManuel"};

        // Crear un arreglo de años de nacimiento correspondientes a los estudiantes.

        Integer[] birthYears = {2001, 1978, 2009, 2008, 1980};

        // Crear lista de edades no como arreglo.

        List<Integer> agesList = new ArrayList<>();

        // Saludar a cada estudiante y mostrar su edad actual.

        showMessage(GREETING_MESSAGE);
        showMessage("--------------------------------------------------------");

        // Llenar la lista de edades a partir del arreglo de años de nacimiento.
        agesList = fillAgesList(birthYears);

        // Mostrar el nombre de cada estudiante junto con su edad actual.
        for (int i = 0; i < studentNames.length; i++) {
            showMessage(studentNames[i] + " tiene " + agesList.get(i) + " años.");
        }
    }

    // Crear metodo para mensajes.

    public static void showMessage(String message) {
        System.out.println(message);
    }

    // Crear metodo para calcular edad.
    public static int calculateAge(int birthYear) {
        return CURRENT_YEAR - birthYear;
    }

    // Crear metodo para llenar la lista de edades a partir del arreglo de años de nacimiento.
    public static List<Integer> fillAgesList(Integer[] birthYears) {
        List<Integer> ages = new ArrayList<>();
        for (Integer birthYear : birthYears) {
            ages.add(calculateAge(birthYear));
        }
        return ages;
    }

}
