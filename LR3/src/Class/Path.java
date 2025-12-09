package Class;
import Enum.Material;
public class Path extends LunarObject {
    private Material material;
    private String appearance; // например: "светлая", "тонкая", "яркая"

    public Path(String name, String color, int shadowDepth, Material material, String appearance) {
        super(name, color, shadowDepth); // вызываем конструктор родителя LunarObject
        this.material = material;
        this.appearance = appearance;
    }

    // Геттеры
    public Material getMaterial() {
        return material;
    }

    public String getAppearance() {
        return appearance;
    }

    // Реализация абстрактного метода describe()
    @Override
    public String describe() {
        String materialStr = (material == Material.SAND) ? "песком" : "мелом";
        return "Дорожка '" + name + "' — " + appearance + ", будто посыпанная " + materialStr +
                ". Цвет: " + color + ", тень: " + (shadowDepth > 5 ? "глубокая" : "лёгкая") + ".";
    }

    // Переопределяем toString()
    @Override
    public String toString() {
        return "Path{" +
                "name='" + name + '\'' +
                ", color='" + color + '\'' +
                ", shadowDepth=" + shadowDepth +
                ", material=" + material +
                ", appearance='" + appearance + '\'' +
                '}';
    }

    // Переопределяем equals() и hashCode(), т.к. есть дополнительные поля
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        if (!super.equals(obj)) return false; // сначала — поля родителя
        Path path = (Path) obj;
        return material == path.material &&
                java.util.Objects.equals(appearance, path.appearance);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(super.hashCode(), material, appearance);
    }
}

