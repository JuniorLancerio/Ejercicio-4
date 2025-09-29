public class Orco extends Enemigo {
    public Orco(String nombre) { super(nombre, 90, 15, "Orco"); }
    @Override
    public String habilidadEspecial(Combatiente objetivo) {
        objetivo.recibirDanio(10);
        return nombre + " envenena a " + objetivo.getNombre() + " causando 10 de daño por veneno.";
    }
    @Override
    public String tomarTurno() { return nombre + " está listo para atacar."; }
}
