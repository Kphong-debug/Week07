class AppConfig {
    private static volatile AppConfig instance = null;

    private String appName, version;
    private int level;

    private AppConfig () {
        this.appName = "Auction app";
        this.version = "1.0.1";
        this.level = 1;
    }

    public static AppConfig getInstane(){
        if (instance == null){
            synchronized(AppConfig.class) {
                if (instance == null)
                    instance = new AppConfig();
            }
        }
        return instance;
    }
}

public class Main{
    public static void main(String[] args){
        Thread thread1 = new Thread(() ->{
            AppConfig app1 = AppConfig.getInstane();
            System.out.println("Thread 1 gets config's info: " + app1.hashCode());
        });

        Thread thread2 = new Thread(() -> {
            AppConfig app2 = AppConfig.getInstane();
            System.out.println("Thread 2 get config's info: " + app2.hashCode());
        });

        thread1.start();
        thread2.start();
    }
}