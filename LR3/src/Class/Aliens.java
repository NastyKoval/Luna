package Class;
public class Aliens extends LunarObject {
    private String shipType;

    public Aliens(String name, String color, int shadowDepth, String shipType) {
        super(name, color, shadowDepth);
        this.shipType = shipType;
    }

    public String getShipType() {
        return shipType;
    }

    @Override
    public String describe() {
        return "Инопланетяне " + color + "цвета, по имени: " + name + "прилетели на " + shipType + " Они угнали мою ракету:(.";
    }

    @Override
    public String toString() {
        return "Aliens{" +
                "name='" + name + '\'' +
                ", color='" + color + '\'' +
                ", shadowDepth=" + shadowDepth +
                ", shipType='" + shipType + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        if (!super.equals(obj)) return false;
        Aliens aliens = (Aliens) obj;
        return java.util.Objects.equals(shipType, aliens.shipType);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(super.hashCode(), shipType);
    }
}