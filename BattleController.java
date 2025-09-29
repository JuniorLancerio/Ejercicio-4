import java.util.*;

public class BattleController {
    private List<Combatiente> combatientes;
    private Queue<String> accionesRecientes;
    private BattleView vista;
    private Jugador jugador;

    public BattleController(Jugador jugador, List<Enemigo> enemigos, BattleView vista) {
        this.jugador = jugador;
        this.vista = vista;
        this.combatientes = new ArrayList<>();
        combatientes.add(jugador);
        combatientes.addAll(enemigos);
        this.accionesRecientes = new LinkedList<>();
    }

    public void iniciarBatalla() {
        boolean batallaActiva = true;
        for (Combatiente c : combatientes) registrarAccion(c.mensajeInicio());

        while (batallaActiva) {
            System.out.println(vista.mostrarEstadoCombatientes(combatientes));
            System.out.println(vista.mostrarAccionesRecientes(accionesRecientes));
            System.out.println(vista.mostrarMenu());

            int opcion = vista.menuJugador();
            switch (opcion) {
                case 1 -> {
                    List<Combatiente> enemigos = combatientes.subList(1, combatientes.size());
                    int idx = vista.pedirObjetivo(enemigos);
                    Combatiente objetivo = enemigos.get(idx);
                    registrarAccion(jugador.atacar(objetivo));
                }
                case 2 -> {
                    if (jugador.getInventario().isEmpty()) {
                        registrarAccion("No tienes ítems.");
                        break;
                    }
                    Item item = jugador.getInventario().get(0);
                    registrarAccion(jugador.usarItem(item, jugador));
                }
                case 3 -> registrarAccion(jugador.getNombre() + " pasó el turno.");
                case 4 -> {
                    registrarAccion(jugador.getNombre() + " se rindió.");
                    batallaActiva = false;
                }
            }

            for (int i = 1; i < combatientes.size(); i++) {
                Combatiente e = combatientes.get(i);
                if (e.estaVivo()) registrarAccion(e.atacar(jugador));
            }

            if (!jugador.estaVivo()) {
                registrarAccion(jugador.mensajeMuerte());
                batallaActiva = false;
            }
            boolean enemigosVivos = combatientes.subList(1, combatientes.size())
                    .stream().anyMatch(Combatiente::estaVivo);
            if (!enemigosVivos) {
                registrarAccion(jugador.mensajeVictoria());
                batallaActiva = false;
            }
        }
    }

    private void registrarAccion(String accion) {
        if (accionesRecientes.size() == 3) accionesRecientes.poll();
        accionesRecientes.offer(accion);
    }
}
