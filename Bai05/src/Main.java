import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

class Book{
    private String id, title, author;
    private int year;

    public Book(String id, String title, String author, int year){
        this.id = id;
        this.title = title;
        this.author = author;
        this.year = year;
    }

    public String getId(){
        return this.id;
    }

    @Override
    public String toString() {
        return  this.title + " - " + this.author + " - " + this.year;
    }
}

public class Main {
    public static void main(String[] args) {
        List<Book> bookList = new ArrayList<>();
        Map<String, Book> bookHashMap = new HashMap<>();
        Map<String, Book> bookTreeMap = new TreeMap<>();

        Book book1 = new Book("B001", "Lập trình nâng cao", "Nguyễn Văn A", 2000);
        Book book2 = new Book("B002", "Tư duy Oop", "Lê Văn B", 2000);
        Book book3 = new Book("B003", "Java cơ bản đến nâng cao", "Trần Thị C", 2000);

        String eraseId = "B003";
        String idfindedBook = "B002"; 

        System.out.println("---Dùng array list để lưu---");
        bookList.add(book1);
        bookList.add(book2);
        bookList.add(book3);

        for (Book book : bookList){
            if (book.getId().equals(idfindedBook)){
                System.out.println("Tìm kiếm theo id khi lưu bằng arraylist: " + book.toString());
                break;
            }
        }

        for (Book book : bookList){
            if (book.getId().equals(eraseId)){
                bookList.remove(book);
                break;
            }
        }

        System.out.println("Danh sách sau khi xóa: ");
        for (Book book: bookList) System.out.println(book.toString());

        System.out.println();

        System.out.println("---Dùng hashmap để lưu---");
        bookHashMap.put(book1.getId(), book1);
        bookHashMap.put(book2.getId(), book2);
        bookHashMap.put(book3.getId(), book3);

        System.out.println("Tìm kiếm theo id khi lưu bằng HashMap: " + bookHashMap.get(idfindedBook));

        bookHashMap.remove(eraseId);
        System.out.println("Danh sách sau khi xóa: ");
        for (Map.Entry<String, Book> book: bookHashMap.entrySet())
            System.out.println(book.getValue());

        System.out.println();

        System.out.println("---Dùng treemap để lưu---");
        bookTreeMap.put(book1.getId(), book3);
        bookHashMap.put(book2.getId(), book2);
        bookHashMap.put(book3.getId(), book3);

        System.out.println("Tìm kiếm theo id khi lưu bằng HashMap: " + bookHashMap.get(idfindedBook));

        bookHashMap.remove(eraseId);
        System.out.println("Danh sách sau khi xóa: ");
        for (Map.Entry<String, Book> book: bookHashMap.entrySet())
            System.out.println(book.getValue());

        System.out.println();
        
    }
}
