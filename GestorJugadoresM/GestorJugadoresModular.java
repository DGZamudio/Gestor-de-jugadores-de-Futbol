package GestorJugadoresM;
import java.util.Scanner;

class GestorJugadoresModular {
    public static void main(String[] args) {
        String[][] nombres = new String[11][2];
        String[][] apellidos = new String[11][2];
        String[][] ciudades = new String[11][2];
        Scanner sc = new Scanner(System.in);

        int opcion;

        do {
            System.out.println("--- GESTION DE JUGADORES DE FUTBOL ---");
            System.out.println("1. Registrar jugador");
            System.out.println("2. Listar jugadores (Ordenados de posicion 11 a 1)");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opcion: ");

            opcion = sc.nextInt();
            sc.nextLine(); // Limpiar el buffer
            switch (opcion) {
                case 1:
                    String[] datosJugador = recogerJugador(sc);
                    guardarJugador(Integer.parseInt(datosJugador[0]), nombres, datosJugador[1], apellidos, datosJugador[2], ciudades, datosJugador[3]);
                    break;

                case 2:
                    listarJugadores(nombres, apellidos);
                    break;

                case 3:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opción inválida. Intente de nuevo.");
            }
        } while (opcion != 3);
        sc.close();
    }

    static String leerEntradas(Scanner sc, String mensaje) {
        System.out.println(mensaje);
        String input = sc.nextLine();

        return input;
    }

    static String[] recogerJugador(Scanner sc) {
        String[] mensajes = {"Ingresa la posicion del jugador: ", "Ingresa el nombre del jugador: ", "Ingresa el apellido del jugador: ", "Ingresa la ciudad de nacimiento del jugador: "};
        String[] datosJugador  = new String[4];

        while (true) {
            try {
                String posicionInput = leerEntradas(sc, mensajes[0]);
                int posicionInt = Integer.parseInt(posicionInput);
                if (posicionInt >= 1 && posicionInt <= 11) {
                    System.out.println(posicionInt);
                    datosJugador[0] = posicionInput;
                    break;
                }
                System.out.println("Numero no valido, solo numeros del 1 al 11");
            } catch (Exception e) {
                System.out.println("Numero no valido, solo numeros del 1 al 11 ");
            }
        }

        for (int i = 1; i < 4; i++) {
            datosJugador[i] = leerEntradas(sc, mensajes[i]);
        }

        return datosJugador;
    }

    static void guardarJugador(int posicionInput, String nombres[][], String nombreInput, String apellidos[][], String apellidoInput, String ciudades[][], String ciudadInput) {
        int numeroJugador = 0;
        int posicionJugador = posicionInput - 1;
        if (nombres[posicionJugador][0] != null) {
            if (nombres[posicionJugador][1] != null) {
                System.out.println("Maxima capacidad de jugadores por posicion alcanzada, intenta en otra posicion");
                return;
            }
            else {
                numeroJugador = 1;
            }
        }

        System.out.println(posicionJugador);

        nombres[posicionJugador][numeroJugador] = nombreInput;
        apellidos[posicionJugador][numeroJugador] = apellidoInput;
        ciudades[posicionJugador][numeroJugador] = ciudadInput;
    }

    static void listarJugadores(String[][] nombres, String[][] apellidos) {
        System.out.println("\n--- LISTA DE JUGADORES (Posición 11 a 1) ---");
        System.out.printf("%-10s | %-15s | %-15s\n", "POSICION", "NOMBRE", "APELLIDO");
        System.out.println("----------------------------------------");
        int localPosicion = 0;

        for (int i = 10; i >= 0; i--) {
            localPosicion = i+1;
            for (int j = 0; j < 2; j++) {
                if (nombres[i][j] != null) {
                   System.out.printf("%-10d | %-15s | %-15s\n", localPosicion, nombres[i][j], apellidos[i][j]);
                }
            }
        }
    }
}
