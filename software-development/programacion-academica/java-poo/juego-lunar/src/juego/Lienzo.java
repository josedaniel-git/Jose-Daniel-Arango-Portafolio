package juego;

import java.awt.Color;
import java.awt.Graphics;
import java.util.ArrayList;
import javax.swing.JPanel;

public class Lienzo extends JPanel {
    private Figura nave;
    private ArrayList<Asteroide> asteroides;
    private ArrayList<Proyectil> proyectiles;
    private Juego juego;

    public Lienzo(Juego juego, Figura nave, ArrayList<Asteroide> asteroides, ArrayList<Proyectil> proyectiles) {
        this.juego = juego;
        this.nave = nave;
        this.asteroides = asteroides;
        this.proyectiles = proyectiles;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.setColor(new Color(20, 25, 45));
        g.fillRect(0, 0, getWidth(), getHeight());

        g.setColor(Color.WHITE);
        g.drawString("Puntaje: " + juego.getPuntaje(), 10, 20);

        nave.dibujar(g);
        for (Asteroide asteroide : asteroides) {
            asteroide.dibujar(g);
        }
        for (Proyectil proyectil : proyectiles) {
            proyectil.dibujar(g);
        }
    }
}
