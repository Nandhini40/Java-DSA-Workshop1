import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class checkedException {
    public static void main(String[] args) {
        //checked exceptions
        String fileName = "myfile.txt";
        try(FileReader reader = new FileReader(fileName);
        BufferedReader read = new BufferedReader(reader);
        ){
            String line;
            while ((line = read.readLine()) != null){
                System.out.println(line);

            }
            read.close();
        }catch (IOException e){
            System.out.println("error happend while reading");
        }
    }
    
}