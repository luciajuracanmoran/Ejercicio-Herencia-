public class EnemigoOgro extends Enemigo {

    public EnemigoOgro(boolean esJefe) {
        super("Ogro", 80, 15, esJefe);
    }
    
    // Habilidad Base: Curación (afecta a sí mismo)
    private String habilidadOgroBase(Combatiente objetivo) {
        int curacion = 15;
        this.recibirCuracion(curacion);
        return this.nombre + " se concentra y recupera " + curacion + " puntos de vida.";
    }

    // Habilidad Adicional de Jefe: Ataque Feroz 
    private String habilidadJefe(Combatiente objetivo) {
        int danioExtra = 10;
        int danio = this.poderDeAtaque + danioExtra;
        objetivo.recibirDanio(danio);
        return this.nombre + " realiza un Ataque Feroz, infligiendo " + danio + " de daño a " + objetivo.getNombre() + ".";
    }
    
    // Decide qué habilidad usar
    @Override
    public String usarHabilidad(Combatiente objetivo) {
        if (this.esJefe) {
            return habilidadJefe(objetivo);
        } else {
            return habilidadOgroBase(objetivo);
        }
    }
    
    // Lógica de turno (ataque o habilidad)
    @Override
    public String tomarTurno(Combatiente objetivo) {
        if (Math.random() < 0.3) { // 30% de probabilidad de usar habilidad
            return usarHabilidad(objetivo);
        } else {
            return atacar(objetivo);
        }
    }

    @Override
    public String getMensajeInicio() { return this.nombre + " ruge fuertemente. Es un enemigo muy fuerte."; }
}