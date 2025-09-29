import java.util.ArrayList;
import java.util.List;

public abstract class Jugador extends Combatiente {
    protected List<Item> inventario;

    public Jugador(String nombre, int vida, int ataque) {
        super(nombre, vida, ataque);
        this.inventario = new ArrayList<>();
    }

    public String usarItem(Item item, Combatiente objetivo) {
        if (inventario.contains(item) && item.getCantidad() > 0) {
            return item.aplicarEfecto(objetivo);
        } else {
            return "No tienes ese ítem disponible.";
        }
    }

    public List<Item> getInventario() { return inventario; }
}
