package GestorJugadoresI;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class Main {
    Scanner read;
    ArrayList<Jugador> listaJugadores;

    public Main() {
        this.read = new Scanner(System.in);
        this.listaJugadores = new ArrayList<>();
    }

    public static void main(String[] args) {
        Main gs = new Main();

        int opcion;
        do {
            System.out.println("--- GESTION DE JUGADORES DE FUTBOL ---");
            System.out.println("1. Registrar jugador");
            System.out.println("2. Listar jugadores (Ordenados de posicion 11 a 1)");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opcion: ");

            opcion = gs.read.nextInt();
            gs.read.nextLine(); // Limpiar el buffer

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese nombres: ");
                    String nombre = gs.read.nextLine();

                    System.out.print("Ingrese apellidos: ");
                    String apellido = gs.read.nextLine();

                    System.out.print("Ingrese ciudad de nacimiento: ");
                    String ciudad = gs.read.nextLine();

                    int posicion;
                    while (true) {
                        System.out.print("Ingrese posicion (numero del 1 al 11): ");
                        posicion = gs.read.nextInt();
                        if (posicion >= 1 && posicion <= 11) {
                            break;
                        }
                        System.out.println("Posicion inválida. Debe ser un número entre 1 y 11.");
                    }

                    // Contar cuántos jugadores hay en la posición
                    int contador = 0;
                    for (Jugador j : gs.listaJugadores) {
                        if (j.Posicion == posicion) {
                            contador++;
                        }
                    }

                    if (contador >= 2) {
                        System.out.println("Error: Ya existen 2 jugadores registrados en la posicion " + posicion + ".");
                    } else {
                        gs.listaJugadores.add(new Jugador(nombre, apellido, ciudad, posicion));
                        System.out.println("Jugador registrado con exito!");
                    }
                    break;

                case 2:
                    if (gs.listaJugadores.isEmpty()) {
                        System.out.println("No hay jugadores registrados.");
                    } else {
                        // Ordenar de mayor a menor según la posicion (11 > 1)
                        gs.listaJugadores.sort(Comparator.comparingInt((Jugador j) -> j.Posicion).reversed());

                        System.out.println("\n--- LISTA DE JUGADORES (Posición 11 a 1) ---");
                        System.out.printf("%-10s | %-15s | %-15s\n", "POSICION", "NOMBRE", "APELLIDO");
                        System.out.println("----------------------------------------");
                        for (Jugador j : gs.listaJugadores) {
                            System.out.printf("%-10d | %-15s | %-15s\n", j.Posicion, j.Nombres, j.Apellidos);
                        }
                    }
                    break;

                case 3:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opción inválida. Intente de nuevo.");
            }
        } while (opcion != 3);

        gs.read.close();
    }
}
