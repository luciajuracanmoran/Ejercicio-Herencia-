import java.util.ArrayList;

public class BatallaVista {
    
    public String obtenerEstado(Combatiente combatiente1, Combatiente combatiente2) {
        return "\n--------------------------------------------------" +
            "\nESTADO ACTUAL DE LA BATALLA:" +
            "\n  -> " + combatiente1.toString() +
            "\n  -> " + combatiente2.toString() +
            "\n--------------------------------------------------";
    }

    public String obtenerMensaje(String mensaje) {
        return ">> " + mensaje; 
    }
    
    // Menú Principal: Incluye la opción de Ítem
    public String obtenerMenuJugador(Jugador jugador) {
        StringBuilder menu = new StringBuilder("Elige tu acción:\n");
        menu.append("1. Atacar\n");
        menu.append("2. Usar Ítem (Inventario: ").append(jugador.getCapacidadInventario()).append(")\n");
        menu.append("3. Pasar turno");
        return menu.toString();
    }
    
    // Menú de Ítems: Muestra el inventario dinámicamente
    public String obtenerMenuBateriaItems(ArrayList<Item> inventario) {
        StringBuilder menu = new StringBuilder("--- Elige un Ítem para usar ---\n");
        if (inventario.isEmpty() || inventario.stream().allMatch(item -> item.getCantidad() == 0)) {
            return menu.append("¡Inventario vacío o ítems agotados!").toString();
        }
        for (int i = 0; i < inventario.size(); i++) {
            Item item = inventario.get(i);
            menu.append(i + 1).append(". ").append(item.getNombre()).append(" (x").append(item.getCantidad()).append(")\n");
        }
        menu.append("0. Volver al menú principal");
        return menu.toString();
    }
    
    public String obtenerResultado(String nombreGanador) {
        return "\n==================================================" +
            "\n¡FIN DE LA BATALLA! El ganador es: " + nombreGanador +
            "\n==================================================";
    }
}