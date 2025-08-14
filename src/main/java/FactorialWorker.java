import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

public class FactorialWorker implements Runnable {
    private final BlockingQueue<Integer> inputQueue;
    private final BlockingQueue<FactorialResult> outputQueue;
    private final AtomicInteger processedCount;
    private final long startTime;
    private static final int MAX_NUMBERS_PER_SECOND = 100;
    
    public FactorialWorker(BlockingQueue<Integer> inputQueue, 
                          BlockingQueue<FactorialResult> outputQueue,
                          AtomicInteger processedCount, 
                          long startTime) {
        this.inputQueue = inputQueue;
        this.outputQueue = outputQueue;
        this.processedCount = processedCount;
        this.startTime = startTime;
    }
    
    @Override
    public void run() {
        try {
            while (!Thread.currentThread().isInterrupted()) {
                Integer number = inputQueue.take();
                
                // Check for end marker
                if (number == -1) {
                    // Put the marker back for other workers and break
                    inputQueue.put(-1);
                    break;
                }
                
                // Calculate factorial
                long factorial = calculateFactorial(number);
                
                // Apply delay constraint: max 100 numbers per second across all threads
                applyDelay();
                
                // Create result and put in output queue
                FactorialResult result = new FactorialResult(number, factorial);
                outputQueue.put(result);
                
                int count = processedCount.incrementAndGet();
                System.out.println("Worker " + Thread.currentThread().getId() + 
                                 " calculated factorial for " + number + 
                                 " = " + factorial + " (total processed: " + count + ")");
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("FactorialWorker interrupted: " + e.getMessage());
        }
    }
    
    private long calculateFactorial(int n) {
        if (n <= 1) return 1;
        
        long result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
            // Check for overflow
            if (result < 0) {
                throw new ArithmeticException("Factorial overflow for number: " + n);
            }
        }
        return result;
    }
    
    private void applyDelay() throws InterruptedException {
        // Calculate how much time should have passed for the current count
        // to maintain max 100 numbers per second across all threads
        int currentCount = processedCount.get();
        long expectedTime = (currentCount * 1000L) / MAX_NUMBERS_PER_SECOND;
        long actualTime = System.currentTimeMillis() - startTime;
        
        if (actualTime < expectedTime) {
            long sleepTime = expectedTime - actualTime;
            Thread.sleep(sleepTime);
        }
    }
}
