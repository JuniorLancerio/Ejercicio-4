public class PocionFuerza extends Item {
    public PocionFuerza(int cantidad) { super("Poción de Fuerza", cantidad); }
    @Override
    public String aplicarEfecto(Combatiente objetivo) {
        if (cantidad > 0) {
            objetivo.ataque += 5;
            reducirCantidad();
            return "Se usa " + nombre + " en " + objetivo.getNombre() + " aumentando su ataque en +5.";
        }
        return "No quedan " + nombre + ".";
    }
}
