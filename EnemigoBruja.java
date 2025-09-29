public class EnemigoBruja extends Enemigo {
    
    public EnemigoBruja(boolean esJefe) {
        super("Bruja", 35, 12, esJefe);
    }

    // Habilidad Base, reduce el ataque del jugador
    private String habilidadBrujaBase(Combatiente objetivo) {
        int reduccion = 5;
        objetivo.poderDeAtaque -= reduccion; 
        if(objetivo.poderDeAtaque < 0) objetivo.poderDeAtaque = 0;
        return this.nombre + " lanza una Maldición, reduciendo el Ataque de " + objetivo.getNombre() + " en " + reduccion + ".";
    }

    // Habilidad Adicional de Jefe, Envenenar
    private String habilidadJefe(Combatiente objetivo) {
        int danioVeneno = 15;
        objetivo.recibirDanio(danioVeneno);
        return this.nombre + " lanza un hechizo de Veneno, infligiendo " + danioVeneno + " de daño a " + objetivo.getNombre() + ".";
    }
    
    //Decide qué habilidad usar
    @Override
    public String usarHabilidad(Combatiente objetivo) {
        if (this.esJefe) {
            return habilidadJefe(objetivo); // Habilidad adicional
        } else {
            return habilidadBrujaBase(objetivo);
        }
    }
    
    //Lógica de turno (ataque o habilidad)
    @Override
    public String tomarTurno(Combatiente objetivo) {
        if (Math.random() < 0.4) { // 40% de probabilidad de usar habilidad
            return usarHabilidad(objetivo);
        } else {
            return atacar(objetivo);
        }
    }
    
    @Override
    public String getMensajeInicio() { return this.nombre + " invoca un hechizo. ¡Prepárate!"; }

    @Override
    public String getMensajeMuerte() { return this.nombre + " se desintegra en una nube de humo púrpura."; }
}