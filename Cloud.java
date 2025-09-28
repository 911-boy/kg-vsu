package test;
import java.awt.*;

public class Cloud {
    private int x;
    private int y;
    private int width;
    private int height;
    private Color color;

    public Cloud(final int x, final int y, final int width, final int height, final Color color) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.color = color;
    }

    public void move(int dx){
        this.x += dx;
    }

    public int getX(){
        return this.x;
    }

    void draw(Graphics gr){
        Graphics2D g = (Graphics2D) gr;
        g.setColor(this.color);
        g.fillOval(this.x, this.y, this.width, this.height);
        g.fillOval(this.x - this.width/3, this.y + this.height/6, this.width/2, this.height/2);
        g.fillOval(this.x + this.width/3, this.y + this.height/6, this.width/2, this.height/2);
        g.fillOval(this.x + this.width/6, this.y - this.height/4, this.width/2, this.height/2);
    }
}



