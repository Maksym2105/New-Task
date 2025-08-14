import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public class FactorialCalculator {
    private final BlockingQueue<Integer> inputQueue;
    private final BlockingQueue<FactorialResult> outputQueue;
    private final ExecutorService calculationPool;
    private final int calculationThreads;
    private final AtomicInteger processedCount;
    private final long startTime;
    
    public FactorialCalculator(int calculationThreads) {
        this.calculationThreads = calculationThreads;
        this.inputQueue = new LinkedBlockingQueue<>();
        this.outputQueue = new LinkedBlockingQueue<>();
        this.calculationPool = Executors.newFixedThreadPool(calculationThreads);
        this.processedCount = new AtomicInteger(0);
        this.startTime = System.currentTimeMillis();
    }
    
    public void start() {
        // Start reader thread
        Thread readerThread = new Thread(new FileReader(inputQueue));
        readerThread.start();
        
        // Start calculation threads
        for (int i = 0; i < calculationThreads; i++) {
            calculationPool.submit(new FactorialWorker(inputQueue, outputQueue, processedCount, startTime));
        }
        
        // Start writer thread
        Thread writerThread = new Thread(new FileWriter(outputQueue));
        writerThread.start();
        
        try {
            // Wait for reader to finish
            readerThread.join();
            System.out.println("Reader finished, waiting for calculations to complete...");
            
            // Wait for calculation pool to finish
            calculationPool.shutdown();
            calculationPool.awaitTermination(30, TimeUnit.SECONDS);
            System.out.println("Calculation pool finished");
            
            // Signal end of input to writer
            outputQueue.put(new FactorialResult(-1, -1));
            System.out.println("Sent end signal to writer");
            
            // Wait for writer to finish
            writerThread.join();
            System.out.println("Writer finished");
            
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Calculation interrupted: " + e.getMessage());
        }
        
        System.out.println("Factorial calculation completed!");
    }
    
    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Usage: java FactorialCalculator <number_of_calculation_threads>");
            System.out.println("Example: java FactorialCalculator 4");
            return;
        }
        
        try {
            int threads = Integer.parseInt(args[0]);
            if (threads <= 0) {
                System.err.println("Number of threads must be positive");
                return;
            }
            
            System.out.println("Starting factorial calculator with " + threads + " calculation threads...");
            FactorialCalculator calculator = new FactorialCalculator(threads);
            calculator.start();
            
        } catch (NumberFormatException e) {
            System.err.println("Invalid number format: " + args[0]);
        }
    }
}
