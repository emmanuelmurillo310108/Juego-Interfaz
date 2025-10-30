package model;

import javax.swing.JOptionPane;

public class Arquero extends Personaje {

    public Arquero(String nombre) {
        super(nombre, 100, 20, 10);
    }

    @Override
    public void atacar() {
        JOptionPane.showMessageDialog(null,
                nombre + " dispara una flecha certera causando " + ataque + " puntos de daño.");
    }

    @Override
    public void habilidadEspecial() {
        int dañoExtra = ataque + 15;
        JOptionPane.showMessageDialog(null,
                nombre + " usa 'Lluvia de Flechas' infligiendo " + dañoExtra + " puntos de daño adicionales.");
    }
}
