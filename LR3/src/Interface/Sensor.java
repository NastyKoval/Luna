package Interface;

public interface Sensor {
    String getType(); // Возвращает тип датчика в виде строки
    Object readData(); // Возвращает объект, который зависит от типа датчика
}
