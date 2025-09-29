public abstract class Item {
    protected String nombre;
    protected int cantidad;
    public Item(String nombre, int cantidad) {
        this.nombre = nombre; this.cantidad = cantidad;
    }
    public abstract String aplicarEfecto(Combatiente objetivo);
    public String getNombre() { return nombre; }
    public int getCantidad() { return cantidad; }
    public void reducirCantidad() { if (cantidad > 0) cantidad--; }
}
