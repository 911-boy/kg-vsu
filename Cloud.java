package test;
import java.awt.*;

/**
 * Класс для отрисовки облака
 */
public class Cloud implements Drawable, Movable {
    private int x;
    private final int y;
    private final int width;
    private final int height;
    private final Color color;

    public Cloud(final int x, final int y, final int width, final int height, final Color color) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.color = color;
    }

    @Override
    public void move(int dx) {
        this.x += dx;
    }

    @Override
    public int getX() {
        return this.x;
    }

    @Override
    public void draw(Graphics graphics) {
        Graphics2D g = (Graphics2D) graphics;
        g.setColor(this.color);
        g.fillOval(this.x, this.y, this.width, this.height);
        g.fillOval(this.x - this.width/3, this.y + this.height/6, this.width/2, this.height/2);
        g.fillOval(this.x + this.width/3, this.y + this.height/6, this.width/2, this.height/2);
        g.fillOval(this.x + this.width/6, this.y - this.height/4, this.width/2, this.height/2);
    }
}



