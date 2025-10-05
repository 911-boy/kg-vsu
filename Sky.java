package test;
import java.awt.*;

/**
 * Класс для отрисовки неба
 */
public class Sky implements Drawable {
    private final int width;
    private final int height;
    private final Color color;

    public Sky(final int width, final int height, final Color color) {
        this.width = width;
        this.height = height;
        this.color = color;
    }

    @Override
    public void draw(final Graphics graphics) {
        Graphics2D g = (Graphics2D) graphics;
        g.setColor(this.color);
        g.fillRect(0, 0, this.width, this.height);
    }
}



