package juego;

import java.awt.Color;
import java.awt.Graphics;

public class Proyectil {
    int x;
    int y;

    public Proyectil(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void mover() {
        y -= 10;
    }

    public void dibujar(Graphics g) {
        g.setColor(Color.RED);
        g.fillRect(x, y, 2, 10);
    }
}
