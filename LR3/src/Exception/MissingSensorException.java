package Exception;
// Непроверяемое исключение, возникающее при отсутствии необходимого датчика
public class MissingSensorException extends RuntimeException {
    public MissingSensorException(String message) {
        super(message);
    }
}
