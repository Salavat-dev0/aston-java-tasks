package homework3;

// Базовый класс обработчика
abstract class Logger {
    protected Logger nextLogger;

    public void setNextLogger(Logger nextLogger) {
        this.nextLogger = nextLogger;
    }

    public void log(int level, String message) {
        if (canHandle(level)) {
            write(message);
        } else {
            nextLogger.log(level, message);
        }
    }

    abstract protected boolean canHandle(int level);
    abstract protected void write(String message);
}

// Конкретный обработчики
class ConsoleLogger extends Logger {

    @Override
    protected boolean canHandle(int level) {
        return level <= 1;
    }

    @Override
    protected void write(String message) {
        System.out.println("Console Logger: " + message);
    }
}

class FileLogger extends Logger {
    @Override
    protected boolean canHandle(int level) {
        return level <= 2;
    }

    @Override
    protected void write(String message) {
        System.out.println("File Logger: " + message);
    }
}

class ErrorLogger extends Logger {
    @Override
    protected boolean canHandle(int level) {
        return level <= 3;
    }

    @Override
    protected void write(String message) {
        System.out.println("Error Logger: " + message);
    }
}

public class ChainOfResponsibilityPattern {
    public static void main(String[] args) {
        Logger logger = getChain();

        logger.log(1, "Debug message");
        logger.log(2, "Info message");
        logger.log(3, "Error message");
    }

    private static Logger getChain() {
        Logger consoleLogger = new ConsoleLogger();
        Logger fileLogger = new FileLogger();
        Logger errorLogger = new ErrorLogger();

        consoleLogger.setNextLogger(fileLogger);
        fileLogger.setNextLogger(errorLogger);

        return consoleLogger;
    }
}
