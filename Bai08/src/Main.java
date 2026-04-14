import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

class PrimeSelected implements Callable<List<Integer>>{
    private List<Integer> list;
    private int id;
    
    public PrimeSelected(int id, List<Integer> list){
        this.list = list;
        this.id = id;
    }

    @Override
    public List<Integer> call() throws Exception {
        List<Integer> newList = new ArrayList<>();
        for (int x : list){
            boolean checkPrime = false;
            for (int i = 2; i * i <= x; i++){
                checkPrime = (x % i == 0);
                if (checkPrime == true) break;
            }
            if (x != 1 && checkPrime == false) newList.add(x);
        }
        System.out.println("Stage 1 - Array " + this.id + ": " + newList);
        return newList;
    }
}
class SumList implements Callable<Long>{
    private List<Integer> list;
    private int id;

    public SumList(int id, List<Integer> list){
        this.id = id;
        this.list = list;
    }
    @Override
    public Long call() throws Exception {
        long sum = 0;
        if(list.size() % 2 == 0){
            for (Integer x : list)
                sum += (x * x);
            System.out.println("Stage 2 - Array " + this.id + ": sum of squares = "  + sum);
        }
        else{
            for (Integer x : list)
                sum += (x * x * x);
            System.out.println("Stage 2 - Array " + this.id + ": sum of cubes = " + sum);
        }
        
        return sum;
    }
}
public class Main {
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);

        int n = inp.nextInt();
        try (ExecutorService pool1 = Executors.newFixedThreadPool(n);
    ExecutorService pool2 = Executors.newFixedThreadPool(n)) {
            List<Future<List<Integer>>> futures1 = new ArrayList<>();
            List<Future<Long>> futures2 = new ArrayList<>();
            for (int listId = 0; listId < n; listId++){
                int listSize = inp.nextInt();
                List<Integer> list = new ArrayList<>();
                for (int i = 0; i < listSize; i++){
                    list.add(inp.nextInt());
                }
                Callable<List<Integer>> task = new PrimeSelected(listId, list);
                futures1.add(pool1.submit(task));
            }
            inp.close();

            int listId = 0;
            for (Future<List<Integer>> future : futures1){
                try {
                    List<Integer> newList = future.get();
                    futures2.add(pool2.submit(new SumList(listId, newList)));
                } catch (Exception e) {
                    e.printStackTrace();
                }
                listId++;
            }
            
            Long totalSum = 0L;
            listId = 0;
            for (Future<Long> future : futures2){
                try{
                    totalSum += future.get();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            System.out.println("Total = " + totalSum);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
