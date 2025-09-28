package test;
import java.awt.*;

public class Sky {
    private int width;
    private int height;
    private Color color;

    public Sky(final int width, final int height, final Color color) {
        this.width = width;
        this.height = height;
        this.color = color;
    }

    void draw(final Graphics gr){
        Graphics2D g = (Graphics2D) gr;
        g.setColor(this.color);
        g.fillRect(0, 0, this.width, this.height);
    }
}



