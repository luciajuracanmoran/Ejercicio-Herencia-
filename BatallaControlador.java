public class BatallaControlador {

    private final Jugador jugador;
    private final Combatiente enemigo;
    private BatallaVista vista;
    
    public BatallaControlador(Jugador jugador, Combatiente enemigo, BatallaVista vista) {
        this.jugador = jugador;
        this.enemigo = enemigo;
        this.vista = vista;
    }

    public BatallaControlador(Combatiente enemigo, Jugador jugador) {
        this.enemigo = enemigo;
        this.jugador = jugador;
    }
    
    // Ejecuta la acción del jugador (1: Atacar, 2: Ítem (pide submenú), 3: Pasar)
    public String ejecutarAccionJugador(int opcion, Combatiente objetivo) {
        if (!jugador.estaVivo()) { return ""; }
        
        return switch (opcion) {
            case 1 -> jugador.tomarTurno(objetivo);
            case 2 -> "MENU_ITEM";
            case 3 -> jugador.getNombre() + " decide pasar su turno.";
            default -> "Opción inválida. Intenta de nuevo.";
        }; // Atacar

    }
    
    // Ejecuta la acción de usar el item (llamado desde Main)
    public String ejecutarUsoItem(int itemIndex, Combatiente objetivo) {
        if (itemIndex > 0 && itemIndex <= jugador.getInventario().size()) {
            return jugador.usarItem(itemIndex - 1, objetivo); 
        }
        return "ERROR: Índice de ítem inválido o fuera de rango.";
    }
    
    // Ejecuta el turno del enemigo (Automático)
    public String ejecutarTurnoEnemigo() {
        if (enemigo.estaVivo() && jugador.estaVivo()) {
            // El enemigo tiene su propia lógica de decisión en tomarTurno
            return enemigo.tomarTurno(jugador);
        }
        return ""; 
    }
    
    public boolean batallaContinua() {
        return jugador.estaVivo() && enemigo.estaVivo();
    }
    
    public String obtenerResultado() {
        if (jugador.estaVivo()) { return jugador.getNombre(); } 
        else if (enemigo.estaVivo()) { return enemigo.getNombre(); } 
        else { return "Empate"; }
    }

    public String iniciarBatalla() {
        String mensajeInicio = vista.obtenerMensaje(jugador.getMensajeInicio()) + "\n";
        mensajeInicio += vista.obtenerEstado(jugador, enemigo) + "\n";
        mensajeInicio += vista.obtenerMensaje(enemigo.getMensajeInicio());
        return mensajeInicio;
    }
}