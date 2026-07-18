package juego;

import java.awt.Color;
import java.awt.Graphics;

public class Figura {
    int x;
    int y;

    public Figura(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void mover(int dx, int dy) {
        x += dx;
        y += dy;
    }

    public void dibujar(Graphics g) {
        g.setColor(Color.ORANGE);
        int[] px = {x, x + 20, x + 10};
        int[] py = {y + 20, y + 20, y};
        g.fillPolygon(px, py, 3);

        g.setColor(Color.RED);
        g.fillRect(x + 2, y + 20, 5, 5);
        g.fillRect(x + 13, y + 20, 5, 5);
    }
}
