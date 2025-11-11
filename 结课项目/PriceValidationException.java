// 价格验证异常类
public class PriceValidationException extends Exception {
    public PriceValidationException(String message) {
        super(message);
    }
    
    public PriceValidationException(String message, Throwable cause) {
        super(message, cause);
    }
}