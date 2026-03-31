import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

class Customer {
    private String id, name;
    public Customer(String id, String name){
        this.name = name;
        this.id = id;
    }

    @Override
    public String toString() {
        return "Khách hàng " + this.name;
    }
}

class Message{
    private String id, content;
    public Message(String id, String content){
        this.id = id;
        this.content = content;
    }

    @Override
    public String toString() {
        return this.content;
    }
}

class Ticket{
    private String id, content, timestamp;
    public Ticket(String id, String content, String timestamp){
        this.id = id;
        this.content = content;
        this.timestamp = timestamp;
    }
}


public class Main {
    public static void main(String[] args) {
        Customer customerA = new Customer("001", "John");
        Customer customerB = new Customer("002", "Bill");
        
        Queue<Customer> CustomerQueue = new LinkedList<>();
        Stack<Message> MessageHistory = new Stack<>();

        CustomerQueue.add(customerA);
        CustomerQueue.add(customerB);

        if (!CustomerQueue.isEmpty()) {
            Customer currentCustomer = CustomerQueue.poll();
            System.out.println("Đang hỗ trợ: " + currentCustomer.toString()); 

            MessageHistory.add(new Message("001", "Xin chào bạn John" ));
            MessageHistory.add(new Message("002", "Đơn hàng của bạn đã được tiếp nhận"));
            MessageHistory.add(new Message("003", "Gõ nhầm: Đơn hàng đã bị hủy"));

            System.out.println("Lịch sử tin nhắn (Trước khi Undo): " + MessageHistory.peek());
            MessageHistory.pop();
            System.out.println("Lịch sử tin nhắn (Sau khi Undo): " + MessageHistory.peek());

            while(!MessageHistory.isEmpty()) MessageHistory.pop();
        }

        System.out.println();
        if (!CustomerQueue.isEmpty()){
            Customer currentCustomer = CustomerQueue.poll();
            System.out.println("Đang hỗ trợ: " + currentCustomer.toString());
            MessageHistory.add(new Message("003", "Xin chào bạn Bill"));
            MessageHistory.add(new Message("004", "Đơn hàng của bạn đã được tiếp nhận"));

            System.out.println("Lịch sử tin nhắn: " + MessageHistory.peek());

            while(!MessageHistory.isEmpty()) MessageHistory.pop();
        }

        while(!CustomerQueue.isEmpty()) CustomerQueue.remove();

        System.out.println();
        if (CustomerQueue.isEmpty()) System.out.println("Không còn khách!");
    }
}
