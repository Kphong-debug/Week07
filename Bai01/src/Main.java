class Task implements Runnable{
    private String name;
    private long durationMs;
    public Task(String name, long durationMs){
        this.name = name;
        this.durationMs = durationMs;
    }

    @Override
    public void run() {
        System.out.println("Start <" + this.name + ">");
        try {
            Thread.sleep(durationMs);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("End <" + this.name + ">");
    }
}
public class Main {
    public static void main(String[] args) {
        Thread thread1 = new Thread(new Task("01", 1000));
        Thread thread2 = new Thread(new Task("02", 1000));

        thread1.start();
        thread2.start();
        try {
            thread1.join();
            thread2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("All task done");
    }
}
