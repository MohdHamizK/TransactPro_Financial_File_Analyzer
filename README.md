<div align="center">
  <br />
    <a href="https://www.linkedin.com/in/mohammedhamizk" target="_blank">
      <img src="https://github.com/MohdHamizK/TransactPro_Financial_File_Analyzer/blob/main/TransactPro.png" alt="Project Banner">
    </a>
  <br />
  <h3 align="center">TransactPro Financial File Analyzer.</h3>
</div>


A command-line application designed to process financial transaction data from one or more CSV files **concurrently** and generate an analytical summary.

---

## ✨ Features

- **Concurrent Processing**  
  Uses a fixed-size thread pool to read and process multiple CSV files simultaneously.

- **Robust Parsing**  
  Handles malformed lines in CSV files by printing a warning and skipping the line (prevents crashes).

- **Header Handling**  
  Automatically skips the first line of a CSV file if it contains the header `transactionid`.

- **Comprehensive Analytics**  
  Generates a detailed summary of transactions, including:
  - Deposit and withdrawal statistics  
  - Customer-specific totals  
  - Net balances  
  - Highest single transaction  

---

## 📂 File Format

The application expects each CSV file to have **four comma-separated values** per line in this order:


- `type` field must be either:
  - `"deposit"`
  - `"withdrawal"`

---

## 🚀 How to Run

1. Compile the Java files.

2. Execute the `ConcurrentTransactionProcessor` class from the command line, passing one or more CSV file paths as arguments.

### Example:

```bash

java ConcurrentTransactionProcessor file1.csv file2.csv


