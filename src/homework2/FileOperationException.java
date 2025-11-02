package homework2;

// Собственное исключение для операций с файлом
public class FileOperationException extends RuntimeException{
    public FileOperationException(String message, Throwable cause) {
        super(message, cause);
    }
}
