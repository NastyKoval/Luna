package Exception;
//  Проверяемое исключение, возникающее при неудачной попытке посадки ракеты.
public class LandingException extends Exception {
    public LandingException(String message) {
        super(message);
    }
}
