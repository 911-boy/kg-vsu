package test;
import javax.swing.*;
import java.awt.*;

public class DrawPanel extends JPanel{

    private Sky sky;
    private Ground ground;
    private Sun sun;
    private House house;
    private Cloud cloud1;
    private Cloud cloud2;
    private Cloud cloud3;
    private Timer timer;

    public DrawPanel(final int width, final int height, final int timerDelay) {

        this.sky = new Sky(1280, 720, new Color(135, 206, 235));
        this.ground = new Ground(0, 520, 1280, 200, new Color(120, 200, 120));
        this.sun = new Sun(1100, 100, 50, new Color(249,215,28));
        this.house = new House(520, 360, 240, 160);
        this.cloud1 = new Cloud(150, 100, 160, 70, new Color(255, 255, 255, 230));
        this.cloud2 = new Cloud(450, 60, 200, 80, new Color(255, 255, 255, 230));
        this.cloud3 = new Cloud(820, 130, 180, 75, new Color(255, 255, 255, 230));

        this.timer = new Timer(timerDelay, e -> {
            int speed = 2;
            cloud1.move(speed);
            cloud2.move(speed);
            cloud3.move(speed);
            int resetX = this.getWidth() + 20;
            if (cloud1.getX() > resetX) cloud1 = new Cloud(-220, 100, 160, 70, new Color(255,255,255,230));
            if (cloud2.getX() > resetX) cloud2 = new Cloud(-260, 60, 200, 80, new Color(255,255,255,230));
            if (cloud3.getX() > resetX) cloud3 = new Cloud(-240, 130, 180, 75, new Color(255,255,255,230));
            repaint();
        });
        this.timer.start();
    }

    @Override
    public void paint(final Graphics gr) {
        super.paint(gr);
        int w = this.getWidth();
        int h = this.getHeight();

        // фон
        sky = new Sky(w, h, new Color(135, 206, 235));
        sky.draw(gr);

        // земля
        int groundHeight = Math.max(120, h / 4);
        int groundY = h - groundHeight;
        ground = new Ground(0, groundY, w, groundHeight, new Color(120, 200, 120));
        ground.draw(gr);

        // солнце
        int sunRadius = Math.max(30, h / 14);
        sun = new Sun((int)(w * 0.85), (int)(h * 0.12), sunRadius, new Color(249,215,28));
        sun.draw(gr);

        // дом
        int houseW = Math.max(200, w / 5);
        int houseH = Math.max(140, h / 4);
        int houseX = w / 2 - houseW / 2;
        int houseY = groundY - houseH;
        house = new House(houseX, houseY, houseW, houseH);
        house.draw(gr);

        // деревья (4 шт., чуть меньше)
        int scale = Math.max(2, h / 300);
        Tree t1 = new Tree(w / 6, groundY, scale + 1);
        Tree t2 = new Tree(w / 3, groundY, scale);
        Tree t3 = new Tree(w * 2 / 3, groundY, scale + 1);
        Tree t4 = new Tree(w * 5 / 6, groundY, scale);
        t1.draw(gr);
        t2.draw(gr);
        t3.draw(gr);
        t4.draw(gr);
        cloud1.draw(gr);
        cloud2.draw(gr);
        cloud3.draw(gr);

        Graphics2D g = (Graphics2D) gr;
        // Дорога: линии и дуга
        g.setColor(new Color(100, 100, 100));
        int roadY = groundY + groundHeight / 2 - Math.max(10, h / 100);
        int roadH = Math.max(20, h / 36);
        g.fillRoundRect(0, roadY, w, roadH, 20, 20);
        g.setColor(new Color(255, 255, 0));
        Stroke prev = g.getStroke();
        g.setStroke(new BasicStroke(4, BasicStroke.CAP_BUTT, BasicStroke.JOIN_BEVEL, 1f, new float[]{12f, 12f}, 0f));
        g.drawLine(0, roadY + roadH / 2, w, roadY + roadH / 2);
        g.setStroke(prev);
        g.setColor(new Color(90, 90, 90));
        int arcW = Math.max(150, w / 8);
        int arcH = Math.max(60, h / 12);
        g.drawArc(w / 4, roadY - arcH / 2, arcW, arcH, 0, -180);
    }
}


