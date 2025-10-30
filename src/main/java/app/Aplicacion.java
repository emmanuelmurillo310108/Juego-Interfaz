package app;

import javax.swing.JOptionPane;
import java.util.Random;
import model.*;

public class Aplicacion {
    private static Random random = new Random();
//la bienvenida del juego y mensajes
    public static void main(String[] args) {
        JOptionPane.showMessageDialog(null, "Bienvenido a J RPG");

        Personaje jugador = elegirPersonaje();
        if (jugador == null) {
            JOptionPane.showMessageDialog(null, "No se seleccionó personaje, cerrando juego.");
            return;
        }

        JOptionPane.showMessageDialog(null, "Has elegido a "
                + jugador.getClass().getSimpleName() + " llamado " + jugador.getNombre());

        Enemigo enemigo = generarEnemigoAleatorio();
        JOptionPane.showMessageDialog(null, "¡Un " + enemigo.getNombre() + " salvaje aparece");

        batalla(jugador, enemigo);

        JOptionPane.showMessageDialog(null, "Gracias por jugar");
    }
    //eleccion del personaje
    private static Personaje elegirPersonaje() {
        String[] opciones = {"Mago", "Arquero", "Guerrero", "Vikingo", "Bruja"};
        int eleccion = JOptionPane.showOptionDialog(
                null,
                "Elige tu personaje:",
                "Selección de Personaje",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                opciones,
                opciones[0]
        );

        if (eleccion == -1) return null;

        Personaje temp = switch (eleccion) {
            case 0 -> new Mago("Temporal");
            case 1 -> new Arquero("Temporal");
            case 2 -> new Guerrero("Temporal");
            case 3 -> new Vikingo("Temporal");
            case 4 -> new Bruja("Temporal");
            default -> null;
        };
//muestra la informacion de la clase elegida
        String info = "Clase: " + temp.getClass().getSimpleName() + "\n"
                + "HP: " + temp.getHpMaximo() + "\n"
                + "Ataque: " + temp.getAtaque() + "\n"
                + "Defensa: " + temp.getDefensa() + "\n"
                + "Nivel: " + temp.getNivel() + "\n"
                + "Experiencia: " + temp.getExperiencia() + "\n\n"
                + "Deseas elegir esta clase?";

        int confirmar = JOptionPane.showConfirmDialog(null, info, "Confirmar elección", JOptionPane.YES_NO_OPTION);
        if (confirmar != JOptionPane.YES_OPTION) return elegirPersonaje();

        String nombre = JOptionPane.showInputDialog("Ingresa el nombre de tu personaje:");
        if (nombre == null || nombre.trim().isEmpty()) nombre = "Jugador";
//aca muestra el nombre que nombre se el asigna al personaje
        return switch (eleccion) {
            case 0 -> new Mago(nombre);
            case 1 -> new Arquero(nombre);
            case 2 -> new Guerrero(nombre);
            case 3 -> new Vikingo(nombre);
            case 4 -> new Bruja(nombre);
            default -> null;
        };
    }
//genera un numero aleatorio para asignar el enemigo usando switch
    private static Enemigo generarEnemigoAleatorio() {
        int tipo = random.nextInt(3);
        return switch (tipo) {
            case 0 -> new Goblin("Goblin", 60, 20, 5, 25);
            case 1 -> new Esqueleto("Esqueleto", 75, 25, 8, 40);
            default -> new Dragon("Dragón", 120, 35, 15, 80);
        };
    }
//aquí se genera el campo de batalla mostrando el estado del jugador y el enemigo
    private static void batalla(Personaje jugador, Enemigo enemigo) {
        while (jugador.estaVivo() && enemigo.estaVivo()) {
            String estado = "=== ESTADO ===\n"
                    + jugador.getNombre() + " - HP: " + jugador.getHp() + "/" + jugador.getHpMaximo() + "\n"
                    + enemigo.getNombre() + " - HP: " + enemigo.getHp() + "\n\n";
//las opciones para cada accion
            String[] acciones = {"Atacar", "Habilidad Especial", "Rendirse"};
            int opcion = JOptionPane.showOptionDialog(
                    null,
                    estado + "Elige una acción:",
                    "Turno de " + jugador.getNombre(),
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.INFORMATION_MESSAGE,
                    null,
                    acciones,
                    acciones[0]
            );
//la opcion de rendirse
            if (opcion == -1 || opcion == 2) {
                JOptionPane.showMessageDialog(null, jugador.getNombre() + " se rinde");
                return;
            }
//ataque normal (llamando la funcion de la clase Enemigo)
            switch (opcion) {
                case 0 -> {
                    int dañoReal = Math.max(0, jugador.getAtaque() - enemigo.getDefensa());
                    JOptionPane.showMessageDialog(null, jugador.getNombre() + " ataca causando " + dañoReal + " de daño");
                    enemigo.recibirDaño(jugador.getAtaque());
                    JOptionPane.showMessageDialog(null, enemigo.getNombre() + " recibe " + dañoReal +
                            " puntos de daño.\nHP restante: " + enemigo.getHp());
                }
//ataque especial (llamando la funcion de la clase Personaje)
                case 1 -> {
                    JOptionPane.showMessageDialog(null, jugador.getNombre() + " usa su habilidad especial");
                    jugador.habilidadEspecial();
                }
            }
//confirma si el hp del enemigo es 0
            if (!enemigo.estaVivo()) {
                JOptionPane.showMessageDialog(null, "Has derrotado a " + enemigo.getNombre() + "!");
                jugador.ganarExperiencia(enemigo.getExperienciaOtorgada());
                return;
            }
//confirma si el hp del jugador es 0
            enemigo.atacar(jugador);
            if (!jugador.estaVivo()) {
                JOptionPane.showMessageDialog(null,  jugador.getNombre() + " ha sido derrotado!");
                return;
            }
        }
    }
}
