package Exception;
//  Непроверяемое исключение, возникающее при попытке симуляции пустой сцены
public class EmptySensorException extends RuntimeException {
    public EmptySensorException(String message) {
        super(message);
    }
}
