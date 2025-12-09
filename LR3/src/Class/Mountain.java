package Class;
import Enum.Shape;
public class Mountain extends LunarObject {
    private Shape shape;

    public Mountain(String name, String color, int shadowDepth, Shape shape) {
        super(name, color, shadowDepth);
        this.shape = shape;
    }

    public Shape getShape() {
        return shape;
    }

    @Override
    public String describe() {
        return "Одинокая " + color + " гора '" + name + "' в виде " +
                (shape == Shape.CONE ? "конуса" : "пирамиды") +
                " с глубокой тенью (уровень " + shadowDepth + ").";
    }

    // Переопределяем equals() и hashCode(), потому что у нас есть доп. поле 'shape'
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        if (!super.equals(obj)) return false; // сначала проверяем поля родителя
        Mountain mountain = (Mountain) obj;
        return shape == mountain.shape;
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(super.hashCode(), shape);
    }
}