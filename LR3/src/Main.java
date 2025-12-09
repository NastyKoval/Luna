import java.util.ArrayList;
import java.util.Iterator;

// Импортируем record'ы
import Record.LightIntensity;
import Record.NavigationResult;

// Импортируем enum'ы
import Enum.Material;
import Enum.Shape;

// Импортируем исключения
import Exception.NavigationException;
import Exception.MissingSensorException;
import Exception.LandingException;

// Импортируем интерфейсы
import Interface.Sensor;

import Class.Environment;
public class Main {
    public static void main(String[] args) {
        Environment env = new Environment();
        env.simulateScenario();
    }
}