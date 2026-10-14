// 16. File Handling - File me text likhna aur padhna
import java.io.*;

public class P16_FileHandling {
    public static void main(String[] args) throws IOException {
        String fileName = "sample.txt";

        // File me likhna
        FileWriter writer = new FileWriter(fileName);
        writer.write("Hello from Java File Handling!");
        writer.close();

        // File se padhna
        BufferedReader reader = new BufferedReader(new FileReader(fileName));
        String line = reader.readLine();
        reader.close();

        System.out.println("File Content: " + line);
    }
}
