#!/bin/bash

echo "Testing Multi-Threaded Factorial Calculator"
echo "=========================================="

# Clean previous output
rm -f output.txt

echo "Running with 4 calculation threads..."
./gradlew run --args="4" > test_output.log 2>&1

if [ $? -eq 0 ]; then
    echo "✓ Program completed successfully"
    
    # Check if output file was created and has content
    if [ -f output.txt ] && [ -s output.txt ]; then
        echo "✓ Output file created successfully"
        echo "✓ Output file contains results"
        
        # Show first 10 results
        echo ""
        echo "First 10 results:"
        head -10 output.txt
        
        # Show last 10 results
        echo ""
        echo "Last 10 results:"
        tail -10 output.txt
        
        # Count total results
        total_results=$(wc -l < output.txt)
        echo ""
        echo "Total results: $total_results"
        
    else
        echo "✗ Output file is missing or empty"
        exit 1
    fi
    
else
    echo "✗ Program failed to complete"
    echo "Last 20 lines of output:"
    tail -20 test_output.log
    exit 1
fi

echo ""
echo "Test completed successfully!"
