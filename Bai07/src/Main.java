import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner inp = new Scanner (System.in);

        String sourcePath = inp.nextLine();
        String destPath = inp.nextLine();

        int cntLine = 0;

        BufferedReader reader = null;
        PrintWriter writer = null;

        try {
            reader = new BufferedReader(new FileReader(sourcePath));
            writer = new PrintWriter(new FileWriter(destPath));

            String line;
            while((line = reader.readLine()) != null){
                writer.println(line);
                cntLine++;
            }

            System.out.println("Copy successfull: " + cntLine);
        } catch (FileNotFoundException e) {
            File sourceFile = new File(sourcePath);
            if (!sourceFile.exists())
                System.out.println("Source file not found");
            else
                System.out.println("Cannot create destination file");
        } catch (IOException e){
            System.out.println("I/O error" + e.getStackTrace());
        } finally{
            inp.close();
        }
    }
}
