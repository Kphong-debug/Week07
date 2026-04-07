public class Logger {
    private static volatile Logger instance = null;
    private String message;

    private Logger(){
        this.message = "Đã tạo logger";
    }

    public static Logger getInstance(){
        if (instance == null){
            synchronized(Logger.class){
                if (instance == null)
                    instance = new Logger();
            }
        }
        return instance;
    }
    
    @Override
    public String toString() {
        return this.message;
    }
}
