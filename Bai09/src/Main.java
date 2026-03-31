import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


class Student implements Serializable{
    private String id, name;
    private double gpa;

    public Student(String id, String name, double gpa){
        this.id = id;
        this.name = name;
        this.gpa = gpa;
    }

    @Override
    public String toString() {
        return this.name + " - " + this.gpa;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);

        String inputFile = inp.nextLine();
        String outputFile = inp.nextLine();

        try (ObjectOutputStream dos = new ObjectOutputStream(new FileOutputStream(inputFile))) {
            List<Student> student = new ArrayList<>();

            while(true){
                String id = inp.next();
                if (id.equals("END")) break;
                String name = inp.next();
                double gpa = inp.nextDouble();
                
                inp.nextLine();

                student.add(new Student(id, name, gpa));
                dos.writeObject(student.getLast());
            }
            
        } catch(FileNotFoundException e){
            System.out.println("Không tìm thấy file ghi");
        } catch (IOException e) {
            System.out.println("I/O error: " + e.getMessage()) ;
        }  

        try (ObjectInputStream dis = new ObjectInputStream(new FileInputStream(outputFile))) {
            while(true){
                String output = dis.readObject().toString();
                System.out.println(output);
            }
        } catch (EOFException e) {
            System.out.println("Đã in hết file");
        } catch(ClassNotFoundException e){
            System.out.println("Không có Class Student để đọc");
        } catch(IOException e){
            System.out.println("I/O error: " + e.getMessage());
        }
        inp.close();
    }
}
