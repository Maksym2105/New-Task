import java.io.*;
import java.util.concurrent.BlockingQueue;

public class FileReader implements Runnable {
    private final BlockingQueue<Integer> inputQueue;
    private static final String INPUT_FILE = "input.txt";
    
    public FileReader(BlockingQueue<Integer> inputQueue) {
        this.inputQueue = inputQueue;
    }
    
    @Override
    public void run() {
        try (BufferedReader reader = new BufferedReader(new java.io.FileReader(INPUT_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty()) {
                    try {
                        int number = Integer.parseInt(line);
                        if (number >= 0) {
                            inputQueue.put(number);
                            System.out.println("Read number: " + number);
                        } else {
                            System.err.println("Skipping negative number: " + number);
                        }
                    } catch (NumberFormatException e) {
                        System.err.println("Skipping invalid number: " + line);
                    }
                }
            }
            // Signal end of input by putting a special marker
            inputQueue.put(-1);
            System.out.println("Finished reading input file");
        } catch (IOException e) {
            System.err.println("Error reading input file: " + e.getMessage());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("FileReader interrupted: " + e.getMessage());
        }
    }
}
