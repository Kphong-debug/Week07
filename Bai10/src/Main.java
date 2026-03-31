import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

class InvalidConfigException extends Exception{
    private String messange;
    public InvalidConfigException(String message){
        super(message);
    }
}
public class Main{
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);

        String inputfile = inp.nextLine();

        Map<String, String> map = new HashMap<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(inputfile))){
            String line;
            while((line = reader.readLine()) != null){
                String[] word = line.split("=");
                map.put(word[0], word[1]);
            }

            if (!map.containsKey("username"))
                throw new InvalidConfigException("Thiếu username");
            if (!map.containsKey("timeout"))
                throw new InvalidConfigException("Thiếu timeout");

            
            int timeout = Integer.parseInt(map.get("timeout"));
            if (timeout <= 0)
                throw new InvalidConfigException("Gía trị timeout phải lớn hơn 0");

            if (map.containsKey("maxConnections")){
                int maxConnections = Integer.parseInt(map.get("maxConnections"));
                if (maxConnections < 1)
                    throw new InvalidConfigException("Giá trị maxConection phải lớn hơn hoặc bằng 1");
            }

            System.out.println("Config loaded successfully.");
        } catch (FileNotFoundException e) {
            System.out.println("Config file not found");
        } catch (IOException e){
            System.out.println("IOE error. " + e.getStackTrace());
        } catch (NumberFormatException e){
            System.out.println("Invalid number format");
        } catch (InvalidConfigException e){
            System.out.println("Invalid config: " + e.getMessage());
        } finally{
            inp.close();
            System.out.println("Program finished");
        }
    }
}