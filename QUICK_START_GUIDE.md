# Quick Start Guide - For Beginners

## 🎯 Complete Setup Instructions (Step-by-Step)

This guide will help you set up and run the StyleSphere POS System in NetBeans, even if you've never used it before.

---

## ⚙️ Prerequisites

Before you begin, make sure you have:

1. **Java Development Kit (JDK)** installed
   - Download from: https://www.oracle.com/java/technologies/downloads/
   - Minimum version: JDK 8
   - Recommended: JDK 11 or higher

2. **NetBeans IDE** installed
   - Download from: https://netbeans.apache.org/download/
   - Choose the Java SE version
   - Install with default settings

---

## 📥 Step 1: Download and Extract the Project

1. Download the `StyleSpherePOS` folder you received
2. Extract it to a location you can easily find (e.g., Desktop or Documents)
3. Remember this location - you'll need it!

---

## 🆕 Step 2: Create a New Project in NetBeans

### Option A: Import Existing Sources (Recommended)

1. **Open NetBeans IDE**

2. **Click:** File → New Project

3. **Select:**
   - Categories: Java with Ant
   - Projects: Java Project with Existing Sources
   - Click **Next**

4. **Project Name:**
   - Name: `StyleSpherePOS`
   - Project Location: Choose where you want to save it
   - Click **Next**

5. **Add Source Packages:**
   - Click "Add Folder" button
   - Browse to your extracted `StyleSpherePOS/src` folder
   - Select the `src` folder
   - Click **Next**

6. **Click Finish**

### Option B: Manual Setup (Alternative)

1. **Open NetBeans IDE**

2. **Click:** File → New Project

3. **Select:**
   - Categories: Java
   - Projects: Java Application
   - Click **Next**

4. **Project Name:** `StyleSpherePOS`
   - Uncheck "Create Main Class"
   - Click **Finish**

5. **Delete the default src folder:**
   - In the Projects panel, right-click on `src` folder
   - Select Delete
   - Confirm deletion

6. **Copy your src folder:**
   - Copy the `src` folder from the extracted files
   - Paste it into your NetBeans project folder
   - Location: `C:/Users/YourName/Documents/NetBeansProjects/StyleSpherePOS/`
   - (or wherever NetBeans creates projects on your system)

7. **Refresh the project:**
   - Right-click on the project name "StyleSpherePOS"
   - Click "Refresh" or press F5

---

## 🔧 Step 3: Configure the Main Class

1. **Right-click** on the project name `StyleSpherePOS` in the Projects panel

2. **Click** "Properties"

3. **Select** "Run" from the left menu

4. **In "Main Class" field, type:** `main.Main`

5. **Click "Browse"** button (if available) and select `Main` class from `main` package

6. **Click "OK"** to save

---

## ▶️ Step 4: Run the Application

1. **Right-click** on the project name `StyleSpherePOS`

2. **Click "Run"** (or press F6)

3. **Wait** for the project to build (this may take a few seconds)

4. **The Login Screen should appear!**

---

## 🔐 Step 5: Test the Application

### First Test - Login as Cashier

1. **Username:** `cashier`
2. **Password:** `123`
3. **Click "Login"**
4. **You should see** the Dashboard with "Process Sale" and "Refund" buttons

### Second Test - Process a Sale

1. **Click "Process Sale"** button
2. **Select** any product from the dropdown (e.g., "Classic Cotton T-Shirt")
3. **Set quantity** to 2
4. **Click "Add to Cart"**
5. **Select payment method** (e.g., "Card")
6. **Click "Complete Sale"**
7. **You should see** a receipt popup!

### Third Test - Try Different Roles

1. **Logout** (if there's a logout button) or close and restart
2. **Login as Manager:**
   - Username: `manager`
   - Password: `123`
3. **Notice** you now have MORE buttons (Reports, Staff Management, etc.)

---

## ❓ Troubleshooting Common Issues

### Problem: "Main class not found" or "Could not find main.Main"

**Solution:**
1. Right-click project → Properties
2. Go to "Run"
3. Make sure Main Class is set to: `main.Main`
4. If that doesn't work, click "Browse" and manually select the Main class

### Problem: "Package main does not exist" or similar errors

**Solution:**
1. Check that all folders are in the right place:
   ```
   StyleSpherePOS/
   └── src/
       ├── main/
       ├── model/
       ├── controller/
       └── view/
   ```
2. Right-click project → Refresh (F5)
3. Right-click project → Clean and Build

### Problem: Project won't build / compile errors

**Solution:**
1. Check your JDK version: Tools → Java Platforms
2. Make sure you have JDK 8 or higher
3. Try: Right-click project → Clean and Build
4. If still issues, delete the project (not the files!) and recreate it

### Problem: UI looks weird or doesn't display properly

**Solution:**
- This is normal - the look and feel depends on your operating system
- The functionality should work the same
- Try running on a different resolution if needed

### Problem: Can't find the src folder

**Solution:**
- When you extracted the download, make sure you extracted the ENTIRE StyleSpherePOS folder
- The src folder should be directly inside StyleSpherePOS
- Path should look like: StyleSpherePOS/src/main/Main.java

---

## 📚 Understanding the Project Structure

Once imported, you should see this in NetBeans:

```
StyleSpherePOS
├── Source Packages
│   ├── main
│   │   └── Main.java           ← Application starts here
│   ├── model
│   │   ├── User.java           ← User data
│   │   ├── Product.java        ← Product data
│   │   ├── Transaction.java    ← Transaction data
│   │   └── Promotion.java      ← Promotion data
│   ├── controller
│   │   └── DataStore.java      ← Manages all data
│   └── view
│       ├── LoginFrame.java     ← Login screen
│       ├── DashboardFrame.java ← Main menu
│       └── [other screens]
└── Libraries
    └── JDK (should show your Java version)
```

---

## 🎮 How to Navigate the Application

1. **Start:** Always begins at Login screen
2. **Login:** Enter credentials (cashier/123, sales/123, or manager/123)
3. **Dashboard:** Click any button to open that feature
4. **Feature Screens:** Each screen has a "Close" button to return to dashboard
5. **Logout:** Close the dashboard and restart to login as different user

---

## 📹 Recording Your Demo Video

### What to Show:

1. **Start recording** (use OBS Studio, Zoom, or built-in screen recorder)
2. **Show login** with at least 2 different roles
3. **Show process sale** - add items, complete transaction, show receipt
4. **Show inventory** - demonstrate viewing products
5. **Show one manager feature** - reports, staff management, or promotions
6. **Show refund process** - select transaction, process refund
7. **Total time:** 2-3 minutes maximum

### Recording Tips:

- Keep it simple and clear
- Speak slowly and explain what you're doing
- If you make a mistake, you can edit or re-record
- Test your recording software first!

---

## 💡 Tips for Success

1. **Practice First:** Run through the entire application before recording
2. **Test All Features:** Make sure everything works before your demo
3. **Understand the Code:** Read through the Main.java and DataStore.java
4. **Create UML Diagrams:** Draw them AFTER running the code so you understand it
5. **Take Screenshots:** Capture screens for your report

---

## 🆘 Still Having Problems?

If you're still stuck:

1. **Check NetBeans Output:** Window → Output (see error messages)
2. **Clean and Build:** Right-click project → Clean and Build
3. **Restart NetBeans:** Sometimes this fixes random issues
4. **Check File Locations:** Make sure all files are in correct folders
5. **Re-import Project:** Delete project (not files) and start over

---

## ✅ Final Checklist Before Submitting

- [ ] Project runs without errors
- [ ] Can login with all 3 user types (cashier, sales, manager)
- [ ] Can complete a full sale transaction
- [ ] Can process a refund
- [ ] Can view inventory
- [ ] Can access all manager features (if needed)
- [ ] Have recorded video demo
- [ ] Have created UML diagrams
- [ ] Have written report discussing SDLC and ethical issues

---

## 🎓 Understanding for Your Report

When writing your report, remember to discuss:

### SDLC (Software Development Life Cycle):
- This project uses iterative/prototyping methodology
- Phases: Requirements → Design → Implementation → Testing
- Benefits: Quick feedback, flexible changes
- Challenges: May lack complete documentation

### Professional Issues:
- Role-based access control for security
- User authentication and authorization
- Data privacy considerations

### Ethical Issues:
- Employee monitoring (transaction tracking)
- Customer data handling
- Fair pricing and promotions

### Security Issues:
- Password storage (currently plaintext - mention this as improvement)
- Transaction integrity
- Access control enforcement

### Legal Issues:
- GDPR compliance for customer data
- Financial regulations for transaction records
- Employee data protection

---

**Good Luck! You've got this! 🚀**

Remember: The goal is to demonstrate understanding of OOP principles and software engineering concepts. The code works - now make sure you understand WHY it works!
