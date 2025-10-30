package model;

import javax.swing.JOptionPane;

public class Guerrero extends Personaje {

    public Guerrero(String nombre) {
        super(nombre, 130, 18, 15);
    }

    @Override
    public void atacar() {
        JOptionPane.showMessageDialog(null,
                nombre + " ataca con su espada causando " + ataque + " puntos de daño.");
    }

    @Override
    public void habilidadEspecial() {
        int defensaExtra = 5;
        defensa += defensaExtra;
        JOptionPane.showMessageDialog(null,
                nombre + " usa 'Postura Defensiva' aumentando su defensa en +" + defensaExtra + " por este combate.\nDefensa actual: " + defensa);
    }
}

