import java.util.concurrent.locks.ReentrantLock;

class Counter{
    private int value = 0;
    private ReentrantLock lock = new ReentrantLock();

    public void increament(){
        if (lock.tryLock()){
            try {
                value++;
            } catch (Exception e) {
                e.printStackTrace();
            } finally{
                lock.unlock();
            }
        }
    }

    public int getValue() {
        return value;
    }
}
public class Main {
    public static void main(String[] args) {
        Counter count = new Counter();

        Runnable run = new Runnable() {
            @Override
            public void run() {
                for (int i = 1; i <= 10000; i++)
                    count.increament();
            }
        };

        Thread thread1 = new Thread(run);
        Thread thread2 = new Thread(run);
        Thread thread3 = new Thread(run);
        Thread thread4 = new Thread(run);

        thread1.start();
        thread2.start();
        thread3.start();
        thread4.start();

        try {
            thread1.join();
            thread2.join();
            thread3.join();
            thread4.join();
        } catch (Exception e) {
            e.printStackTrace();
        }

        System.out.println(count.getValue());
    }
}
