# Multi-Threaded Factorial Calculator

This is a console-based, multi-threaded program that calculates factorials for numbers from an input file.

## Features

- **1 Reader Thread**: Reads numbers from `input.txt`
- **N Calculation Threads**: Calculate factorials (configurable via command line argument)
- **1 Writer Thread**: Writes results to `output.txt` in the order they appear in the input file
- **Rate Limiting**: Maximum 100 factorial calculations per second across all threads
- **Thread Safety**: Uses blocking queues and concurrent data structures

## Requirements

- Java 8 or higher
- Gradle (included in the project)

## How to Run

### Option 1: Using Gradle
```bash
# Build the project
./gradlew build

# Run with 4 calculation threads
./gradlew run --args="4"

# Run with 8 calculation threads
./gradlew run --args="8"
```

### Option 2: Using Java directly
```bash
# Compile
javac src/main/java/*.java

# Run with 4 calculation threads
java -cp src/main/java FactorialCalculator 4

# Run with 8 calculation threads
java -cp src/main/java FactorialCalculator 8
```

## Command Line Arguments

- **Number of calculation threads**: Positive integer specifying how many threads will calculate factorials

## Input/Output

- **Input**: `input.txt` - Contains numbers (one per line)
- **Output**: `output.txt` - Contains results in format: `number = factorial`

## Example Output
```
1 = 1
4 = 24
6 = 720
10 = 3628800
5 = 120
3 = 6
7 = 5040
2 = 2
8 = 40320
9 = 362880
```

## Architecture

1. **FileReader**: Reads numbers from input.txt and puts them in a blocking queue
2. **FactorialWorker(s)**: Take numbers from the input queue, calculate factorials, and put results in the output queue
3. **FileWriter**: Takes results from the output queue and writes them to output.txt in order
4. **Rate Limiting**: Ensures no more than 100 calculations per second across all threads

## Performance Notes

- The rate limiting applies to the entire system, not per thread
- With N threads, each thread can process approximately 100/N numbers per second
- Results are written in the same order as they appear in the input file
