import java.util.List;
import java.util.Queue;
import java.util.Scanner;

public class BattleView {
    private Scanner sc = new Scanner(System.in);

    public int menuJugador() { return sc.nextInt(); }

    public String mostrarMenu() {
        return """
        1. Atacar
        2. Usar ítem
        3. Pasar turno
        4. Rendirse
        """;
    }

    public String mostrarEstadoCombatientes(List<Combatiente> combatientes) {
        StringBuilder sb = new StringBuilder();
        for (Combatiente c : combatientes) {
            sb.append(c.getNombre()).append(" - Vida: ").append(c.getVida()).append("\n");
        }
        return sb.toString();
    }

    public String mostrarAccionesRecientes(Queue<String> acciones) {
        StringBuilder sb = new StringBuilder("Últimas acciones:\n");
        for (String a : acciones) {
            sb.append(" - ").append(a).append("\n");
        }
        return sb.toString();
    }

    public int pedirObjetivo(List<Combatiente> enemigos) {
        for (int i = 0; i < enemigos.size(); i++) {
            System.out.println((i + 1) + ". " + enemigos.get(i).getNombre());
        }
        return sc.nextInt() - 1;
    }
}
