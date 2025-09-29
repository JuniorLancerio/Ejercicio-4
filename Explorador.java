public class Explorador extends Jugador {
    public Explorador(String nombre) {
        super(nombre, 100, 15);
        inventario.add(new PocionVida(2));
        inventario.add(new PocionFuerza(1));
    }

    @Override
    public String tomarTurno() { return nombre + " espera su turno."; }
}
