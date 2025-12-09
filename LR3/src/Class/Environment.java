package Class;

import java.util.ArrayList;
import java.util.Iterator;
import Class.LightSensor;
import Class.SoilSensor;
import Record.LightIntensity;
import Record.NavigationResult;
import Enum.Material;
import Enum.Shape;
import Exception.NavigationException;
import Exception.MissingSensorException;
import Exception.LandingException;
import Interface.Sensor;

public class Environment {

    private Moon moon;
    private LightIntensity sunbeam;
    private ArrayList<LunarObject> objects;
    private MoonRover rover;

    public Environment() {
        this.moon = new Moon();
        this.sunbeam = new LightIntensity(50, false); // яркое лунное освещение
        this.objects = new ArrayList<>();
        // rover будет создан потом, когда будут готовы Path и Mountain
    }

    public void addObject(LunarObject obj) {
        objects.add(obj);
    }

    public void onAtmosphereChange(boolean hasAtmosphere) {
        if (hasAtmosphere) {
            moon.enableAtmosphere();
            // Добавляем призрака, если его ещё нет
            boolean ghostExists = false;
            for (LunarObject obj : objects) {
                if (obj instanceof LunarGhost) {
                    ghostExists = true;
                    break;
                }
            }
            if (!ghostExists) {
                LunarGhost ghost = new LunarGhost(
                        "Лунный Странник",
                        "серебристый",
                        5,
                        "полупрозрачная фигура в плаще"
                );
                addObject(ghost);
            }
        } else {
            moon.disableAtmosphere();
            // Удаляем всех призраков
            Iterator<LunarObject> it = objects.iterator();
            while (it.hasNext()) {
                LunarObject obj = it.next();
                if (obj instanceof LunarGhost) {
                    it.remove();
                }
            }
        }
    }

    public void simulateScenario() {
        System.out.println("Начало симуляции на Луне");


            moon.disableAtmosphere();

        // Создаём основные объекты
        Mountain mountain = new Mountain("Облачная гора ", "тёмная", 10, Shape.CONE);
        Path path = new Path("Светлая дорожка", "белый", 5, Material.CHALK, "светлая дорожка, будто посыпанная мелом");
        Rocket rocket = new Rocket("Ракета Р-7", "серебряно-металлическая", 9, "пригорок у горы");

        addObject(mountain);
        addObject(path);
        addObject(rocket);

            System.out.println("На фоне чёрного, зияющего пустотой неба вся поверхность Луны казалась особенно яркой и красочной.");
            System.out.println("Этому способствовало отсутствие атмосферы — тени глубокие и чёткие.");
            System.out.println();

            System.out.println(mountain.describe());
            System.out.println(path.describe());
            System.out.println(rocket.describe());
            System.out.println();



        // Сценарий 1: Включаем атмосферу → появляется призрак
        System.out.println("\nСценарий: появление атмосферы");
        onAtmosphereChange(true);
        System.out.println(moon.describe());
        for (LunarObject obj : objects) {
            if (obj instanceof LunarGhost) {
                System.out.println("Обнаружен объект: " + obj.describe());
            }
        }

        // Сценарий 2: Неудачная посадка → появляются инопланетяне
        System.out.println("\nСценарий: неудачная посадка ракеты");
        try {
            rocket.tryLand();
        } catch (LandingException e) {
            System.out.println("Ракета: " + e.getMessage());
            Aliens invaders = new Aliens(
                    "Пришельцы",
                    "металлический серый",
                    8,
                    "дискообразный"
            );
            addObject(invaders);
            System.out.println("Появились: " + invaders.describe());
        }

        // Создаём луноход
        this.rover = new MoonRover("Валли:)", path, mountain);

        // Добавляем сенсоры
        rover.addSensor(new LightSensor(sunbeam));
        rover.addSensor(new SoilSensor(Material.CHALK));

        // Сценарий 3: Работа лунохода
        System.out.println("\nСценарий: движение лунохода");

        for (int i = 1; i <= 3; i++) {
            System.out.println("Попытка движения #" + i);
            try {
                NavigationResult result = rover.tryMove();
                if (result.signalLost()) {
                    System.out.println("  Сигнал потерян");
                } else if (result.canMove()) {
                    System.out.println("  " + result.reason());
                } else {
                    System.out.println("  Навигация: " + result.reason());
                }
            } catch (MissingSensorException e) {
                System.out.println("  Ошибка: " + e.getMessage());
            }
        }

        System.out.println("\nСимуляция завершена");
    }
}