import java.io.FileReader;
import java.io.IOException;

public class readiPStream{
    public static void main(String[] args) {

        try {
            
            FileReader r = new FileReader("ipstream.txt");

            int character;

           
            while ((character = r.read()) != -1) {
                System.out.print((char) character);
            }

            
            r.close();

        } catch (IOException e) {
            System.out.println("An error occurred not  reading the file");
            e.printStackTrace();
        }
    }
}
