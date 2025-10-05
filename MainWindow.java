package test;
import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

/**
 * Главное окно приложения
 */
public class MainWindow extends JFrame {
    private final DrawPanel panel;

    public MainWindow() throws HeadlessException {
        // Создаем конфигурацию сцены
        SceneConfig config = new SceneConfig();
        
        // Создаем панель отрисовки с конфигурацией
        panel = new DrawPanel(config);
        
        this.add(panel);
        this.setTitle("Test Scene");
        
        // Добавляем обработчик закрытия окна
        this.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                panel.cleanup();
                dispose();
            }
        });
    }
}



