package GestorJugadoresPOO;

import java.util.Scanner;

import GestorJugadoresPOO.Equipo.Equipo;
import GestorJugadoresPOO.Jugador.Jugador;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Equipo equipo = new Equipo();
        int opcion;

        do {
            System.out.println("\n--- GESTION DE JUGADORES DE FUTBOL (POO) ---");
            System.out.println("1. Registrar jugador");
            System.out.println("2. Listar jugadores");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = sc.nextInt();
            sc.nextLine(); // Limpiar buffer

            switch (opcion) {
                case 1:
                    Jugador nuevo = leerDatosJugador(sc);
                    equipo.insertarJugador(nuevo);
                    break;
                case 2:
                    equipo.imprimirJugadores();
                    break;
                case 3:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 3);

        sc.close();
    }

    private static Jugador leerDatosJugador(Scanner sc) {
        int pos = -1;
        while (pos < 1 || pos > 11) {
            try {
                System.out.print("Ingresa la posición del jugador (1-11): ");
                pos = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Por favor ingresa un número válido.");
            }
        }

        System.out.print("Ingresa el nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Ingresa el apellido: ");
        String apellido = sc.nextLine();
        System.out.print("Ingresa la ciudad de nacimiento: ");
        String ciudad = sc.nextLine();

        return new Jugador(pos - 1, nombre, apellido, ciudad);
    }
}
