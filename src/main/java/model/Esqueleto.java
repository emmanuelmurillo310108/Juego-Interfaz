package model;

import javax.swing.*;

public class Esqueleto extends Enemigo {

    public Esqueleto(String nombre, int hp, int ataque, int defensa, int experienciaOtorgada) {
        super(nombre, hp, ataque, defensa, experienciaOtorgada);
    }

    @Override
    public void atacar(Personaje objetivo) {
        int daño = Math.max(ataque - objetivo.getDefensa(), 0);

        JOptionPane.showMessageDialog(null,
                nombre + " ataca a " + objetivo.getNombre() + " causando " + daño + " puntos de daño");

        objetivo.setHp(objetivo.getHp() - daño);
        if (objetivo.getHp() < 0) objetivo.setHp(0);

        JOptionPane.showMessageDialog(null,
                objetivo.getNombre() + " recibe " + daño + " de daño.\nHP restante: " + objetivo.getHp());
    }

    @Override
    public void recibirDaño(int cantidad) {
        int dañoReal = Math.max(0, cantidad - getDefensa());
        setHp(getHp() - dañoReal);
        if (getHp() < 0) setHp(0);
    }
}
