import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;

class Orders implements Callable<Boolean>{
    private String id;
    private long processMs;
    private List<String> logs;
    private AtomicInteger successCount;

    public Orders(String id, long processMs, List<String> logs, AtomicInteger successCount){
        this.id = id;
        this.processMs = processMs;
        this.logs = logs;
        this.successCount = successCount;
    }
    @Override
    public Boolean call() throws Exception {
        System.out.println("Start " + id);

        try {
            Thread.sleep(processMs);
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        boolean isSuccess = (processMs <= 1500);
        String state = (isSuccess ? "DONE " : "FAIL ") + id;

        synchronized(logs){
            logs.add(state);
        }

        if (isSuccess)
            successCount.incrementAndGet();

        return isSuccess;
    }
}
public class Main {
    public static void main(String[] args) {
            Scanner inp = new Scanner(System.in);
            int m = inp.nextInt();

            try (ExecutorService pool = Executors.newFixedThreadPool(m)) {
                List<Future<Boolean>> futures = new ArrayList<>();
                List<String> logs = new ArrayList<>();
                AtomicInteger successCount = new AtomicInteger();

                for (int i = 1; i <= m; i++){
                    String id = inp.next();
                    long processMs = inp.nextLong();
                    inp.nextLine();
                    Callable<Boolean> task = new Orders(id, processMs, logs, successCount);
                    futures.add(pool.submit(task));
                }
                inp.close();

                for (Future<Boolean> future: futures){
                    try {
                        future.get();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }

                System.out.println("Success = " + successCount.get());
                for (String log : logs){
                    System.out.println(log);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
    }
}
