# Invoice Generation System

A Java-based application that processes order data from a text file, validates records, calculates totals with accurate business logic (discounts, aggregating), and generates a formatted invoice summary report.

## Features
- **Data Parsing**: Reads pipe-delimited order records.
- **Validation**: Skips and logs malformed records (invalid numbers, dates, missing fields) to an error log.
- **Business Logic**: 
  - Groups orders by customer.
  - Applies a 10% discount for line items exceeding $500.
  - Calculates Gross and Net totals.
- **Reporting**: Generates a clean, tabular text report with a Grand Total.
- **Robustness**: Handles missing input files gracefully with clear error messages.

## Prerequisites
- Java Development Kit (JDK) 8 or higher.

## Directory Structure
```
.
├── src/main/java       # Source code
├── data/               # Input and Output data
│   ├── input.txt       # Input order data
│   ├── output.txt      # Generated report
│   └── errors.txt      # Error log for malformed records
└── README.md
```

## How to Run

### 1. Prepare Data
Ensure your input file is located at `data/input.txt`.
The format for each line is:
`OrderID|CustomerName|ProductName|Quantity|UnitPrice|OrderDate`

Example:
```text
ORD001|John Smith|Laptop|2|999.99|2024-03-15
```

### 2. Run the Application
Open the project in your IDE (VS Code, IntelliJ, Eclipse) and run the `main` method in:
`src/main/java/com/invoice/Main.java`

Alternatively, you can run it via your IDE's "Run" button or context menu.

### 3. Check Results
- **Success**: The invoice summary will be generated at `data/output.txt`.
- **Errors**: Any malformed lines found during processing will be logged to `data/errors.txt`.
- **Missing File**: If `input.txt` is missing, the application will exit with a critical error message.
