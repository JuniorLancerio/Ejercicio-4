public abstract class Combatiente {
    protected String nombre;
    protected int vida;
    protected int ataque;

    public Combatiente(String nombre, int vida, int ataque) {
        this.nombre = nombre;
        this.vida = vida;
        this.ataque = ataque;
    }

    public abstract String tomarTurno();

    public String atacar(Combatiente objetivo) {
        objetivo.recibirDanio(ataque);
        return nombre + " atacó a " + objetivo.getNombre() + " causando " + ataque + " de daño.";
    }

    public void recibirDanio(int danio) {
        vida -= danio;
        if (vida < 0) vida = 0;
    }

    public boolean estaVivo() { return vida > 0; }
    public String getNombre() { return nombre; }
    public int getVida() { return vida; }
    public int getAtaque() { return ataque; }

    public String mensajeInicio() { return nombre + " entra en batalla."; }
    public String mensajeMuerte() { return nombre + " ha caído."; }
    public String mensajeVictoria() { return nombre + " ha ganado la batalla."; }
}
