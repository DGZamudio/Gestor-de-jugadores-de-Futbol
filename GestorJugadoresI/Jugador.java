package GestorJugadoresI;
class Jugador {
    String Nombres;
    String Apellidos;
    String CiudadNacimiento;
    int Posicion;

    public Jugador(String nombres, String apellidos, String ciudadNacimiento, int posicion) {
        this.Nombres          = nombres;
        this.Apellidos        = apellidos;
        this.CiudadNacimiento = ciudadNacimiento;
        this.Posicion         = posicion;
    }
}
