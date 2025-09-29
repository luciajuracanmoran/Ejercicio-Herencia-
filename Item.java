public abstract class Item {
    protected String nombre;
    protected int cantidad;
    protected String descripcion;

    public Item(String nombre, String descripcion, int cantidad) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.cantidad = cantidad;
    }

    public abstract String usar(Combatiente objetivo);

    public String getNombre() {
        return nombre;
    }

    public int getCantidad() {
        return cantidad;
    }
    
    // Método para consumir el item
    public boolean consumir() {
        if (cantidad > 0) {
            cantidad--;
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return nombre + " (x" + cantidad + ")";
    }
}