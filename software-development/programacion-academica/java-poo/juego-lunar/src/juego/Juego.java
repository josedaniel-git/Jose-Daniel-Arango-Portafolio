package juego;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.Timer;

public class Juego extends JFrame implements KeyListener {
    private static final long serialVersionUID = 1L;

    private Figura nave;
    private ArrayList<Asteroide> asteroides;
    private ArrayList<Proyectil> proyectiles;
    private Lienzo lienzo;
    private int puntaje = 0;

    public Juego() {
        nave = new Figura(300, 400);
        asteroides = new ArrayList<>();
        proyectiles = new ArrayList<>();

        for (int i = 0; i < 3; i++) {
            asteroides.add(new Asteroide((int) (Math.random() * 600), 0));
        }

        lienzo = new Lienzo(this, nave, asteroides, proyectiles);
        add(lienzo);

        setTitle("Juego lunar");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);

        addKeyListener(this);
        setFocusable(true);

        Timer timer = new Timer(30, e -> actualizarJuego());
        timer.start();
    }

    public int getPuntaje() {
        return puntaje;
    }

    private void actualizarJuego() {
        for (Proyectil proyectil : proyectiles) {
            proyectil.mover();
        }

        for (Asteroide asteroide : asteroides) {
            asteroide.mover();
        }

        if (Math.random() < 0.01) {
            asteroides.add(new Asteroide((int) (Math.random() * 700), 0));
        }

        revisarColisiones();
        lienzo.repaint();
    }

    private void revisarColisiones() {
        for (int i = 0; i < asteroides.size(); i++) {
            Asteroide asteroide = asteroides.get(i);

            for (int j = 0; j < proyectiles.size(); j++) {
                Proyectil proyectil = proyectiles.get(j);

                if (colision(proyectil.x, proyectil.y, 10, 10, asteroide.x, asteroide.y, 20, 20)) {
                    asteroides.remove(i);
                    proyectiles.remove(j);
                    puntaje++;
                    return;
                }
            }

            if (colision(nave.x, nave.y, 20, 20, asteroide.x, asteroide.y, 20, 20)) {
                JOptionPane.showMessageDialog(this, "Has perdido. Puntaje final: " + puntaje);
                System.exit(0);
            }
        }
    }

    private boolean colision(int x1, int y1, int ancho1, int alto1, int x2, int y2, int ancho2, int alto2) {
        return x1 < x2 + ancho2 && x1 + ancho1 > x2 && y1 < y2 + alto2 && y1 + alto1 > y2;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_LEFT -> nave.mover(-10, 0);
            case KeyEvent.VK_RIGHT -> nave.mover(10, 0);
            case KeyEvent.VK_UP -> nave.mover(0, -10);
            case KeyEvent.VK_DOWN -> nave.mover(0, 10);
            case KeyEvent.VK_SPACE -> proyectiles.add(new Proyectil(nave.x + 10, nave.y));
            default -> { }
        }
    }

    @Override
    public void keyReleased(KeyEvent e) { }

    @Override
    public void keyTyped(KeyEvent e) { }

    public static void main(String[] args) {
        new Juego();
    }
}
