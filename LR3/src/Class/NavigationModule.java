package Class;
import java.util.ArrayList;
import java.util.Iterator;

import Record.LightIntensity;
import Record.NavigationResult;

import Enum.Material;
import Enum.Shape;

import Exception.NavigationException;
import Exception.MissingSensorException;
import Exception.LandingException;

import Interface.Sensor;
// будет принимать решение на основе данных от сенсоров(выбрасывать ошибки)
public class NavigationModule {

    private static final int MIN_LIGHT_THRESHOLD = 30;

    public NavigationResult decide(LightIntensity light, Material soil) throws NavigationException {
        if (light.intensity() < MIN_LIGHT_THRESHOLD) {
            throw new NavigationException("Слишком темно: уровень освещённости = " + light.intensity());
        }
        if (soil == Material.SAND) {
            return new NavigationResult(true, "Почва рыхлая (песок). Движение замедлено.", false);
        } else {
            return new NavigationResult(true, "Поверхность безопасна. Движение разрешено.", false);
        }
    }
}