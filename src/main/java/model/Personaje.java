package model;

import javax.swing.JOptionPane;

public abstract class Personaje {
    protected String nombre;
    protected int nivel;
    protected int experiencia;
    protected int hp;
    protected int ataque;
    protected int defensa;

    protected int hpMaximo;
    protected int expParaSubir;

    public Personaje(String nombre, int hp, int ataque, int defensa) {
        this.nombre = nombre;
        this.hp = hp;
        this.hpMaximo = hp;
        this.ataque = ataque;
        this.defensa = defensa;
        this.nivel = 1;
        this.experiencia = 0;
        this.expParaSubir = 100;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public int getNivel() { return nivel; }
    public void setNivel(int nivel) { this.nivel = nivel; }

    public int getExperiencia() { return experiencia; }
    public void setExperiencia(int experiencia) { this.experiencia = experiencia; }

    public int getHp() { return hp; }
    public void setHp(int hp) { this.hp = hp; }

    public int getAtaque() { return ataque; }
    public void setAtaque(int ataque) { this.ataque = ataque; }

    public int getDefensa() { return defensa; }
    public void setDefensa(int defensa) { this.defensa = defensa; }

    public int getHpMaximo() { return hpMaximo; }
    public void setHpMaximo(int hpMaximo) { this.hpMaximo = hpMaximo; }

    public int getExpParaSubir() { return expParaSubir; }
    public void setExpParaSubir(int expParaSubir) { this.expParaSubir = expParaSubir; }

    public abstract void atacar();
    public abstract void habilidadEspecial();

    public void recibirDaño(int daño) {
        int dañoRecibido = Math.max(daño - defensa, 0);
        hp -= dañoRecibido;
        if (hp < 0) hp = 0;
        JOptionPane.showMessageDialog(null,
                nombre + " recibe " + dañoRecibido + " puntos de daño.\nHP restante: " + hp);
    }

    public void ganarExperiencia(int exp) {
        experiencia += exp;
        JOptionPane.showMessageDialog(null,
                nombre + " gana " + exp + " puntos de experiencia.");
        if (experiencia >= expParaSubir) {
            subirNivel();
        }
    }

    protected void subirNivel() {
        nivel++;
        experiencia -= expParaSubir;
        expParaSubir += 50;
        hpMaximo += 20;
        ataque += 5;
        defensa += 3;
        hp = hpMaximo;
        JOptionPane.showMessageDialog(null,
                nombre + " sube al nivel " + nivel + "!\nSus estadísticas han mejorado.");
    }

    public boolean estaVivo() {
        return hp > 0;
    }

    public void mostrarEstado() {
        JOptionPane.showMessageDialog(null,
                "==== " + nombre + " ====\n" +
                        "Nivel: " + nivel + "\n" +
                        "HP: " + hp + "/" + hpMaximo + "\n" +
                        "Ataque: " + ataque + "\n" +
                        "Defensa: " + defensa + "\n" +
                        "Experiencia: " + experiencia + "/" + expParaSubir);
    }
}
