package Exception;
//  Непроверяемое исключение, возникающее при невозможности выполнить навигацию
public class NavigationException extends Exception {
    public NavigationException(String message) {
        super(message);
    }
}
