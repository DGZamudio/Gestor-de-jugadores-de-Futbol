package equipo;

import jugador.Jugador;

public class Equipo {
    public Jugador[][] jugadores = new jugador[11][2];

    // public void insertarJugador(Jugador jugador) {
    //     int pos = jugador.posicion;

    //     if (this.jugadores[pos][0] == null) {
    //         this.jugadores[pos][0] = jugador;
    //     }
    //     else if (this.jugadores[pos][1] == null) {
    //         this.jugadores[pos][1] = jugador;
    //     }
    //     else {
    //         System.out.println("Esta posición esta llena intenta con otra");
    //         return;
    //     }

    //     System.out.println("Jugador " + jugador.nombre + " insertado correctamente");
    // }

    // public void imprimirJugadores() {
    //     System.out.println("\n--- LISTA DE JUGADORES (Posición 11 a 1) ---");
    //     System.out.printf("%-10s | %-15s | %-15s\n", "POSICION", "NOMBRE", "APELLIDO");
    //     System.out.println("----------------------------------------");

    //     for (int i = 10; i >= 0; i--) {
    //         for (int j = 0; j < 2; j++) {
    //             if (jugadores[i][j] != null) {
    //                 jugadores[i][j].imprimirJugador();
    //             }
    //         }
    //     }
    // }
}
