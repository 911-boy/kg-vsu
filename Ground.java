package test;
import java.awt.*;

public class Ground {
    private int x;
    private int y;
    private int width;
    private int height;
    private Color color;

    public Ground(final int x, final int y, final int width, final int height, final Color color) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.color = color;
    }

    void draw(Graphics gr){
        Graphics2D g = (Graphics2D) gr;
        g.setColor(this.color);
        g.fillRect(this.x, this.y, this.width, this.height);
    }
}



