package test;
import java.awt.*;

public class Tree {
    private int x;
    private int y;
    private int scale;

    public Tree(final int x, final int y, final int scale) {
        this.x = x;
        this.y = y;
        this.scale = scale;
    }

    void draw(Graphics gr){
        Graphics2D g = (Graphics2D) gr;
        // ствол
        g.setColor(new Color(101, 67, 33));
        g.fillRect(this.x, this.y - 40 * scale, 12 * scale, 40 * scale);

        // крона - несколько эллипсов
        g.setColor(new Color(34, 139, 34));
        int w = 50 * scale;
        int h = 30 * scale;
        g.fillOval(this.x - w/2, this.y - 40 * scale - h, w, h);
        g.fillOval(this.x - w/3, this.y - 40 * scale - h*3/2, w, h);
        g.fillOval(this.x + w/5, this.y - 40 * scale - h, w, h);

        // контуры крон (линии)
        g.setColor(new Color(0, 100, 0));
        g.drawOval(this.x - w/2, this.y - 40 * scale - h, w, h);
        g.drawOval(this.x - w/3, this.y - 40 * scale - h*3/2, w, h);
        g.drawOval(this.x + w/5, this.y - 40 * scale - h, w, h);
    }
}



