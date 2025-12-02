# 🚀 Setup and Installation Guide

## My Bank Desktop Application - Complete Setup Instructions for Windows

---

## TABLE OF CONTENTS

1. Prerequisites
2. Download and Install Java JDK
3. Download JavaFX SDK
4. Download SQLite JDBC Driver
5. Setting Up the Project
6. Compiling the Project
7. Running the Application
8. Troubleshooting
9. Alternative: Running with IDE (IntelliJ IDEA)
10. Alternative: Running with IDE (Eclipse)
11. Alternative: Running with IDE (NetBeans)

---

## 1. PREREQUISITES

Before setting up the My Bank application, ensure you have:

- Windows 10 or Windows 11
- Administrator access to install software
- Internet connection to download required components
- At least 500 MB free disk space

---

## 2. DOWNLOAD AND INSTALL JAVA JDK

### Step 1: Download Java JDK 17 or Higher

1. Visit the Oracle Java download page:
   ```
   https://www.oracle.com/java/technologies/downloads/
   ```

2. Or download OpenJDK from:
   ```
   https://adoptium.net/
   ```

3. Download **JDK 17** or higher for Windows (x64 Installer)

### Step 2: Install Java JDK

1. Run the downloaded `.exe` installer
2. Follow the installation wizard (use default settings)
3. Note the installation path (usually `C:\Program Files\Java\jdk-17`)

### Step 3: Set JAVA_HOME Environment Variable

1. Press `Win + X` and select "System"
2. Click "Advanced system settings"
3. Click "Environment Variables"
4. Under "System variables", click "New"
5. Set:
   - Variable name: `JAVA_HOME`
   - Variable value: `C:\Program Files\Java\jdk-17` (your JDK path)
6. Click OK

### Step 4: Update PATH Variable

1. In "System variables", find and select "Path"
2. Click "Edit"
3. Click "New"
4. Add: `%JAVA_HOME%\bin`
5. Click OK on all windows

### Step 5: Verify Installation

Open PowerShell and run:
```powershell
java -version
```

You should see output like:
```
java version "17.0.x"
```

---

## 3. DOWNLOAD JAVAFX SDK

### Step 1: Download JavaFX

1. Visit JavaFX download page:
   ```
   https://gluonhq.com/products/javafx/
   ```

2. Download **JavaFX Windows SDK** (version 17 or higher)

### Step 2: Extract JavaFX

1. Extract the downloaded ZIP file
2. Place it in a permanent location, for example:
   ```
   C:\javafx-sdk-17
   ```

3. Note the path to the `lib` folder:
   ```
   C:\javafx-sdk-17\lib
   ```

---

## 4. DOWNLOAD SQLITE JDBC DRIVER

### Step 1: Download SQLite JDBC

1. Visit the SQLite JDBC page:
   ```
   https://github.com/xerial/sqlite-jdbc/releases
   ```

2. Download the latest `sqlite-jdbc-X.X.X.X.jar` file

### Step 2: Place the JAR File

1. Create a `lib` folder in your MyBank project:
   ```
   MyBank\lib\
   ```

2. Copy the downloaded `sqlite-jdbc-X.X.X.X.jar` to this folder

---

## 5. SETTING UP THE PROJECT

### Project Structure

Ensure your project has this structure:

```
MyBank/
├── src/
│   └── com/
│       └── mybank/
│           ├── Main.java
│           ├── controllers/
│           │   ├── DashboardController.java
│           │   ├── CreateAccountController.java
│           │   ├── DepositController.java
│           │   ├── WithdrawController.java
│           │   ├── TransferController.java
│           │   ├── CheckBalanceController.java
│           │   └── TransactionHistoryController.java
│           └── database/
│               └── DatabaseHelper.java
├── resources/
│   ├── views/
│   │   ├── Dashboard.fxml
│   │   ├── CreateAccount.fxml
│   │   ├── Deposit.fxml
│   │   ├── Withdraw.fxml
│   │   ├── Transfer.fxml
│   │   ├── CheckBalance.fxml
│   │   └── TransactionHistory.fxml
│   └── css/
│       └── style.css
├── lib/
│   └── sqlite-jdbc-X.X.X.X.jar
├── database/
└── documentation/
```

---

## 6. COMPILING THE PROJECT

### Step 1: Open PowerShell

1. Press `Win + X` and select "Windows PowerShell" or "Terminal"
2. Navigate to your MyBank project folder:
   ```powershell
   cd C:\Users\USER\Desktop\desktop\MyBank
   ```

### Step 2: Compile Java Files

Run this command (replace paths with your actual JavaFX and SQLite JDBC paths):

```powershell
javac --module-path "C:\javafx-sdk-17\lib" --add-modules javafx.controls,javafx.fxml -cp "lib\sqlite-jdbc-3.45.0.0.jar" -d out src\com\mybank\*.java src\com\mybank\controllers\*.java src\com\mybank\database\*.java
```

**Explanation:**
- `--module-path`: Points to JavaFX lib folder
- `--add-modules`: Includes JavaFX modules needed
- `-cp`: Includes SQLite JDBC driver
- `-d out`: Output compiled files to `out` folder
- Last part: Source files to compile

### Step 3: Copy Resources

Copy FXML and CSS files to the output folder:

```powershell
# Create resources directory in out folder
New-Item -Path "out\resources" -ItemType Directory -Force
New-Item -Path "out\resources\views" -ItemType Directory -Force
New-Item -Path "out\resources\css" -ItemType Directory -Force

# Copy resources
Copy-Item -Path "resources\views\*" -Destination "out\resources\views\" -Recurse
Copy-Item -Path "resources\css\*" -Destination "out\resources\css\" -Recurse
```

---

## 7. RUNNING THE APPLICATION

### Method 1: Using Command Line

Navigate to the MyBank folder and run:

```powershell
java --module-path "C:\javafx-sdk-17\lib" --add-modules javafx.controls,javafx.fxml -cp "out;lib\sqlite-jdbc-3.45.0.0.jar" com.mybank.Main
```

### Method 2: Create a Batch File (Easier)

Create a file named `run.bat` in the MyBank folder with this content:

```batch
@echo off
echo Starting My Bank Application...
java --module-path "C:\javafx-sdk-17\lib" --add-modules javafx.controls,javafx.fxml -cp "out;lib\sqlite-jdbc-3.45.0.0.jar" com.mybank.Main
pause
```

**Update the JavaFX path to match your installation!**

Then simply double-click `run.bat` to start the application.

### Method 3: Create a PowerShell Script

Create a file named `run.ps1` with this content:

```powershell
Write-Host "Starting My Bank Application..." -ForegroundColor Green
java --module-path "C:\javafx-sdk-17\lib" --add-modules javafx.controls,javafx.fxml -cp "out;lib\sqlite-jdbc-3.45.0.0.jar" com.mybank.Main
Read-Host "Press Enter to exit"
```

Run it with:
```powershell
.\run.ps1
```

---

## 8. TROUBLESHOOTING

### Problem: "javac is not recognized"

**Solution:**
- Java JDK is not installed or not in PATH
- Follow Section 2 to install Java and set PATH

### Problem: "Error: JavaFX runtime components are missing"

**Solution:**
- JavaFX SDK not properly configured
- Check the `--module-path` points to correct JavaFX lib folder
- Ensure `--add-modules` includes required modules

### Problem: "ClassNotFoundException: org.sqlite.JDBC"

**Solution:**
- SQLite JDBC driver not in classpath
- Verify `sqlite-jdbc-X.X.X.X.jar` is in the `lib` folder
- Check `-cp` parameter includes the correct JAR file name

### Problem: "Cannot find FXML files"

**Solution:**
- Resources not copied to output folder
- Run the resource copy commands from Section 6, Step 3
- Ensure resources are in `out\resources\` folder

### Problem: Database errors

**Solution:**
- Ensure `database` folder exists in project root
- Application will create `mybank.db` automatically
- Check write permissions for the database folder

---

## 9. RUNNING WITH INTELLIJ IDEA

### Step 1: Open Project

1. Launch IntelliJ IDEA
2. Click "Open"
3. Select the MyBank folder
4. Click OK

### Step 2: Configure Project SDK

1. Go to `File` → `Project Structure`
2. Under "Project", set Project SDK to JDK 17
3. Click Apply

### Step 3: Add JavaFX Library

1. In `Project Structure`, go to "Libraries"
2. Click `+` (Add)
3. Select "Java"
4. Navigate to `C:\javafx-sdk-17\lib`
5. Select all JAR files
6. Click OK

### Step 4: Add SQLite JDBC

1. Still in "Libraries"
2. Click `+` again
3. Navigate to your `MyBank\lib` folder
4. Select `sqlite-jdbc-X.X.X.X.jar`
5. Click OK, then Apply

### Step 5: Mark Directories

1. Right-click on `src` folder → "Mark Directory as" → "Sources Root"
2. Right-click on `resources` folder → "Mark Directory as" → "Resources Root"

### Step 6: Configure Run Configuration

1. Go to `Run` → `Edit Configurations`
2. Click `+` → "Application"
3. Name: "My Bank"
4. Main class: `com.mybank.Main`
5. VM options:
   ```
   --module-path "C:\javafx-sdk-17\lib" --add-modules javafx.controls,javafx.fxml
   ```
6. Click Apply and OK

### Step 7: Run the Application

Click the green Run button or press `Shift + F10`

---

## 10. RUNNING WITH ECLIPSE

### Step 1: Install e(fx)clipse Plugin

1. Open Eclipse
2. Go to `Help` → `Eclipse Marketplace`
3. Search for "e(fx)clipse"
4. Install the plugin
5. Restart Eclipse

### Step 2: Import Project

1. `File` → `New` → `Java Project`
2. Project name: "MyBank"
3. Uncheck "Use default location"
4. Browse to your MyBank folder
5. Click Finish

### Step 3: Add JavaFX Library

1. Right-click project → `Build Path` → `Configure Build Path`
2. Go to "Libraries" tab
3. Click "Add External JARs"
4. Navigate to `C:\javafx-sdk-17\lib`
5. Select all JAR files
6. Click Open

### Step 4: Add SQLite JDBC

1. Still in Build Path
2. Click "Add External JARs" again
3. Select `sqlite-jdbc-X.X.X.X.jar` from `MyBank\lib`
4. Click OK

### Step 5: Configure Run Configuration

1. Right-click `Main.java` → `Run As` → `Run Configurations`
2. Double-click "Java Application"
3. Name: "My Bank"
4. Main class: `com.mybank.Main`
5. Go to "Arguments" tab
6. VM arguments:
   ```
   --module-path "C:\javafx-sdk-17\lib" --add-modules javafx.controls,javafx.fxml
   ```
7. Click Apply

### Step 6: Run the Application

Click Run button

---

## 11. RUNNING WITH NETBEANS

### Step 1: Create Project from Existing Sources

1. Open NetBeans
2. `File` → `New Project`
3. Choose "Java" → "Java Project with Existing Sources"
4. Click Next
5. Browse to MyBank folder
6. Click Finish

### Step 2: Add Libraries

1. Right-click project → `Properties`
2. Go to "Libraries"
3. Click "Add JAR/Folder"
4. Add all JARs from `C:\javafx-sdk-17\lib`
5. Add `sqlite-jdbc-X.X.X.X.jar` from `MyBank\lib`
6. Click OK

### Step 3: Set VM Options

1. Right-click project → `Properties`
2. Go to "Run"
3. VM Options:
   ```
   --module-path "C:\javafx-sdk-17\lib" --add-modules javafx.controls,javafx.fxml
   ```
4. Main Class: `com.mybank.Main`
5. Click OK

### Step 4: Run the Application

Press `F6` or click Run button

---

## 12. QUICK START CHECKLIST

- [ ] Java JDK 17+ installed
- [ ] JAVA_HOME environment variable set
- [ ] JavaFX SDK downloaded and extracted
- [ ] SQLite JDBC driver downloaded
- [ ] Project structure is correct
- [ ] All source files are in place
- [ ] Resources (FXML, CSS) are in resources folder
- [ ] Compiled project with correct paths
- [ ] Copied resources to output folder
- [ ] Created run script with correct paths
- [ ] Application launches successfully

---

## 13. ADDITIONAL NOTES

### Database Location

The SQLite database file `mybank.db` will be created automatically in the `database` folder when you first run the application.

### First Run

On first run, you'll see console messages:
```
Database initialized successfully!
Tables created successfully!
Application started successfully!
```

### Testing the Application

1. Create a test account (Account Number: 1001, Owner: John Doe, Initial Deposit: 1000)
2. Create another account (Account Number: 1002, Owner: Jane Smith, Initial Deposit: 500)
3. Test deposit (Add $200 to account 1001)
4. Test withdrawal (Withdraw $100 from account 1001)
5. Test transfer (Transfer $150 from account 1001 to account 1002)
6. Check balances
7. View transaction history

---

## 14. GETTING HELP

If you encounter issues:

1. Check the Troubleshooting section (Section 8)
2. Verify all paths in your commands match your actual installation
3. Ensure all required files are present
4. Check console output for error messages
5. Verify Java and JavaFX versions are compatible

---

## 15. SYSTEM INFORMATION

**Developed with:**
- Java JDK 17
- JavaFX SDK 17
- SQLite JDBC 3.45.0.0

**Compatible with:**
- Windows 10/11
- macOS 10.14+
- Linux (Ubuntu 18.04+)

---

**Document Version:** 1.0  
**Last Updated:** December 1, 2025

🎉 **Enjoy using My Bank!**
