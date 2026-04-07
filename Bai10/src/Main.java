
class Logger{
    private static volatile Logger instance = null;
    private String message;

    private Logger(){
        this.message = "Tạo logger";
    }

    public static Logger getInsance(){
        if (instance == null){
            synchronized(Logger.class){
                if (instance == null)
                    instance = new Logger();
            }
        }
        return instance;
    }

    public void logInfo(String msg){
        System.out.println("[INFO] " + msg);
    }

    public void logError(String msg){
        System.out.println("[ERROR] " + msg);
    }
}
public class Main {
    public static void main(String[] args) {
        Logger log1 = Logger.getInsance();
        Logger log2 = Logger.getInsance();

        System.out.println("Logger instance equal: " + (log1 == log2));
        log1.logInfo("Application started");
        log2.logInfo("Processing data...");
        log2.logError("Something went wrong");
    }   
}
