import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

class ArraySumTask implements Callable<Integer>{
    private int[] arr;  
    private int start, end;

    public ArraySumTask(int[] arr, int start, int end){
        this.arr = arr;
        this.start = start;
        this.end = end;
    }

    @Override
    public Integer call() throws Exception {
        int sum = 0;
        for (int i = this.start; i <= this.end; i++){
            sum += this.arr[i];
        }
        return sum;
    }

}
public class Main {
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);

        int n = inp.nextInt();
        int k = inp.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = inp.nextInt();
        inp.close();

        try (ExecutorService pool = Executors.newFixedThreadPool(4)) {
            List<Future<Integer>> futures = new ArrayList<>();
            int start = 0;
            for (int i = 0; i < k; i++){
                int end = start + (n / k) - 1;
                if (i < (n % k)) end++;
                Callable<Integer> task = new ArraySumTask(arr, start, end);
                futures.add(pool.submit(task));
                start = end + 1;

            }

            int totalSum = 0;
            for (Future<Integer> future : futures){
                try {
                    totalSum += future.get();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            System.out.println(totalSum);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
