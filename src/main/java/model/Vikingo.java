package model;

import javax.swing.JOptionPane;

public class Vikingo extends Personaje {

    public Vikingo(String nombre) {
        super(nombre, 140, 22, 12);
    }

    @Override
    public void atacar() {
        JOptionPane.showMessageDialog(null,
                nombre + " lanza un golpe brutal con su hacha causando " + ataque + " puntos de daño.");
    }

    @Override
    public void habilidadEspecial() {
        int dañoExtra = 35;
        hp -= 10;
        JOptionPane.showMessageDialog(null,
                nombre + " entra en 'Furia Nórdica' causando " + dañoExtra +
                        " puntos de daño extra, pero pierde 10 HP en el proceso.\nHP actual: " + hp + "/" + hpMaximo);
    }
}

