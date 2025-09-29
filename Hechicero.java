public class Hechicero extends Enemigo {
    public Hechicero(String nombre) { super(nombre, 80, 12, "Hechicero"); }
    @Override
    public String habilidadEspecial(Combatiente objetivo) {
        objetivo.recibirDanio(8);
        return nombre + " lanza un hechizo debilitador a " + objetivo.getNombre() + " causando 8 de daño.";
    }
    @Override
    public String tomarTurno() { return nombre + " prepara su magia."; }
}
