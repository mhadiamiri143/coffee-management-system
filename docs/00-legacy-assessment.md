# Assessment of the Original Project

Measured/inspected facts about the project as received (tag `legacy-original`).

## Structure
- Eclipse Dynamic Web Project, Tomcat 6, Java 1.5/1.8 settings, Apache Axis 1.4 (2006).
- No Maven/Gradle build, no tests, no SQL scripts.
- Server: 4 classes (`Inventory`, `OrderCoffee`, `CustomerRegister`, `CashonDelivery`),
  each opening its own JDBC connection to MySQL.
- Client: 8 JSP pages + about 16 generated Axis stub files.
- Two near-duplicate source trees (`src/main` and `Coffee Management/src/main`); 4 of 8 files differ.

## Verified
- The generated client sources compile on JDK 21 (`javac`, 20 class files produced).
- The server and JSP pages were **not** run (no Tomcat, no MySQL, no schema script).

## Problems found by code inspection
| # | Problem | Why it matters |
|---|---|---|
| 1 | Database user `root` with empty password hard-coded in 4 classes | Credential exposure |
| 2 | Order placement = 3 separate DB writes on separate connections, no transaction | Inconsistent data if a step fails |
| 3 | Stock check and order are separate SOAP calls | Overselling under concurrency |
| 4 | `catch (Exception) { println }` everywhere | JSP shows "Success" even on failure |
| 5 | No authentication, authorisation or input validation | Anyone can delete stock; `parseInt` crashes |
| 6 | Merge-conflict markers committed in `Usecases.txt` | Repository hygiene |
| 7 | Compiled classes, IDE files and `.bak` files committed | Repository hygiene |
| 8 | Database name contains a space (`coffee management`); old MySQL driver class | Fragile configuration |
| 9 | Axis admin password `admin` in `server-config.wsdd` | Credential exposure |

## Inferred database schema (no script existed)
`coffee_beans(ID, Bean_Type, Bean_Price_small_cup, Bean_Price_medium_cup, Bean_Price_large_cup, Quantity)`,
`cup_type(ID, Cup_Size)`, `order_coffee(Cup_ID, Bean_ID, Quantity, Customer_Name, Customer_Email, Customer_Address)`,
`delivery(Order_ID, Status)`, `customer(Name, Email, Address)`.
