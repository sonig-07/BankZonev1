# # BankingZone - Core Java (v1)

A console-based banking app built purely in Core Java to
practice and demonstrate: OOP, interfaces, custom exceptions, collections,
streams, enums, Optional, java.time, and file handling.

## How to run

Requires JDK 17+ (uses `switch` expressions and `.toList()`).

```bash
cd BankingZonev1
javac -d bin $(find src -name "*.java")
java -cp bin com.banking.Main
```

On Windows (no `find`), from inside `src`:
```bash
javac -d ..\bin com\banking\*.java com\banking\model\*.java com\banking\service\*.java com\banking\exception\*.java com\banking\util\*.java
java -cp ..\bin com.banking.Main
```

## To try:
1. Open a couple of accounts (Savings and Current)
2. Deposit / withdraw / transfer between them
3. Try withdrawing more than the balance -> triggers `InsufficientBalanceException`
4. Try depositing a negative number -> triggers `InvalidAmountException`
5. Option 8 — view interest for all accounts. Notice the loop treats every
   account identically as `Account`, but Savings and Current return
   different values. That's polymorphism, not an if/else you wrote.
6. Option 9 — export transactions to CSV, then open `data/transactions.csv`
7. Option 10 — demo the `PaymentService` interface with two implementations
