import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        
        String inputFile = inp.nextLine();
        String outputFile = inp.nextLine();

        try (DataOutputStream dos = new DataOutputStream(new FileOutputStream(inputFile))){
            
            int n = inp.nextInt();
            for (int i = 0; i < n; i++){
                int x = inp.nextInt();
                dos.writeInt(x);
            }

        } catch (IOException e) {
                System.out.println("I/O error: " + e.getMessage());
        }
        

        try ( DataInputStream dis = new DataInputStream(new FileInputStream(outputFile))){
            while(true){
                int num = dis.readInt();
                System.out.println(num);
            }
        } catch (EOFException e) {
            System.out.println("EOFException eror");
        } catch (IOException e){
            System.out.println("I/O error: " + e.getMessage());
        }

        inp.close();
    }   
}
