package test;
import java.awt.*;

/**
 * Класс для отрисовки солнца
 */
public class Sun implements Drawable {
    private final int x;
    private final int y;
    private final int radius;
    private final Color color;

    public Sun(final int x, final int y, final int radius, final Color color) {
        this.x = x;
        this.y = y;
        this.radius = radius;
        this.color = color;
    }

    @Override
    public void draw(Graphics graphics) {
        Graphics2D g = (Graphics2D) graphics;
        g.setColor(this.color);
        g.fillOval(this.x - this.radius, this.y - this.radius, this.radius * 2, this.radius * 2);
        g.setColor(new Color(249,215,28, 70));
        g.fillOval(this.x - this.radius - 30, this.y - this.radius - 30, (this.radius + 30) * 2, (this.radius + 30) * 2);
        g.setColor(new Color(255, 200, 0));
        Stroke prev = g.getStroke();
        g.setStroke(new BasicStroke(3));
        for (int i = 0; i < 12; i++){
            double angle = Math.toRadians(i * 30);
            int x1 = this.x + (int)(Math.cos(angle) * (this.radius + 10));
            int y1 = this.y + (int)(Math.sin(angle) * (this.radius + 10));
            int x2 = this.x + (int)(Math.cos(angle) * (this.radius + 40));
            int y2 = this.y + (int)(Math.sin(angle) * (this.radius + 40));
            g.drawLine(x1, y1, x2, y2);
        }
        g.setStroke(prev);
    }
}



