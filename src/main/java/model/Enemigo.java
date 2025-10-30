package model;

import javax.swing.JOptionPane;

public abstract class Enemigo {
    protected String nombre;
    protected int hp;
    protected int ataque;
    protected int defensa;
    protected int experienciaOtorgada;

    public Enemigo(String nombre, int hp, int ataque, int defensa, int experienciaOtorgada) {
        this.nombre = nombre;
        this.hp = hp;
        this.ataque = ataque;
        this.defensa = defensa;
        this.experienciaOtorgada = experienciaOtorgada;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public int getHp() { return hp; }
    public void setHp(int hp) { this.hp = hp; }

    public int getAtaque() { return ataque; }
    public void setAtaque(int ataque) { this.ataque = ataque; }

    public int getDefensa() { return defensa; }
    public void setDefensa(int defensa) { this.defensa = defensa; }

    public int getExperienciaOtorgada() { return experienciaOtorgada; }
    public void setExperienciaOtorgada(int experienciaOtorgada) { this.experienciaOtorgada = experienciaOtorgada; }

    public abstract void atacar(Personaje objetivo);

    public void recibirDaño(int daño) {
        int dañoRecibido = Math.max(daño - defensa, 0);
        hp -= dañoRecibido;
        if (hp < 0) hp = 0;
        JOptionPane.showMessageDialog(null,
                nombre + " recibe " + dañoRecibido + " puntos de daño.\nHP restante: " + hp);
    }

    public boolean estaVivo() {
        return hp > 0;
    }

    public void mostrarEstado() {
        JOptionPane.showMessageDialog(null,
                "=== Enemigo: " + nombre + " ===\n" +
                        "HP: " + hp + "\n" +
                        "Ataque: " + ataque + "\n" +
                        "Defensa: " + defensa);
    }
}
