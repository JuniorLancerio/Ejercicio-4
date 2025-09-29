public class EnemigoJefe extends Enemigo {
    public EnemigoJefe(String nombre) { super(nombre, 200, 30, "Jefe"); }
    @Override
    public String habilidadEspecial(Combatiente objetivo) {
        objetivo.recibirDanio(20);
        return nombre + " lanza un ataque devastador a " + objetivo.getNombre() + " causando 20 de daño.";
    }
    public String habilidadEspecialExtra(Combatiente objetivo) {
        objetivo.recibirDanio(25);
        return nombre + " usa su habilidad extra contra " + objetivo.getNombre() + " causando 25 de daño.";
    }
    @Override
    public String tomarTurno() { return nombre + " prepara un ataque poderoso."; }
}
