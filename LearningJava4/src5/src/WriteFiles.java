// thanks to BroCode on yt for the tutorials

import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;

public class WriteFiles {
    public static void main(String[] args)
    {
        try(FileWriter writer = new FileWriter("test.txt"))
        {
            writer.write("I like pizza");
            System.out.println("The file has been written.");
        }
        catch (FileNotFoundException e)
        {
            System.out.println("Could not locate file location");
        }
        catch (IOException e)
        {
            System.out.println("Could not write file");
        }
    }
}

// How to write a file using Java (4 popular options)

// FileWriter = Good for small or medium-sized text files
// BufferedWriter = Better performance for large amounts of text
// PrintWriter = Best for structured data, like reports or logs
// FileOutputStream = Best for binary files (e.g., images, audio files)
