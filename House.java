package test;
import java.awt.*;

/**
 * Класс для отрисовки дома
 */
public class House implements Drawable {
    private final int x;
    private final int y;
    private final int width;
    private final int height;

    public House(final int x, final int y, final int width, final int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    @Override
    public void draw(Graphics graphics) {
        Graphics2D g = (Graphics2D) graphics;
        // Корпус дома
        g.setColor(new Color(210, 180, 140));
        g.fillRect(this.x, this.y, this.width, this.height);
        g.setColor(new Color(160, 82, 45));
        g.setStroke(new BasicStroke(2));
        g.drawRect(this.x, this.y, this.width, this.height);

        // Крыша (треугольник)
        int[] rx = {this.x - 10, this.x + this.width/2, this.x + this.width + 10};
        int[] ry = {this.y, this.y - this.height/2, this.y};
        g.setColor(new Color(139, 69, 19));
        g.fillPolygon(rx, ry, 3);
        g.setColor(Color.DARK_GRAY);
        g.drawPolygon(rx, ry, 3);

        // Дверь
        int doorW = this.width/5;
        int doorH = this.height/2;
        int doorX = this.x + this.width/2 - doorW/2;
        int doorY = this.y + this.height - doorH;
        g.setColor(new Color(120, 63, 4));
        g.fillRoundRect(doorX, doorY, doorW, doorH, 10, 10);
        g.setColor(Color.BLACK);
        g.drawRoundRect(doorX, doorY, doorW, doorH, 10, 10);
        g.fillOval(doorX + doorW - 12, doorY + doorH/2, 6, 6);

        // Окна (квадраты, выровнены симметрично)
        g.setColor(new Color(176, 224, 230));
        int win = Math.min(this.width/6, this.height/6);
        int yCenter = this.y + this.height/3 - win/2;
        int leftCenterX = this.x + this.width/3 - win/2;
        int rightCenterX = this.x + this.width*2/3 - win/2;
        g.fillRect(leftCenterX, yCenter, win, win);
        g.fillRect(rightCenterX, yCenter, win, win);
        g.setColor(Color.DARK_GRAY);
        g.drawRect(leftCenterX, yCenter, win, win);
        g.drawRect(rightCenterX, yCenter, win, win);

        // Дымоход (прямоугольник + дуга дыма)
        g.setColor(new Color(120, 63, 4));
        int chX = this.x + this.width - this.width/5;
        int chY = this.y - this.height/3;
        g.fillRect(chX, chY, this.width/12, this.height/3);

        // дым (дуги)
        g.setColor(new Color(200, 200, 200, 180));
        for(int i=0;i<3;i++){
            g.drawArc(chX - 20 - i*15, chY - 30 - i*25, 40, 30, 0, 180);
        }
    }
}