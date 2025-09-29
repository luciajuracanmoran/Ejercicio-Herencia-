import java.util.ArrayList;

public class Jugador extends Combatiente {
    private final String rol;
    private final ArrayList<Item> inventario;
    private int capacidadInventario;

    // Constructor que recibe el rol
    public Jugador(String nombre, String rol) {
        super(nombre, 0, 0); // Stats iniciales en 0
        this.rol = rol;
        this.inventario = new ArrayList<>();

        if (rol.equalsIgnoreCase("Guerrero")) {
            this.puntosDeVida = 120; // Más vida
            this.poderDeAtaque = 25; // Más ataque
            this.capacidadInventario = 1; // Poca capacidad para ítems
        } else if (rol.equalsIgnoreCase("Explorador")) {
            this.puntosDeVida = 90; // Vida normal
            this.poderDeAtaque = 18; // Ataque normal
            this.capacidadInventario = 3; // Amplia variedad de ítems (el doble o más)
        }
    }
    
    // El turno es controlado por el menú en Main
    @Override
    public String tomarTurno(Combatiente objetivo) {
        return atacar(objetivo); // Solo se llama si la opción es atacar
    }

    // Lógica de uso de ítem
    public String usarItem(int itemIndex, Combatiente objetivo) {
        if (itemIndex >= 0 && itemIndex < inventario.size()) {
            Item item = inventario.get(itemIndex);
            // Si el ítem se consume, devuelve el resultado del uso
            return item.usar(objetivo);
        }
        return "ERROR: Índice de ítem inválido.";
    }

    public void agregarItem(Item item) {
        if (inventario.size() < capacidadInventario) {
            this.inventario.add(item);
        }
    }
    
    @Override
    public String getMensajeInicio() {
        return this.nombre + ", el " + this.rol + ", se prepara. Inventario: " + this.inventario.size() + "/" + this.capacidadInventario + ".";
    }

    public ArrayList<Item> getInventario() {
        return inventario;
    }
    
    public int getCapacidadInventario() {
        return capacidadInventario;
    }
}