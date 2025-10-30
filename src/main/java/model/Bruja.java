package model;

import javax.swing.JOptionPane;

public class Bruja extends Personaje {

    public Bruja(String nombre) {
        super(nombre, 85, 28, 6);
    }

    @Override
    public void atacar() {
        JOptionPane.showMessageDialog(null,
                nombre + " lanza un hechizo oscuro causando " + ataque + " puntos de daño.");
    }

    @Override
    public void habilidadEspecial() {
        int roboVida = 20;
        hp = Math.min(hp + roboVida, hpMaximo);
        JOptionPane.showMessageDialog(null,
                nombre + " usa 'Ritual de Sangre' y roba " + roboVida + " HP de su enemigo.\nHP actual: " + hp + "/" + hpMaximo);
    }
}
