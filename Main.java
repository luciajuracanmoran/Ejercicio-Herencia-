import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    
    public static void main(String[] args) {
        
        BatallaVista vista = new BatallaVista();
        //Selección de Rol (Requisito Funcional) 
        try (Scanner scanner = new Scanner(System.in)) {
            //Selección de Rol (Requisito Funcional) 
            String rolElegido = "";
            do {
                System.out.println("--- ¡Bienvenido al Juego de Batalla! ---");
                System.out.println("Selecciona el rol para el Jugador:");
                System.out.println("1. Guerrero (Más Vida/Ataque, 1 Ítem)");
                System.out.println("2. Explorador (Vida/Ataque normal, 3 Ítems)");
                System.out.print("Ingresa tu opción (1 o 2): ");
                try {
                    int rolOpcion = scanner.nextInt();
                    scanner.nextLine();
                    if (rolOpcion == 1) rolElegido = "Guerrero";
                    else if (rolOpcion == 2) rolElegido = "Explorador";
                } catch (InputMismatchException e) {
                    scanner.nextLine();
                }
            } while (rolElegido.isEmpty());
            
            // Creación del Jugador con el rol y los ítems iniciales 
            Jugador heroe = new Jugador("Kratos", rolElegido);
            // Da ítems iniciales basados en su rol (Explorador obtiene 2 Pociones, Guerrero 1)
            int cantidadPociones = heroe.getCapacidadInventario() == 3 ? 2 : 1;
            heroe.agregarItem(new PocionCuracion(cantidadPociones));
            
            // Enemigo (JEFE Ogro en este caso, por variedad)
            Combatiente jefeEnemigo = new EnemigoOgro(true);
            
            BatallaControlador controlador = new BatallaControlador(heroe, jefeEnemigo, vista);
            
            //Inicio de la Batalla
            System.out.println(controlador.iniciarBatalla());
            
            //Ciclo de Batalla INTERACTIVO
            do {
                // La clase Main pide y valida la entrada del usuario
                
                // Lógica del Turno del Jugador
                if (heroe.estaVivo()) {
                    System.out.println("\n--- Turno de " + heroe.getNombre() + " ---");
                    int opcionPrincipal = -1;
                    boolean turnoFinalizado = false;
                    
                    while(!turnoFinalizado) {
                        System.out.println(vista.obtenerMenuJugador(heroe));
                        
                        //Menú Principal (Acción)
                        System.out.print("Ingresa tu acción: ");
                        try {
                            opcionPrincipal = scanner.nextInt();
                            scanner.nextLine();
                        } catch (InputMismatchException e) {
                            scanner.nextLine();
                            opcionPrincipal = -1;
                        }
                        
                        String logAccion = controlador.ejecutarAccionJugador(opcionPrincipal, jefeEnemigo);
                        
                        switch (opcionPrincipal) {
                            case 1, 3 -> {
                                // Atacar (1) o Pasar (3): Turno finalizado
                                System.out.println(vista.obtenerMensaje(logAccion));
                                turnoFinalizado = true;
                            }
                            case 2 -> {
                                // Usar Ítem (2): Ir al submenú (sólo si el controlador indica ir al menú de ítem)
                                if (logAccion.equals("MENU_ITEM")) {
                                    
                                    //Nivel 2: Menú de Ítems
                                    boolean itemElegido = false;
                                    while (!itemElegido) {
                                        System.out.println(vista.obtenerMenuBateriaItems(heroe.getInventario()));
                                        System.out.print("Ingresa el número del ítem o 0 para volver: ");
                                        
                                        int itemOpcion = -1;
                                        try {
                                            itemOpcion = scanner.nextInt();
                                            scanner.nextLine();
                                        } catch (InputMismatchException e) {
                                            scanner.nextLine();
                                        }
                                        
                                        if (itemOpcion == 0) {
                                            break; // Vuelve al menú principal (turno NO finalizado)
                                        } else {
                                            // Se cura a sí mismo (para este prototipo)
                                            String logItem = controlador.ejecutarUsoItem(itemOpcion, heroe);
                                            System.out.println(vista.obtenerMensaje(logItem));
                                            
                                            if (!logItem.contains("ERROR")) {
                                                itemElegido = true; // El ítem se usó, turno finalizado
                                                turnoFinalizado = true;
                                            }
                                        }
                                    }
                                }
                            }
                            default -> System.out.println(vista.obtenerMensaje(logAccion));
                        }
                    }
                }

                // Turno del Enemigo (Automático, si sigue vivo)
                if (jefeEnemigo.estaVivo() && heroe.estaVivo()) {
                    System.out.println("\n--- Turno de " + jefeEnemigo.getNombre() + " ---");
                    String logEnemigo = controlador.ejecutarTurnoEnemigo();
                    System.out.println(vista.obtenerMensaje(logEnemigo));
                }
                
                // Muestra el estado después de ambos turnos
                System.out.println(vista.obtenerEstado(heroe, jefeEnemigo));
                
                // Pausa 
                if(controlador.batallaContinua()){
                    System.out.println("\nPresiona ENTER para continuar el siguiente turno...");
                    scanner.nextLine();
                }
                
            } while (controlador.batallaContinua());
            
            //Fin de la Batalla
            
            String ganador = controlador.obtenerResultado();
            System.out.println(vista.obtenerResultado(ganador));
            
            if (!heroe.estaVivo()) {
                System.out.println(vista.obtenerMensaje(heroe.getMensajeMuerte()));
            } else if (!jefeEnemigo.estaVivo()) {
                System.out.println(vista.obtenerMensaje(jefeEnemigo.getMensajeMuerte()));
            }
        }
    }
}