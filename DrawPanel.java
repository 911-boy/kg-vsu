package test;
import javax.swing.*;
import java.awt.*;

/**
 * Панель для отрисовки сцены с использованием менеджера сцены
 */
public class DrawPanel extends JPanel {
    private final SceneManager sceneManager;
    
    public DrawPanel(SceneConfig config) {
        this.sceneManager = new SceneManager(config, this);
        this.sceneManager.startAnimation();
    }
    
    @Override
    public void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        sceneManager.render(graphics, this.getWidth(), this.getHeight());
    }
    
    /**
     * Останавливает анимацию при закрытии панели
     */
    public void cleanup() {
        sceneManager.stopAnimation();
    }
}