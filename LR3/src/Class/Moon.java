package Class;
import Interface.Descriptible;


public class Moon implements Descriptible {

    private boolean hasAtmosphere;

    public Moon() {
        this.hasAtmosphere = false;
    }

    public void enableAtmosphere() {
        this.hasAtmosphere = true;
    }

    public void disableAtmosphere() {
        this.hasAtmosphere = false;
    }

    public boolean hasAtmosphere() {
        return hasAtmosphere;
    }

    @Override
    public String describe() {
        if (hasAtmosphere()) {
            return "Поверхность Луны окутана атмосферой. Тени смягчены, освещение рассеяно.";
        } else {
            return "Поверхность Луны яркая и контрастная. Тени глубокие и чёткие — атмосферы нет.";
        }
    }
}