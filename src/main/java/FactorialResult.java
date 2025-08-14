public class FactorialResult {
    private final int inputNumber;
    private final long factorial;
    private final int lineNumber;
    
    public FactorialResult(int inputNumber, long factorial) {
        this.inputNumber = inputNumber;
        this.factorial = factorial;
        this.lineNumber = -1; // Default for backward compatibility
    }
    
    public FactorialResult(int inputNumber, long factorial, int lineNumber) {
        this.inputNumber = inputNumber;
        this.factorial = factorial;
        this.lineNumber = lineNumber;
    }
    
    public int getInputNumber() {
        return inputNumber;
    }
    
    public long getFactorial() {
        return factorial;
    }
    
    public int getLineNumber() {
        return lineNumber;
    }
    
    @Override
    public String toString() {
        return inputNumber + " = " + factorial;
    }
}
