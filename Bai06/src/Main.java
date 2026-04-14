import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

class ArraySecondLargest implements Callable<Integer> {
    private int size;
    private List<Integer> arr = new ArrayList<>();

    public ArraySecondLargest(int size) {
        this.size = size;
    }

    public void addElement(int element) {
        arr.add(element);
    }

    @Override
    public Integer call() throws Exception {
        if (size < 2) {
            return null;
        }
        
        Integer largest = null;
        Integer secondLargest = null;
        
        for (int x : arr) {
            if (largest == null) {
                largest = x;
            } else if (x > largest) {
                secondLargest = largest;
                largest = x;
            } else if (x < largest) {
                if (secondLargest == null || x > secondLargest) {
                    secondLargest = x;
                }
            }
        }
        
        return secondLargest;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        
        int n = inp.nextInt();

        try (ExecutorService pool = Executors.newFixedThreadPool(n)) {
            List<Future<Integer>> futures = new ArrayList<>();
            for (int numarr = 0; numarr < n; numarr++) {
                int arrSize = inp.nextInt();
                ArraySecondLargest arr = new ArraySecondLargest(arrSize);
                for (int i = 1; i <= arrSize; i++) {
                    arr.addElement(inp.nextInt());
                }
                futures.add(pool.submit(arr));
            }

            int arrId = 0;
            int totalSum = 0;

            for (Future<Integer> future : futures) {
                try {
                    Integer ans = future.get(); 
                    
                    System.out.print("Array " + arrId + ": ");
                    if (ans == null) {
                        System.out.print("Not found\n");
                    } else {
                        System.out.print("second largest = " + ans + "\n");
                        totalSum += ans;
                    }
                    arrId++;
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            
            System.out.println("\nSum = " + totalSum);
            
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            inp.close();
        }
    }
}