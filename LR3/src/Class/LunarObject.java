package Class;
public abstract class LunarObject {

    protected String name;
    protected String color;
    protected int shadowDepth; // глубина тени

    public LunarObject(String name, String color, int shadowDepth) {
        this.name = name;
        this.color = color;
        this.shadowDepth = shadowDepth;
    }

    // Абстрактный метод
    public abstract String describe();

    // Геттеры
    public String getName() {
        return name;
    }

    public String getColor() {
        return color;
    }

    public int getShadowDepth() {
        return shadowDepth;
    }

    // Переопределяем стандартные методы
    @Override
    public String toString() {
        return String.format("LunarObject{name='%s', color='%s', shadowDepth=%d}",
                name, color, shadowDepth);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        LunarObject that = (LunarObject) obj;
        return shadowDepth == that.shadowDepth &&
                java.util.Objects.equals(name, that.name) &&
                java.util.Objects.equals(color, that.color);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(name, color, shadowDepth);
    }
}