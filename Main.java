import java.util.*;

public class Main {
    public static void main(String[] args) {
        Jugador jugador = new Guerrero("Arthas");
        List<Enemigo> enemigos = Arrays.asList(new Orco("Orco1"), new Hechicero("Hechicero1"));
        BattleView vista = new BattleView();
        BattleController controlador = new BattleController(jugador, enemigos, vista);

        controlador.iniciarBatalla();
    }
}