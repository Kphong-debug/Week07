import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.Callable;
import java.util.concurrent.CompletionService;
import java.util.concurrent.ExecutorCompletionService;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

class Stage1Result{
    private List<Integer> list;
    private int id;
    
    public Stage1Result(int id, List<Integer> list){
        this.list = list;
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public List<Integer> getList() {
        return list;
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
class PrimeSelected implements Callable<Stage1Result>{
    private List<Integer> list;
    private int id;
    
    public PrimeSelected(int id, List<Integer> list){
        this.list = list;
        this.id = id;
    }

    @Override
    public Stage1Result call() throws Exception {
        List<Integer> newList = new ArrayList<>();
        for (int x : list){
            boolean checkPrime = false;
            for (int i = 2; i * i <= x; i++){
                checkPrime = (x % i == 0);
                if (checkPrime == true) break;
            }
            if (x != 1 && checkPrime == false) newList.add(x);
        }

        return new Stage1Result(id, newList);
    }
}
public class Main {
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);

        int n = inp.nextInt();
        try (ExecutorService pool1 = Executors.newFixedThreadPool(n);
    ExecutorService pool2 = Executors.newFixedThreadPool(n)) {
            CompletionService<Stage1Result> stage1Completion = new ExecutorCompletionService<>(pool1);
            CompletionService<Long> stage2Completion = new ExecutorCompletionService<>(pool2);
            for (int listId = 0; listId < n; listId++){
                int listSize = inp.nextInt();
                List<Integer> list = new ArrayList<>();
                for (int i = 0; i < listSize; i++){
                    list.add(inp.nextInt());
                }
                Callable<Stage1Result> task = new PrimeSelected(listId, list);
                stage1Completion.submit(task);
            }
            inp.close();

            for (int i = 0; i < n; i++){
                try {
                    Future<Stage1Result> stage1Future = stage1Completion.take();
                    Stage1Result finishedTask = stage1Future.get();

                    int id = finishedTask.getId();
                    List<Integer> newList = finishedTask.getList();
                    
                    System.out.println("Stage 1 - Array " + id + ": " + newList);
                    
                    stage2Completion.submit(new SumList(id, newList));

                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            long totalSum = 0;
            for (int i = 0; i < n; i++){
                try {
                    Future<Long> stage2Future = stage2Completion.take(); 
                    totalSum += stage2Future.get();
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