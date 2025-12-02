# 📦 Dependencies Download Guide

## Required Downloads for My Bank Application

This guide provides direct links to download all required dependencies.

---

## 1️⃣ Java Development Kit (JDK) 17+

### Option A: Eclipse Adoptium (Recommended)
**Free and Open Source**

🔗 **Download Link:** https://adoptium.net/

**Steps:**
1. Visit the website
2. Select:
   - Version: **17 - LTS**
   - Operating System: **Windows**
   - Architecture: **x64**
3. Click **Download JDK**
4. Run the installer
5. Follow installation wizard

**Installation Path:** `C:\Program Files\Eclipse Adoptium\jdk-17.x.x.x-hotspot\`

---

### Option B: Oracle JDK
**Official Oracle Distribution**

🔗 **Download Link:** https://www.oracle.com/java/technologies/downloads/#java17

**Steps:**
1. Visit the website
2. Select **Windows** tab
3. Download **x64 Installer**
4. Run the installer
5. Accept license agreement
6. Follow installation wizard

**Installation Path:** `C:\Program Files\Java\jdk-17`

---

## 2️⃣ JavaFX SDK 17+

🔗 **Download Link:** https://gluonhq.com/products/javafx/

**Steps:**
1. Visit the website
2. Select version: **17 or higher** (Latest LTS recommended)
3. Select OS: **Windows**
4. Select type: **SDK**
5. Click **Download**
6. Extract the ZIP file
7. Place in permanent location: `C:\javafx-sdk-17\`

**What you need:** The `lib` folder path → `C:\javafx-sdk-17\lib`

**File Size:** ~70 MB (compressed)

---

## 3️⃣ SQLite JDBC Driver

🔗 **Download Link:** https://github.com/xerial/sqlite-jdbc/releases

**Alternative Link:** https://repo1.maven.org/maven2/org/xerial/sqlite-jdbc/

**Steps:**
1. Visit the releases page
2. Find latest release (e.g., 3.45.0.0)
3. Download file: `sqlite-jdbc-3.45.0.0.jar`
4. Place in project: `MyBank\lib\sqlite-jdbc-3.45.0.0.jar`

**File Size:** ~8 MB

**Direct Maven URL:**
```
https://repo1.maven.org/maven2/org/xerial/sqlite-jdbc/3.45.0.0/sqlite-jdbc-3.45.0.0.jar
```

---

## 📥 Quick Download Checklist

- [ ] Java JDK 17 or higher installed
- [ ] JAVA_HOME environment variable set
- [ ] Java in system PATH
- [ ] JavaFX SDK 17 downloaded and extracted
- [ ] JavaFX lib folder located
- [ ] SQLite JDBC JAR file downloaded
- [ ] SQLite JDBC placed in MyBank\lib folder

---

## 🔍 Verify Installations

### Check Java Installation
Open PowerShell and run:
```powershell
java -version
```

**Expected Output:**
```
openjdk version "17.0.x" 2024-xx-xx
OpenJDK Runtime Environment Temurin-17.x.x+x (build 17.0.x+x)
OpenJDK 64-Bit Server VM Temurin-17.x.x+x (build 17.0.x+x, mixed mode, sharing)
```

### Check JavaFX Files
Verify these files exist in `C:\javafx-sdk-17\lib\`:
- javafx.base.jar
- javafx.controls.jar
- javafx.fxml.jar
- javafx.graphics.jar
- (and other JavaFX JARs)

### Check SQLite JDBC
Verify file exists:
```
MyBank\lib\sqlite-jdbc-3.45.0.0.jar
```

---

## 💾 File Sizes Reference

| Component | Compressed | Extracted |
|-----------|-----------|-----------|
| Java JDK 17 | ~160 MB | ~300 MB |
| JavaFX SDK 17 | ~70 MB | ~100 MB |
| SQLite JDBC | ~8 MB | ~8 MB |
| **Total** | **~240 MB** | **~410 MB** |

---

## 🌐 Alternative Download Sources

### Java JDK Alternatives
1. **Amazon Corretto:** https://aws.amazon.com/corretto/
2. **Microsoft OpenJDK:** https://www.microsoft.com/openjdk
3. **Azul Zulu:** https://www.azul.com/downloads/

All are free and compatible!

### JavaFX Alternatives
JavaFX can also be obtained through:
1. **Maven Central:** https://repo1.maven.org/maven2/org/openjfx/
2. **Manual JARs:** Download individual modules if needed

---

## 📝 Installation Order

**Recommended sequence:**

1. **First:** Install Java JDK
   - Set JAVA_HOME
   - Update PATH
   - Verify installation

2. **Second:** Download and extract JavaFX SDK
   - Note the lib folder path
   - No installation needed, just extraction

3. **Third:** Download SQLite JDBC
   - Place in project lib folder
   - No installation needed

4. **Finally:** Compile and run the project

---

## 🔧 Version Compatibility

| Component | Minimum Version | Recommended Version |
|-----------|----------------|---------------------|
| Java JDK | 17 | 17 LTS or 21 LTS |
| JavaFX SDK | 17 | 17 or latest |
| SQLite JDBC | 3.40.0.0 | Latest 3.x |

**Note:** All components must be version 17 or higher for compatibility!

---

## 🆘 Download Troubleshooting

### Can't access download websites?

**Java JDK:**
- Try different mirror sites
- Check corporate firewall settings
- Use alternative distributions (Adoptium, Corretto)

**JavaFX:**
- Maven Central has all versions
- Can download individual JARs if needed

**SQLite JDBC:**
- Maven Central Repository always available
- Direct download from Maven coordinates

### Slow download speeds?

- Use download managers
- Try different mirrors
- Download during off-peak hours

### Blocked by antivirus?

- Temporarily disable antivirus
- Add exception for Java installers
- Download from official sources only

---

## 📦 Post-Download Setup

After downloading all dependencies:

1. **Run the compile script:**
   ```powershell
   .\compile.bat
   ```
   or
   ```powershell
   .\compile.ps1
   ```

2. **Update paths in scripts:**
   - Edit `compile.bat` and `run.bat`
   - Update JavaFX path to match your installation
   - Update SQLite JAR filename if different

3. **Test the application:**
   ```powershell
   .\run.bat
   ```
   or
   ```powershell
   .\run.ps1
   ```

---

## 🔗 Quick Links Summary

| Component | Link |
|-----------|------|
| Adoptium JDK | https://adoptium.net/ |
| Oracle JDK | https://www.oracle.com/java/technologies/downloads/ |
| JavaFX SDK | https://gluonhq.com/products/javafx/ |
| SQLite JDBC | https://github.com/xerial/sqlite-jdbc/releases |
| Maven Central | https://repo1.maven.org/maven2/ |

---

## ✅ Verification Commands

After installation, verify everything:

```powershell
# Check Java
java -version
javac -version

# Check JAVA_HOME
echo $env:JAVA_HOME

# List JavaFX files
dir "C:\javafx-sdk-17\lib"

# Check SQLite JDBC
dir "lib\sqlite-jdbc-*.jar"
```

All commands should execute without errors.

---

## 📱 Need Help?

Refer to:
- **SETUP_GUIDE.md** - Complete setup instructions
- **QUICK_REFERENCE.md** - Quick troubleshooting
- **README.md** - Project overview

---

**Last Updated:** December 1, 2025  
**Compatible With:** Windows 10/11, macOS, Linux

---

🎉 **Once all dependencies are downloaded and installed, you're ready to run My Bank!**
