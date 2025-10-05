package test;
import java.awt.Graphics;

/**
 * Интерфейс для всех объектов, которые могут быть отрисованы на экране
 */
public interface Drawable {
    /**
     * Отрисовывает объект на заданном графическом контексте
     * @param graphics графический контекст для отрисовки
     */
    void draw(Graphics graphics);
    
    /**
     * Обновляет состояние объекта (для анимированных объектов)
     */
    default void update() {
        // По умолчанию ничего не делаем
    }
}
