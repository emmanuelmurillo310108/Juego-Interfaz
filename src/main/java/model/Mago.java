package model;

import javax.swing.JOptionPane;

public class Mago extends Personaje {

    public Mago(String nombre) {
        super(nombre, 90, 25, 5);
    }

    @Override
    public void atacar() {
        JOptionPane.showMessageDialog(null,
                nombre + " lanza un hechizo de fuego causando " + ataque + " puntos de daño.");
    }

    @Override
    public void habilidadEspecial() {
        int curacion = 30;
        hp = Math.min(hp + curacion, hpMaximo);
        JOptionPane.showMessageDialog(null,
                nombre + " utiliza 'Curación Arcana' y recupera " + curacion + " HP.\nHP actual: " + hp + "/" + hpMaximo);
    }
}

