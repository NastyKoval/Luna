package Class;
import java.util.ArrayList;

import Record.NavigationResult;

import Enum.Material;

import Record.LightIntensity;

import Exception.NavigationException;
import Exception.MissingSensorException;

import Interface.Sensor;

//  Сканирует окружение, пытается двигаться, реагирует на опасности.
public class MoonRover {

    private String name;
    private ArrayList<Sensor> sensors;
    private Path currentPath;
    private Mountain nearbyMountain;

    // Вложенный внутренний класс
    public class SignalChecker {
         //Случайно имитирует потерю сигнала (примерно в 20% случаев)
        public boolean isSignalLost() {
            return Math.random() < 0.2;
        }
    }

    public MoonRover(String name, Path currentPath, Mountain nearbyMountain) {
        this.name = name;
        this.sensors = new ArrayList<>();
        this.currentPath = currentPath;
        this.nearbyMountain = nearbyMountain;
    }

    public void addSensor(Sensor sensor) {
        this.sensors.add(sensor);
    }

    /**
     * Пытается выполнить движение вперёд.
     * Может пропустить ход из-за потери сигнала или исключений.
     *
     * @return результат навигации
     */
    public NavigationResult tryMove() {
        SignalChecker checker = new SignalChecker();
        if (checker.isSignalLost()) {
            return new NavigationResult(false, "Сигнал потерян", true);
        }

        // Получаем данные от сенсоров
        LightIntensity lightData = null;
        Material soilData = null;

        for (Sensor sensor : sensors) {
            if ("light".equals(sensor.getType())) {
                lightData = (LightIntensity) sensor.readData(); // ← Исправлено
            } else if ("soil".equals(sensor.getType())) {
                soilData = (Material) sensor.readData();
            }
        }

        // Проверка наличия сенсоров
        if (lightData == null) {
            throw new MissingSensorException("light");
        }
        if (soilData == null) {
            throw new MissingSensorException("soil");
        }

        NavigationModule navModule = new NavigationModule();
        try {
            return navModule.decide(lightData, soilData);
        } catch (NavigationException e) {
            return new NavigationResult(false, e.getMessage(), false);
        }
    }
        @Override
        public String toString() {
            return "MoonRover{" +
                    "name='" + name + '\'' +
                    ", currentPath=" + currentPath +
                    ", nearbyMountain=" + nearbyMountain +
                    '}';
        }
    public String getName() {
        return name;
    }

    public Path getCurrentPath() {
        return currentPath;
    }

    public Mountain getNearbyMountain() {
        return nearbyMountain;
    }
}
