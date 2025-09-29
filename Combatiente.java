import java.util.Random;

public abstract class Combatiente {
    protected String nombre;
    protected int puntosDeVida;
    protected int poderDeAtaque;

    public Combatiente(String nombre, int puntosDeVida, int poderDeAtaque) {
        this.nombre = nombre;
        this.puntosDeVida = puntosDeVida;
        this.poderDeAtaque = poderDeAtaque;
    }

    public abstract String tomarTurno(Combatiente objetivo);
    public abstract String getMensajeInicio();
    
    //Método abstracto para la habilidad 
    public String usarHabilidad(Combatiente objetivo) { return "Pasar turno."; } 
    
    // Método para atacar (Lógica de batalla compartida)
    public String atacar(Combatiente objetivo) {
        int danio = this.poderDeAtaque + (new Random().nextInt(5) - 2); 
        objetivo.recibirDanio(danio);
        return this.nombre + " ataca a " + objetivo.getNombre() + " con " + danio + " puntos de daño.";
    }

    public void recibirDanio(int danio) {
        this.puntosDeVida -= danio;
        if (this.puntosDeVida < 0) {
            this.puntosDeVida = 0;
        }
    }
    
    // NUEVO: Para uso de ítems (PocionCuracion)
    public void recibirCuracion(int curacion) {
        this.puntosDeVida += curacion;

    }

    // Getters
    public String getNombre() { return nombre; }
    public int getPuntosDeVida() { return puntosDeVida; }
    public boolean estaVivo() { return puntosDeVida > 0; }
    
    @Override
    public String toString() {
        return nombre + " (Vida: " + puntosDeVida + ", Ataque: " + poderDeAtaque + ")";
    }

    public String getMensajeMuerte() {
        return this.nombre + " ha sido derrotado.";
    }
}
