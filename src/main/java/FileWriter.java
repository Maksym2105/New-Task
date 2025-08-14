import java.io.*;
import java.util.concurrent.BlockingQueue;

public class FileWriter implements Runnable {
    private final BlockingQueue<FactorialResult> outputQueue;
    private static final String OUTPUT_FILE = "output.txt";
    
    public FileWriter(BlockingQueue<FactorialResult> outputQueue) {
        this.outputQueue = outputQueue;
    }
    
    @Override
    public void run() {
        try (PrintWriter writer = new PrintWriter(new java.io.FileWriter(OUTPUT_FILE))) {
            while (!Thread.currentThread().isInterrupted()) {
                FactorialResult result = outputQueue.take();
                
                // Check for end marker
                if (result.getInputNumber() == -1) {
                    break;
                }
                
                // Write result immediately
                writer.println(result.toString());
                writer.flush();
                System.out.println("Wrote result: " + result.toString());
            }
            
            System.out.println("Finished writing output file");
            
        } catch (IOException e) {
            System.err.println("Error writing output file: " + e.getMessage());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("FileWriter interrupted: " + e.getMessage());
        }
    }
}
