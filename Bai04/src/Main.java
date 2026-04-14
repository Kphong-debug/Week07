import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;

class BookStore {
    private static Map <String, Integer> bookList = new HashMap<>();
    private static final ReentrantReadWriteLock readWriteLock = new ReentrantReadWriteLock(); 

    public static int getStock(String tilte){
        readWriteLock.readLock().lock();
        try {
            return bookList.get(tilte);
        }
        finally { 
            readWriteLock.readLock().unlock();
        }
    }

    public static void addBook(String title, int quantity){
        readWriteLock.writeLock().lock();
        try{
            if (bookList.get(title) != null){
                int oldQtt = bookList.get(title);
                bookList.remove(title, oldQtt);
                bookList.put(title, oldQtt + quantity);
            }
            else bookList.put(title, quantity);
        } finally{
            readWriteLock.writeLock().unlock();
        }
    }

    public static void borrow(String title, int quantity){
        readWriteLock.writeLock().lock();
        try {
            if (bookList.get(title) < quantity)
                System.out.println("Số lượng sách hiện có không đủ");
            else if (bookList.get(title) == null)
                System.out.println("Sách này không tồn tại");
            else{
                int oldQtt = bookList.get(title);
                bookList.remove(title, oldQtt);
                bookList.put(title, oldQtt - quantity);
            }
        } finally{
            readWriteLock.writeLock().unlock();
        }
    }
}
public class Main {
    public static void main(String[] args) {
        BookStore.addBook("Lập trình nâng cao", 10);
        BookStore.addBook("Java basic", 20);
        BookStore.addBook("Tư duy Oop", 15);

        Runnable read1 = new Runnable() {
            @Override
            public void run() {
                System.out.println(BookStore.getStock("Lập trình nâng cao"));
                System.out.println();
            }
        };
        Runnable read2 = new Runnable() {
            @Override
            public void run() {
                System.out.println(BookStore.getStock("Java basic"));
                System.out.println();
            }
        };
        Runnable read3 = new Runnable() {
            @Override
            public void run() {
                System.out.println(BookStore.getStock("Tư duy Oop"));
                System.out.println();
            }
        };

        Runnable add = new Runnable() {
            @Override
            public void run() {
                BookStore.addBook("Lập trình nâng cao", 3);
                System.out.println("After adding: " + BookStore.getStock("Lập trình nâng cao"));
                System.out.println();
            }
        };

        Runnable borrow = new Runnable() {
            @Override
            public void run() {
                BookStore.borrow("Java basic", 5);
                System.out.println("After borrowing: " + BookStore.getStock("Java basic"));
                System.out.println();
            }
        };

        Thread thread1 = new Thread(read1);
        Thread thread2 = new Thread(read2);
        Thread thread3 = new Thread(read3);

        Thread addThread = new Thread(add);
        Thread borrowThread = new Thread(borrow);

        thread1.start();
        thread2.start();
        thread3.start();
        addThread.start();
        borrowThread.start();

        try {
            thread1.join();
            thread2.join();
            thread3.join();

            addThread.join();
            borrowThread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
