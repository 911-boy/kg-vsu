# 🏗️ Архитектура проекта

## 📋 Обзор

Проект демонстрирует применение принципов объектно-ориентированного программирования в Java для создания анимированной графической сцены.

## 🎯 Цели проекта

- ✅ Демонстрация принципов ООП
- ✅ Создание расширяемой архитектуры
- ✅ Разделение ответственности между классами
- ✅ Устранение жестких зависимостей
- ✅ Легкость тестирования и поддержки

## 🔄 Поток выполнения

```
Main.main()
    ↓
MainWindow (создание окна)
    ↓
DrawPanel (панель отрисовки)
    ↓
SceneManager (управление сценой)
    ↓
┌─────────────────────────────────┐
│ SceneConfig (настройки)         │
├─────────────────────────────────┤
│ Drawable Objects (объекты)      │
│ ├─ Sky, Ground, Sun             │
│ ├─ House, Tree, Road            │
│ └─ Cloud (implements Movable)   │
└─────────────────────────────────┘
```

## 🏛️ Архитектурные слои

### 1. **Presentation Layer (Слой представления)**
```
Main.java → MainWindow.java → DrawPanel.java
```
- **Ответственность**: Пользовательский интерфейс
- **Технологии**: Swing (JFrame, JPanel)
- **Принципы**: Минимальная логика, только UI

### 2. **Business Logic Layer (Слой бизнес-логики)**
```
SceneManager.java + SceneConfig.java
```
- **Ответственность**: Управление сценой, анимация, конфигурация
- **Принципы**: Централизованное управление, конфигурируемость

### 3. **Domain Layer (Слой предметной области)**
```
Drawable.java + Movable.java + Scene Objects
```
- **Ответственность**: Модель данных, правила отрисовки
- **Принципы**: Инкапсуляция, полиморфизм

## 🎨 Паттерны проектирования

### 1. **Strategy Pattern**
```java
// Интерфейс Drawable определяет стратегию отрисовки
public interface Drawable {
    void draw(Graphics graphics);
}
```

### 2. **Template Method Pattern**
```java
// SceneManager определяет алгоритм отрисовки
public void render(Graphics graphics, int width, int height) {
    // 1. Создать объекты
    createStaticObjects(width, height);
    // 2. Отрисовать объекты
    for (Drawable drawable : staticObjects) {
        drawable.draw(graphics);
    }
}
```

### 3. **Configuration Pattern**
```java
// SceneConfig инкапсулирует настройки
public class SceneConfig {
    private final Color skyColor;
    private final int timerDelay;
    // ...
}
```

## 🔧 Принципы SOLID

### S - Single Responsibility Principle
- **Sky.java** - только отрисовка неба
- **SceneManager.java** - только управление сценой
- **SceneConfig.java** - только хранение настроек

### O - Open/Closed Principle
```java
// Легко добавить новый объект
public class Bird implements Drawable, Movable {
    // Новая функциональность без изменения существующего кода
}
```

### L - Liskov Substitution Principle
```java
// Любой Drawable объект можно заменить другим
Drawable sky = new Sky(...);
Drawable house = new House(...);
// Оба работают одинаково
```

### I - Interface Segregation Principle
```java
// Интерфейсы разделены по функциональности
interface Drawable { void draw(Graphics g); }
interface Movable { void move(int dx); int getX(); }
```

### D - Dependency Inversion Principle
```java
// DrawPanel зависит от абстракции (SceneManager)
// SceneManager зависит от абстракции (Drawable)
// Не от конкретных реализаций
```

## 📊 Диаграмма классов

```
┌─────────────┐
│    Main     │
└─────────────┘
       │
       ▼
┌─────────────┐
│ MainWindow  │
└─────────────┘
       │
       ▼
┌─────────────┐
│  DrawPanel  │
└─────────────┘
       │
       ▼
┌─────────────┐    ┌─────────────┐
│SceneManager │◄───│SceneConfig  │
└─────────────┘    └─────────────┘
       │
       ▼
┌─────────────┐
│  Drawable   │
└─────────────┘
       ▲
   ┌───┼───┐
   │   │   │
┌──▼──┐┌──▼──┐┌──▼──┐
│ Sky ││House││Cloud│
└─────┘└─────┘└─────┘
```

## 🚀 Расширяемость

### Добавление нового объекта сцены:
1. Создать класс, реализующий `Drawable`
2. При необходимости реализовать `Movable`
3. Добавить создание в `SceneManager.createStaticObjects()`

### Добавление новых настроек:
1. Добавить поле в `SceneConfig`
2. Обновить конструкторы и геттеры
3. Использовать в `SceneManager`

### Добавление новой анимации:
1. Создать объект, реализующий `Movable`
2. Добавить в список `movableObjects` в `SceneManager`
3. Обновить логику `updateScene()`

## 🧪 Тестируемость

### Unit тесты:
- Каждый класс можно тестировать изолированно
- Интерфейсы позволяют создавать моки
- Конфигурация легко заменяется

### Integration тесты:
- `SceneManager` можно тестировать с mock объектами
- `DrawPanel` можно тестировать без GUI

## 📈 Производительность

### Оптимизации:
- Объекты создаются только при изменении размера
- Анимация обновляется только для движущихся объектов
- Использование `SwingUtilities.invokeLater()` для UI

### Мониторинг:
- Timer с настраиваемой задержкой
- Контролируемое количество объектов
- Эффективная отрисовка через Graphics2D
