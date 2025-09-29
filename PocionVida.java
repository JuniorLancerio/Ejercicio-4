public class PocionVida extends Item {
    public PocionVida(int cantidad) { super("Poción de Vida", cantidad); }
    @Override
    public String aplicarEfecto(Combatiente objetivo) {
        if (cantidad > 0) {
            objetivo.recibirDanio(-30);
            reducirCantidad();
            return "Se usa " + nombre + " en " + objetivo.getNombre() + " recuperando 30 de vida.";
        }
        return "No quedan " + nombre + ".";
    }
}
