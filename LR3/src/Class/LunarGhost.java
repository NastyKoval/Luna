package Class;

public class LunarGhost extends LunarObject {
    private String appearance;

    public LunarGhost(String name, String color, int shadowDepth, String appearance) {
        super(name, color, shadowDepth);
        this.appearance = appearance;
    }

    public String getAppearance() {
        return appearance;
    }

    @Override
    public String describe() {
        return "Лунный призрак '" + name + "' (" + appearance + ", " + color + ") бродит в тумане атмосферы...";
    }

    @Override
    public String toString() {
        return "LunarGhost{" +
                "name='" + name + '\'' +
                ", color='" + color + '\'' +
                ", shadowDepth=" + shadowDepth +
                ", appearance='" + appearance + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        if (!super.equals(obj)) return false;
        LunarGhost ghost = (LunarGhost) obj;
        return java.util.Objects.equals(appearance, ghost.appearance);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(super.hashCode(), appearance);
    }
}