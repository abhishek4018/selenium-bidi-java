#!/bin/bash

# Selenium BiDi Java Project - Test Runner Script
# This script helps you run tests with various options

echo "🚀 Selenium BiDi Java Project - Test Runner"
echo "=========================================="
echo ""

# Default values
BROWSER="chrome"
HEADLESS="false"
TEST_CLASS=""
TEST_METHOD=""
GROUPS=""
PARALLEL="false"
THREAD_COUNT="1"

# Parse command line arguments
while [[ $# -gt 0 ]]; do
    case $1 in
        --browser)
            BROWSER="$2"
            shift 2
            ;;
        --headless)
            HEADLESS="true"
            shift
            ;;
        --test-class)
            TEST_CLASS="$2"
            shift 2
            ;;
        --test-method)
            TEST_METHOD="$2"
            shift 2
            ;;
        --groups)
            GROUPS="$2"
            shift 2
            ;;
        --parallel)
            PARALLEL="true"
            THREAD_COUNT="$2"
            shift 2
            ;;
        --help)
            echo "Usage: $0 [OPTIONS]"
            echo ""
            echo "Options:"
            echo "  --browser BROWSER     Browser to use (chrome, firefox, edge) [default: chrome]"
            echo "  --headless           Run in headless mode"
            echo "  --test-class CLASS   Run specific test class"
            echo "  --test-method METHOD Run specific test method"
            echo "  --groups GROUPS      Run tests with specific groups"
            echo "  --parallel THREADS   Run tests in parallel with specified thread count"
            echo "  --help               Show this help message"
            echo ""
            echo "Examples:"
            echo "  $0                                    # Run all tests with Chrome"
            echo "  $0 --browser firefox                  # Run all tests with Firefox"
            echo "  $0 --headless                        # Run all tests in headless mode"
            echo "  $0 --test-class MinimalTest           # Run only MinimalTest class"
            echo "  $0 --groups smoke                     # Run only smoke tests"
            echo "  $0 --parallel 4                       # Run tests in parallel with 4 threads"
            exit 0
            ;;
        *)
            echo "Unknown option: $1"
            echo "Use --help for usage information"
            exit 1
            ;;
    esac
done

# Build Maven command
MAVEN_CMD="mvn test"

# Add browser profile
if [[ "$BROWSER" != "chrome" ]]; then
    MAVEN_CMD="$MAVEN_CMD -P$BROWSER"
fi

# Add headless mode
if [[ "$HEADLESS" == "true" ]]; then
    MAVEN_CMD="$MAVEN_CMD -Pheadless"
fi

# Add specific test class
if [[ -n "$TEST_CLASS" ]]; then
    MAVEN_CMD="$MAVEN_CMD -Dtest=$TEST_CLASS"
fi

# Add specific test method
if [[ -n "$TEST_METHOD" ]]; then
    if [[ -n "$TEST_CLASS" ]]; then
        MAVEN_CMD="$MAVEN_CMD#$TEST_METHOD"
    else
        MAVEN_CMD="$MAVEN_CMD -Dtest=*#$TEST_METHOD"
    fi
fi

# Add groups
if [[ -n "$GROUPS" ]]; then
    MAVEN_CMD="$MAVEN_CMD -Dgroups=$GROUPS"
fi

# Add parallel execution
if [[ "$PARALLEL" == "true" ]]; then
    MAVEN_CMD="$MAVEN_CMD -Dparallel=methods -DthreadCount=$THREAD_COUNT"
fi

echo "Configuration:"
echo "  Browser: $BROWSER"
echo "  Headless: $HEADLESS"
echo "  Test Class: ${TEST_CLASS:-'All'}"
echo "  Test Method: ${TEST_METHOD:-'All'}"
echo "  Groups: ${GROUPS:-'All'}"
echo "  Parallel: $PARALLEL"
if [[ "$PARALLEL" == "true" ]]; then
    echo "  Thread Count: $THREAD_COUNT"
fi
echo ""

echo "Running command: $MAVEN_CMD"
echo ""

# Execute Maven command
eval $MAVEN_CMD

# Check exit code
if [[ $? -eq 0 ]]; then
    echo ""
    echo "✅ Tests completed successfully!"
    echo ""
    echo "📊 Reports generated in:"
    echo "  - TestNG Reports: target/surefire-reports/"
    echo "  - Logs: target/logs/"
    echo "  - Screenshots: target/screenshots/"
else
    echo ""
    echo "❌ Tests failed!"
    echo ""
    echo "📋 Check the following for details:"
    echo "  - Console output above"
    echo "  - TestNG Reports: target/surefire-reports/"
    echo "  - Logs: target/logs/"
fi
