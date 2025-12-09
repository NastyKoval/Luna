package Class;
import Exception.LandingException;
public class Rocket extends LunarObject {
    private String landingSite;
    private boolean isLanded;

    public Rocket(String name, String color, int shadowDepth, String landingSite) {
        super(name, color, shadowDepth); // инициализируем родительские поля
        this.landingSite = landingSite;
        this.isLanded = false; // изначально ракета НЕ приземлилась
    }

    // Геттеры
    public String getLandingSite() {
        return landingSite;
    }

    public boolean isLanded() {
        return isLanded;
    }

    // Метод попытки посадки
    public boolean tryLand() throws LandingException {
        // Имитируем случайность: 70% успеха, 30% провал
        if (Math.random() < 0.3) {
            throw new LandingException("Посадка не удалась! Слишком неровная поверхность у '" + landingSite + "'.");
        }
        this.isLanded = true;
        return true;
    }

    // Реализация абстрактного метода describe()
    @Override
    public String describe() {
        String status = isLanded ? "успешно приземлилась" : "ещё в воздухе";
        return "Ракета '" + name + "' (" + color + ") " + status +
                " на '" + landingSite + "'. Глубина тени: " + shadowDepth + ".";
    }

    // Переопределяем toString()
    @Override
    public String toString() {
        return "Rocket{" +
                "name='" + name + '\'' +
                ", color='" + color + '\'' +
                ", shadowDepth=" + shadowDepth +
                ", landingSite='" + landingSite + '\'' +
                ", isLanded=" + isLanded +
                '}';
    }

    // Переопределяем equals() и hashCode()
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        if (!super.equals(obj)) return false; // поля родителя
        Rocket rocket = (Rocket) obj;
        return isLanded == rocket.isLanded &&
                java.util.Objects.equals(landingSite, rocket.landingSite);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(super.hashCode(), landingSite, isLanded);
    }
}