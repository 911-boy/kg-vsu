package test;
import java.awt.*;

/**
 * Класс для отрисовки земли
 */
public class Ground implements Drawable {
    private final int x;
    private final int y;
    private final int width;
    private final int height;
    private final Color color;

    public Ground(final int x, final int y, final int width, final int height, final Color color) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.color = color;
    }

    @Override
    public void draw(Graphics graphics) {
        Graphics2D g = (Graphics2D) graphics;
        g.setColor(this.color);
        g.fillRect(this.x, this.y, this.width, this.height);
    }
}



