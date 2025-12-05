# Banking System

This project is a simple banking system implemented in Java, featuring a graphical user interface (GUI) for managing customer accounts and transactions. The system supports different types of accounts, including Savings, Investment, and Cheque accounts.

## Project Structure

```
banking-system
├── pom.xml
├── .gitignore
├── README.md
├── src
│   ├── main
│   │   ├── java
│   │   │   └── com
│   │   │       └── example
│   │   │           └── banking
│   │   │               ├── Account.java
│   │   │               ├── SavingsAccount.java
│   │   │               ├── InvestmentAccount.java
│   │   │               ├── ChequeAccount.java
│   │   │               ├── Customer.java
│   │   │               ├── BankingSystemGUI.java
│   │   │               └── Main.java
│   │   └── resources
│   └── test
│       └── java
│           └── com
│               └── example
│                   └── banking
│                       └── BankingSystemTest.java
```

## Setup Instructions

1. **Clone the Repository**
   ```
   git clone <repository-url>
   cd banking-system
   ```

2. **Build the Project**
   Ensure you have Maven installed. Run the following command to build the project:
   ```
   mvn clean install
   ```

3. **Run the Application**
   After building, you can run the application using:
   ```
   mvn exec:java -Dexec.mainClass="com.example.banking.Main"
   ```

## Usage

- Create a new customer by filling in the customer information fields.
- Add accounts of different types (Savings, Investment, Cheque) for the customer.
- Perform operations such as deposits, withdrawals, and interest calculations on the accounts.
- Check account balances and view transaction history.

## Testing

Unit tests are provided in the `src/test/java/com/example/banking/BankingSystemTest.java` file to ensure the functionality of the banking system. You can run the tests using:
```
mvn test
```

## Contributing

Contributions are welcome! Please feel free to submit a pull request or open an issue for any enhancements or bug fixes.

## License

This project is licensed under the MIT License. See the LICENSE file for more details.