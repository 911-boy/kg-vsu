package test;
import java.awt.*;

/**
 * Класс для отрисовки дороги
 */
public class Road implements Drawable {
    private final int x;
    private final int y;
    private final int width;
    private final int height;
    
    public Road(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }
    
    @Override
    public void draw(Graphics graphics) {
        Graphics2D g = (Graphics2D) graphics;
        
        // Основная дорога
        g.setColor(new Color(100, 100, 100));
        g.fillRoundRect(x, y, width, height, 20, 20);
        
        // Желтая разделительная линия
        g.setColor(new Color(255, 255, 0));
        Stroke prev = g.getStroke();
        g.setStroke(new BasicStroke(4, BasicStroke.CAP_BUTT, BasicStroke.JOIN_BEVEL, 1f, new float[]{12f, 12f}, 0f));
        g.drawLine(x, y + height / 2, x + width, y + height / 2);
        g.setStroke(prev);
        
        // Тень дороги
        g.setColor(new Color(90, 90, 90));
        g.fillRoundRect(x, y + height - 2, width, 2, 20, 20);
    }
}
