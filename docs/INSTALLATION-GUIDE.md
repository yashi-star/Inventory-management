# Installation Guide - Inventory Management System

## Table of Contents
1. [System Requirements](#system-requirements)
2. [Prerequisites Installation](#prerequisites-installation)
3. [Project Setup](#project-setup)
4. [Build Instructions](#build-instructions)
5. [Running the Application](#running-the-application)
6. [Troubleshooting](#troubleshooting)
7. [Verification](#verification)

---

## System Requirements

### Minimum Requirements
```
Operating System:   Windows 10+, macOS 10.14+, or Linux (Ubuntu 18.04+)
Java Version:       Java 21 (or higher)
Memory:             512 MB RAM minimum
Disk Space:         200 MB free space
```

### Recommended Requirements
```
Operating System:   Windows 11, macOS 12+, or Linux (Ubuntu 22.04+)
Java Version:       Java 21 LTS
Memory:             2 GB RAM
Disk Space:         1 GB free space
```

---

## Prerequisites Installation

### 1. Install Java 21

#### Windows Installation

**Step 1: Download Java 21**
- Visit [oracle.com/java/technologies/downloads](https://www.oracle.com/java/technologies/downloads/)
- Download "Java 21 LTS" for Windows x64
- Accept the license agreement

**Step 2: Install Java**
- Run the downloaded `.exe` file
- Follow the installation wizard
- Default installation path: `C:\Program Files\Java\jdk-21`

**Step 3: Verify Installation**
```powershell
java -version
# Output should show: java version "21.x.x"

javac -version
# Output should show: javac 21.x.x
```

#### macOS Installation

**Using Homebrew (Recommended)**:
```bash
brew install openjdk@21
brew link openjdk@21
```

**Or Manual Installation**:
- Download from oracle.com
- Run the `.dmg` installer
- Follow installation prompts

**Verify**:
```bash
java -version
```

#### Linux Installation

**Ubuntu/Debian**:
```bash
sudo apt update
sudo apt install openjdk-21-jdk
java -version
```

**Fedora/CentOS**:
```bash
sudo dnf install java-21-openjdk-devel
java -version
```

---

### 2. Install Apache Maven

Maven is required for building the project.

#### Windows Installation

**Step 1: Download Maven**
- Visit [maven.apache.org/download.cgi](https://maven.apache.org/download.cgi)
- Download "Binary zip archive" (latest version)

**Step 2: Extract Archive**
- Extract to: `C:\tools\apache-maven-3.11.0` (or your preferred location)

**Step 3: Set Environment Variables**
```
MAVEN_HOME = C:\tools\apache-maven-3.11.0
PATH += C:\tools\apache-maven-3.11.0\bin
```

**Step 4: Verify Installation**
```powershell
mvn -version
# Output shows Maven version and Java version
```

#### macOS Installation

**Using Homebrew**:
```bash
brew install maven
mvn -version
```

**Manual Installation**:
```bash
# Download
wget https://archive.apache.org/dist/maven/maven-3/3.11.0/binaries/apache-maven-3.11.0-bin.tar.gz

# Extract
tar -xzf apache-maven-3.11.0-bin.tar.gz
sudo mv apache-maven-3.11.0 /opt/

# Set PATH in ~/.zshrc or ~/.bash_profile
export PATH=$PATH:/opt/apache-maven-3.11.0/bin

# Verify
mvn -version
```

#### Linux Installation

**Ubuntu/Debian**:
```bash
sudo apt install maven
mvn -version
```

**Alternative - Manual Installation**:
```bash
wget https://archive.apache.org/dist/maven/maven-3/3.11.0/binaries/apache-maven-3.11.0-bin.tar.gz
sudo tar -xzf apache-maven-3.11.0-bin.tar.gz -C /opt/
sudo ln -s /opt/apache-maven-3.11.0 /opt/maven
echo 'export PATH=$PATH:/opt/maven/bin' >> ~/.bashrc
source ~/.bashrc
mvn -version
```

---

### 3. Verify All Prerequisites

Run this verification command:
```powershell
# Windows
java -version; javac -version; mvn -version

# macOS/Linux
java -version && javac -version && mvn -version
```

Expected output should show:
- Java version 21.x.x
- Maven version 3.11.0
- No error messages

---

## Project Setup

### 1. Clone or Extract Project

**From GitHub**:
```powershell
git clone https://github.com/your-repo/inventory-system.git
cd inventory-system
```

**From Archive**:
```powershell
# Extract inventory-system.zip to your desired location
cd C:\path\to\inventory-system
```

### 2. Project Structure Verification

Verify the project structure:
```
inventory-system/
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/inventory/
│   │           ├── app/
│   │           ├── manager/
│   │           ├── model/
│   │           └── exception/
│   └── test/
├── pom.xml
├── README.md
└── docs/
```

### 3. Check pom.xml

The `pom.xml` file should contain:
```xml
<properties>
    <maven.compiler.source>21</maven.compiler.source>
    <maven.compiler.target>21</maven.compiler.target>
</properties>
```

---

## Build Instructions

### 1. Clean Build

Remove previous build artifacts:
```powershell
mvn clean
```

Output:
```
[INFO] Deleting C:\...\inventory-system\target
[INFO] BUILD SUCCESS
```

### 2. Compile Source Code

Compile all Java files:
```powershell
mvn compile
```

Output:
```
[INFO] Compiling 7 source files to target/classes
[INFO] BUILD SUCCESS
```

### 3. Run Tests (Optional)

Execute unit tests:
```powershell
mvn test
```

### 4. Create JAR Files

Package the application into JAR archives:
```powershell
mvn package
```

This creates:
- `target/inventory-system-1.0.0.jar` (regular JAR)
- `target/inventory-system-1.0.0-jar-with-dependencies.jar` (fat JAR with all dependencies)

Complete Build Process:
```powershell
mvn clean package
```

This runs: Clean → Compile → Test → Package → Verify

### 5. Expected Build Output

```
[INFO] Building inventory-system 1.0.0
[INFO] --------------------------------[ jar ]---------------------------------
[INFO]
[INFO] --- maven-clean-plugin:3.2.0:clean (default-clean) @ inventory-system ---
[INFO]
[INFO] --- maven-compiler-plugin:3.11.0:compile (default-compile) @ inventory-system ---
[INFO] Compiling 7 source files to C:\...\target\classes
[INFO]
[INFO] --- maven-jar-plugin:3.3.0:jar (default-jar) @ inventory-system ---
[INFO] Building jar: C:\...\target\inventory-system-1.0.0.jar
[INFO]
[INFO] --- maven-assembly-plugin:3.6.0:single (make-assembly) @ inventory-system ---
[INFO] Building jar-with-dependencies: C:\...\target\inventory-system-1.0.0-jar-with-dependencies.jar
[INFO]
[INFO] BUILD SUCCESS
```

---

## Running the Application

### Method 1: Using Maven Directly (Recommended)

Execute using Maven:
```powershell
mvn exec:java
```

Output:
```
Welcome to Inventory Management System!
╔════════════════════════════════════════╗
║   INVENTORY MANAGEMENT SYSTEM MENU    ║
╠════════════════════════════════════════╣
1. Add new item
2. Show all items
...
```

### Method 2: Using JAR File

Run the fat JAR:
```powershell
java -jar target/inventory-system-1.0.0-jar-with-dependencies.jar
```

### Method 3: Using Batch Script (Windows)

Create `run.bat`:
```batch
@echo off
cd /d %~dp0
mvn exec:java
pause
```

Run:
```powershell
.\run.bat
```

### Method 4: Using Shell Script (macOS/Linux)

Create `run.sh`:
```bash
#!/bin/bash
cd "$(dirname "$0")"
mvn exec:java
```

Make executable and run:
```bash
chmod +x run.sh
./run.sh
```

---

## Troubleshooting

### Issue 1: "javac is not recognized"

**Cause**: Java is not in PATH or not installed

**Solution**:
```powershell
# Check Java installation
java -version

# If not found, install Java 21 following Section 1

# Add Java to PATH manually (Windows):
# 1. Open "Edit the system environment variables"
# 2. Click "Environment Variables"
# 3. Add JAVA_HOME = C:\Program Files\Java\jdk-21
# 4. Add to PATH: C:\Program Files\Java\jdk-21\bin
```

---

### Issue 2: "mvn is not recognized"

**Cause**: Maven not installed or not in PATH

**Solution**:
```powershell
# Install Maven following Section 2

# Verify installation
mvn -version

# If still not recognized, add MAVEN_HOME to PATH
```

---

### Issue 3: "BUILD FAILURE: Compilation errors"

**Cause**: Java version mismatch or compilation errors

**Solution**:
```powershell
# Check Java version
java -version
# Must be 21 or higher

# Clean and rebuild
mvn clean compile -X

# Check for specific error messages
```

---

### Issue 4: "Class not found: com.inventory.app.InventoryApp"

**Cause**: Build not completed or JAR not created

**Solution**:
```powershell
# Rebuild project
mvn clean package

# Verify JAR files exist
dir target\*.jar

# Run using correct JAR
java -jar target\inventory-system-1.0.0-jar-with-dependencies.jar
```

---

### Issue 5: "OutOfMemoryError"

**Cause**: Not enough heap memory

**Solution**:
```powershell
# Increase memory allocation
java -Xmx512m -jar target\inventory-system-1.0.0-jar-with-dependencies.jar

# Or using Maven
mvn exec:java -Dexec.vmArgs="-Xmx512m"
```

---

### Issue 6: Input not being read / Application hangs

**Cause**: Console input buffering issue

**Solution**:
```powershell
# Run with explicit console
java -jar target\inventory-system-1.0.0-jar-with-dependencies.jar < input.txt

# Or use IDE (IntelliJ, Eclipse) for proper console interaction
```

---

## Verification

### Test 1: Application Startup

```powershell
mvn exec:java
```

✅ Should display main menu without errors

### Test 2: Add Item

1. Press `1` for Add Item
2. Enter: ID=1, Name="Test", Qty=10, Price=99.99, Threshold=5
3. Should show: "Item added successfully"

### Test 3: View Items

1. Press `2` for Show All Items
2. Should display item in table format

### Test 4: Update Item

1. Press `3` for Update Item
2. Enter ID=1, Name="Updated", Qty=15, Price=109.99
3. Should update item successfully

### Test 5: Search Item

1. Press `4` for Search
2. Enter "Test" or "Updated"
3. Should find and display the item

### Test 6: View Statistics

1. Press `7` for Statistics
2. Should display dashboard with 8 metrics

### Test 7: Delete Item

1. Press `5` for Delete
2. Enter ID=1
3. Confirm deletion
4. Should show "Item deleted successfully"

### Test 8: Exit

1. Press `8` for Exit
2. Application should terminate gracefully

---

## Maven Goals Reference

```powershell
mvn clean              # Remove build directory
mvn compile            # Compile source code
mvn test               # Run unit tests
mvn package            # Create JAR files
mvn install            # Install to local repository
mvn exec:java          # Run application
mvn exec:java@run      # Run with specific configuration
mvn clean package      # Clean build and package
mvn -q exec:java       # Run quietly (less output)
mvn -U clean package   # Update snapshots, clean, and package
```

---

## Project Structure Details

### Source Files Location
```
src/main/java/com/inventory/
├── app/
│   └── InventoryApp.java              [Main application]
├── manager/
│   └── InventoryManager.java          [Business logic]
├── model/
│   ├── Item.java                      [Data model]
│   └── ItemStatus.java                [Status enum]
└── exception/
    ├── ItemNotFoundException.java
    ├── InvalidItemException.java
    └── InvalidInventoryOperationException.java
```

### Compiled Classes Location
```
target/classes/com/inventory/
├── app/
│   └── InventoryApp.class
├── manager/
│   └── InventoryManager.class
├── model/
│   ├── Item.class
│   └── ItemStatus.class
└── exception/
    ├── ItemNotFoundException.class
    ├── InvalidItemException.class
    └── InvalidInventoryOperationException.class
```

---

## Environment Setup for IDEs

### IntelliJ IDEA

1. **File → Open** → Select project directory
2. **Project Structure** → Set SDK to Java 21
3. **File → Project Structure → SDKs** → Add JDK 21
4. **Run → Edit Configurations** → Create "Application" configuration:
   - Main class: `com.inventory.app.InventoryApp`
   - Working directory: Project root
5. **Run → Run 'InventoryApp'**

### Eclipse IDE

1. **File → Import** → Existing Maven Projects
2. **Window → Preferences** → Java → Installed JREs → Add JDK 21
3. **Project → Properties** → Java Build Path → Set JRE 21
4. **Run → Run Configurations** → Java Application:
   - Project: inventory-system
   - Main class: com.inventory.app.InventoryApp
5. **Run**

### Visual Studio Code

1. **Install extensions**: Extension Pack for Java (Microsoft)
2. **Open folder**: Select project directory
3. **Create launch.json**:
   ```json
   {
     "version": "0.2.0",
     "configurations": [
       {
         "name": "Java",
         "type": "java",
         "name": "Current File",
         "request": "launch",
         "mainClass": "com.inventory.app.InventoryApp"
       }
     ]
   }
   ```
4. **Run → Start Debugging**

---

**Document Version**: 1.0  
**Last Updated**: December 22, 2025  
**Status**: Complete
