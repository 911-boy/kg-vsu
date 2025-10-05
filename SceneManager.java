package test;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;

/**
 * Менеджер сцены, управляющий всеми объектами и их обновлением
 */
public class SceneManager {
    private final List<Drawable> staticObjects;
    private final List<Cloud> clouds;
    private final SceneConfig config;
    private final Timer timer;
    private int currentWidth;
    private int currentHeight;
    private JPanel panel;
    
    public SceneManager(SceneConfig config, JPanel panel) {
        this.config = config;
        this.panel = panel;
        this.staticObjects = new ArrayList<>();
        this.clouds = new ArrayList<>();
        this.timer = new Timer(config.getTimerDelay(), e -> updateScene());
        initializeClouds();
    }
    
    /**
     * Инициализирует облака
     */
    private void initializeClouds() {
        clouds.clear();
        clouds.add(new Cloud(-220, 100, 160, 70, config.getCloudColor()));
        clouds.add(new Cloud(-260, 60, 200, 80, config.getCloudColor()));
        clouds.add(new Cloud(-240, 130, 180, 75, config.getCloudColor()));
    }
    
    /**
     * Отрисовывает все объекты сцены
     */
    public void render(Graphics graphics, int width, int height) {
        this.currentWidth = width;
        this.currentHeight = height;
        
        // Очищаем список статических объектов
        staticObjects.clear();
        
        // Создаем статические объекты с учетом текущего размера окна
        createStaticObjects(width, height);
        
        // Отрисовываем статические объекты
        for (Drawable drawable : staticObjects) {
            drawable.draw(graphics);
        }
        
        // Отрисовываем облака
        for (Cloud cloud : clouds) {
            cloud.draw(graphics);
        }
    }
    
    /**
     * Создает статические объекты сцены с учетом размера окна
     */
    private void createStaticObjects(int width, int height) {
        // Небо
        Sky sky = new Sky(width, height, config.getSkyColor());
        staticObjects.add(sky);
        
        // Земля
        int groundHeight = Math.max(120, height / 4);
        int groundY = height - groundHeight;
        Ground ground = new Ground(0, groundY, width, groundHeight, config.getGroundColor());
        staticObjects.add(ground);
        
        // Солнце
        int sunRadius = Math.max(30, height / 14);
        Sun sun = new Sun((int)(width * 0.85), (int)(height * 0.12), sunRadius, config.getSunColor());
        staticObjects.add(sun);
        
        // Дом
        int houseW = Math.max(200, width / 5);
        int houseH = Math.max(140, height / 4);
        int houseX = width / 2 - houseW / 2;
        int houseY = groundY - houseH;
        House house = new House(houseX, houseY, houseW, houseH);
        staticObjects.add(house);
        
        // Деревья
        int scale = Math.max(2, height / 300);
        Tree t1 = new Tree(width / 6, groundY, scale + 1);
        Tree t2 = new Tree(width / 3, groundY, scale);
        Tree t3 = new Tree(width * 2 / 3, groundY, scale + 1);
        Tree t4 = new Tree(width * 5 / 6, groundY, scale);
        staticObjects.add(t1);
        staticObjects.add(t2);
        staticObjects.add(t3);
        staticObjects.add(t4);
        
        // Дорога
        Road road = new Road(0, groundY + groundHeight / 2 - Math.max(10, height / 100), 
                           width, Math.max(20, height / 36));
        staticObjects.add(road);
    }
    
    /**
     * Обновляет состояние сцены
     */
    private void updateScene() {
        for (int i = 0; i < clouds.size(); i++) {
            Cloud cloud = clouds.get(i);
            cloud.move(config.getCloudSpeed());
            
            // Проверяем, нужно ли пересоздать облако
            if (cloud.getX() > currentWidth + 20) {
                // Сбрасываем облако в начальную позицию
                switch (i) {
                    case 0:
                        clouds.set(i, new Cloud(-220, 100, 160, 70, config.getCloudColor()));
                        break;
                    case 1:
                        clouds.set(i, new Cloud(-260, 60, 200, 80, config.getCloudColor()));
                        break;
                    case 2:
                        clouds.set(i, new Cloud(-240, 130, 180, 75, config.getCloudColor()));
                        break;
                }
            }
        }
        
        // Перерисовываем панель
        if (currentWidth > 0 && currentHeight > 0 && panel != null) {
            SwingUtilities.invokeLater(() -> panel.repaint());
        }
    }
    
    /**
     * Запускает анимацию
     */
    public void startAnimation() {
        timer.start();
    }
    
    /**
     * Останавливает анимацию
     */
    public void stopAnimation() {
        timer.stop();
    }
}
