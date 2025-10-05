package test;
import java.awt.Color;

/**
 * Конфигурация для настройки сцены
 */
public class SceneConfig {
    private final Color skyColor;
    private final Color groundColor;
    private final Color sunColor;
    private final Color houseColor;
    private final Color cloudColor;
    private final int timerDelay;
    private final int cloudSpeed;
    
    public SceneConfig() {
        this.skyColor = new Color(135, 206, 235);
        this.groundColor = new Color(120, 200, 120);
        this.sunColor = new Color(249, 215, 28);
        this.houseColor = new Color(210, 180, 140);
        this.cloudColor = new Color(255, 255, 255, 230);
        this.timerDelay = 16;
        this.cloudSpeed = 2;
    }
    
    public SceneConfig(Color skyColor, Color groundColor, Color sunColor, 
                      Color houseColor, Color cloudColor, int timerDelay, int cloudSpeed) {
        this.skyColor = skyColor;
        this.groundColor = groundColor;
        this.sunColor = sunColor;
        this.houseColor = houseColor;
        this.cloudColor = cloudColor;
        this.timerDelay = timerDelay;
        this.cloudSpeed = cloudSpeed;
    }
    
    // Getters
    public Color getSkyColor() { return skyColor; }
    public Color getGroundColor() { return groundColor; }
    public Color getSunColor() { return sunColor; }
    public Color getHouseColor() { return houseColor; }
    public Color getCloudColor() { return cloudColor; }
    public int getTimerDelay() { return timerDelay; }
    public int getCloudSpeed() { return cloudSpeed; }
}
