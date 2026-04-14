import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

class PrimeNum implements Callable<Integer>{
    private int size;
    private int[] arr;
    public PrimeNum(int size, int[] arr){
        this.size = size;
        this.arr = arr;
    }

    @Override
    public Integer call() throws Exception {
        int countPrime = 0;
        for (int i = 0; i < size; i++){
            boolean checkPrime = false;
            for (int j = 2; j * j <= arr[i]; j++){
                checkPrime = (arr[i] % j == 0);
                if (checkPrime == true) break;
            }
            if (arr[i] != 1 && checkPrime == false) countPrime++;
        }
        return countPrime;
    }
}
public class Main {
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        
        int n = inp.nextInt();
        try (ExecutorService pool = Executors.newFixedThreadPool(n)) {
            List<Future<Integer>> futures = new ArrayList<>();
            for (int arrId = 0; arrId < n; arrId++){
                int arrSize = inp.nextInt();
                int[] arr = new int[arrSize];
                for (int i = 0; i < arrSize; i++){
                    arr[i] = inp.nextInt();
                }
                Callable<Integer> task = new PrimeNum(arrSize, arr);
                futures.add(pool.submit(task));
            }
            inp.close();

            int arrId = 0;
            int Mostprime = 0, Mostprimearr = 0;
            for (Future<Integer> future : futures){
                try {
                    Integer ans = future.get();

                    System.out.print("Array " + arrId + ": " + ans + '\n');

                    if (ans > Mostprime){
                        Mostprime = ans;
                        Mostprimearr = arrId;
                    }

                    arrId++;
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            System.out.println("\nMost primes: Array " + Mostprimearr + " with " + Mostprime + " primes");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}