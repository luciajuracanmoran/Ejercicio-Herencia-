public abstract class Enemigo extends Combatiente {
    
    protected boolean esJefe;

    public Enemigo(String nombre, int puntosDeVida, int poderDeAtaque, boolean esJefe) {
        super(nombre, puntosDeVida, poderDeAtaque);
        this.esJefe = esJefe;
        
        // Ajuste de estadísticas si es Jefe
        if (esJefe) {
            this.puntosDeVida = (int) (puntosDeVida * 1.5);
            this.poderDeAtaque = (int) (poderDeAtaque * 1.25);
            this.nombre = "JEFE " + nombre; 
        }
    }
    
    //Habilidad del enemigo es abstracta y se implementa en subclases.
    @Override
    public abstract String usarHabilidad(Combatiente objetivo);
    
    // El método tomarTurno es abstracto para que cada enemigo decida si ataca o usa habilidad.
    @Override
    public abstract String tomarTurno(Combatiente objetivo);
}