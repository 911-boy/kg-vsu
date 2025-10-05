package test;
import javax.swing.*;

/**
 * Главный класс приложения
 */
public class Main {
    public static void main(String[] args) {
        
        // Создаем и настраиваем главное окно
        MainWindow window = new MainWindow();
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setExtendedState(JFrame.MAXIMIZED_BOTH);
        window.setVisible(true);
    }
}


