public class PocionCuracion extends Item {
    private static final int VIDA_CURADA = 30;

    public PocionCuracion() {
        super("Poción de Curación", "Restaura " + VIDA_CURADA + " puntos de vida.", 1);
    }
    
    public PocionCuracion(int cantidadInicial) {
        super("Poción de Curación", "Restaura " + VIDA_CURADA + " puntos de vida.", cantidadInicial);
    }

    @Override
    public String usar(Combatiente objetivo) {
        if (consumir()) {
            // El Combatiente necesita el método recibirCuracion
            objetivo.recibirCuracion(VIDA_CURADA); 
            return objetivo.getNombre() + " usa la Poción y recupera " + VIDA_CURADA + " HP.";
        }
        return "ERROR: No quedan " + nombre + " disponibles.";
    }
}