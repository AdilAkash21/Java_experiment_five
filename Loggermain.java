public class Loggermain {
    public static void main(String[] args) {

        Logger logger = new ConsoleLogger();
        logger.log("Hello");

        logger = new PrefixLogger("[DEBUG]");
        logger.log("Something happened");

        logger = new ErrorLogger();
        logger.log("Everything is fine");
        logger.log("ERROR: Something failed");
    }
}

/* ===== OTHER CLASSES ===== */

interface Logger {
    void log(String message);
}

// Logs every message directly
class ConsoleLogger implements Logger {
    @Override
    public void log(String msg) {
        System.out.println(msg);
    }
}

// Adds a custom prefix to all messages
class PrefixLogger implements Logger {
    private String prefix;

    public PrefixLogger(String prefix) {
        this.prefix = prefix;
    }

    @Override
    public void log(String msg) {
        System.out.println(prefix + " " + msg);
    }
}

// Only prints messages that contain "ERROR"
class ErrorLogger implements Logger {
    @Override
    public void log(String msg) {
        if (msg.contains("ERROR")) {
            System.out.println("[ERROR] " + msg);
        }
    }
}
