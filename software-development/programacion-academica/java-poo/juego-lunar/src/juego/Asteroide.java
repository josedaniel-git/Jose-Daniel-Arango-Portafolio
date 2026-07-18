package juego;

import java.awt.Color;
import java.awt.Graphics;

public class Asteroide {
    int x;
    int y;
    int dy = (int) (Math.random() * 2 + 1);

    public Asteroide(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void mover() {
        y += dy;
        if (y > 500) {
            y = 0;
            x = (int) (Math.random() * 700);
        }
    }

    public void dibujar(Graphics g) {
        g.setColor(Color.GRAY);
        g.fillOval(x, y, 20, 20);
    }
}
