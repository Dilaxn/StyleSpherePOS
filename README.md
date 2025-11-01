# StyleSphere POS System - Complete Java Swing Project

## 🎯 Project Overview

This is a complete **Point-of-Sale (POS) desktop application** for StyleSphere Ltd., a clothing and accessories retail chain. The application is built using **Java Swing** and demonstrates comprehensive **Object-Oriented Programming (OOP)** principles including encapsulation, inheritance, and the MVC design pattern.

## 📦 What's Included

This project contains:
- ✅ Complete Java source code with 15+ classes
- ✅ Model-View-Controller (MVC) architecture
- ✅ Role-based access control (Cashier, Sales Associate, Manager)
- ✅ 8 fully functional screens with navigation
- ✅ Hardcoded data (no database required)
- ✅ Professional UI design with color-coded elements
- ✅ Transaction processing, inventory management, reporting, and more

## 📁 Project Structure

```
StyleSpherePOS/
├── src/
│   ├── main/
│   │   └── Main.java                    # Application entry point
│   ├── model/                           # Entity classes (data models)
│   │   ├── User.java
│   │   ├── Product.java
│   │   ├── Transaction.java
│   │   └── Promotion.java
│   ├── controller/                      # Control layer (business logic)
│   │   └── DataStore.java               # Singleton data management
│   └── view/                            # Boundary classes (UI screens)
│       ├── LoginFrame.java
│       ├── DashboardFrame.java
│       ├── ProcessSaleFrame.java
│       ├── ProductSearchFrame.java
│       ├── InventoryFrame.java
│       ├── RefundFrame.java
│       ├── ReportsFrame.java
│       ├── ManageInventoryFrame.java
│       ├── StaffManagementFrame.java
│       └── PromotionsFrame.java
```

## 🛠️ How to Set Up in NetBeans

### Step 1: Create New Project in NetBeans

1. Open **NetBeans IDE**
2. Click **File** → **New Project**
3. Select **Java** → **Java Application**
4. Click **Next**
5. **Project Name**: `StyleSpherePOS`
6. **Uncheck** "Create Main Class" (we'll add our own)
7. Click **Finish**

### Step 2: Add Source Files

1. **Delete** the default `src` folder in your NetBeans project
2. **Copy** the entire `src` folder from this download
3. **Paste** it into your NetBeans project root directory (replace the old src folder)
4. In NetBeans, right-click on the project → **Refresh** or press **F5**

### Step 3: Set Main Class

1. Right-click on **StyleSpherePOS** project
2. Click **Properties**
3. Go to **Run** category
4. Set **Main Class** to: `main.Main`
5. Click **OK**

### Step 4: Run the Application

1. Right-click on the project
2. Click **Run** (or press **F6**)
3. The login screen should appear!

## 🔐 Demo Credentials

Use these credentials to test different user roles:

| Username | Password | Role             | Access Level                                      |
|----------|----------|------------------|---------------------------------------------------|
| cashier  | 123      | Cashier          | Process Sales, Refunds                            |
| sales    | 123      | Sales Associate  | Product Search, Inventory Check                   |
| manager  | 123      | Manager          | Full Access (All features)                        |

## 🎮 How to Use the Application

### 1. **Login Screen**
- Enter username and password
- System authenticates and directs to role-based dashboard

### 2. **Dashboard (Role-Based Menu)**
- Different buttons appear based on your role
- Click any button to access that feature

### 3. **Process Sale** (Cashier/Manager)
- Select products from dropdown
- Enter quantity
- Add to cart
- Apply promotions if available
- Choose payment method
- Complete sale to generate receipt

### 4. **Product Search** (Sales Associate/Manager)
- Search by product name or keyword
- Filter by category
- View product details and stock levels

### 5. **Check Inventory** (Sales Associate/Manager)
- View all products and stock quantities
- See low stock alerts
- Check product status

### 6. **Refund** (Cashier/Manager)
- View recent transactions
- Select transaction to refund
- Process refund (returns items to stock)

### 7. **Sales Reports** (Manager Only)
- View daily sales statistics
- See total sales, transaction count, average sale
- View all transactions in detail

### 8. **Manage Inventory** (Manager Only)
- Select products from table
- Update prices and stock quantities
- Changes reflect immediately

### 9. **Staff Management** (Manager Only)
- View all employees
- Add new staff members
- Assign roles and credentials

### 10. **Promotions** (Manager Only)
- View active promotions
- Create new discount campaigns
- Set discount percentage and applicable categories

## 🎨 Features Demonstrated

### Object-Oriented Programming (OOP)
- **Encapsulation**: Private fields with getters/setters in model classes
- **Inheritance**: User roles extend base functionality
- **Polymorphism**: Different user types with different permissions
- **Abstraction**: Separation of concerns with MVC pattern

### Design Patterns
- **Singleton**: DataStore for centralized data management
- **MVC Pattern**: Clear separation between Model, View, and Controller
- **Factory Pattern**: Transaction ID generation

### Software Engineering Principles
- **DRY (Don't Repeat Yourself)**: Reusable components
- **SOLID Principles**: Single responsibility, clear interfaces
- **Modularity**: Each class has a specific purpose
- **Code Comments**: Well-documented code

## 📊 Sample Data Included

### Users (5 employees)
- 2 Cashiers
- 2 Sales Associates  
- 1 Manager

### Products (15 items)
- 5 Apparel items (T-shirts, Jeans, Dresses, etc.)
- 5 Footwear items (Shoes, Boots, Sneakers, etc.)
- 5 Accessories (Belts, Scarves, Handbags, etc.)

### Promotions (3 active campaigns)
- Summer Sale (20% off all items)
- Footwear Flash Sale (15% off)
- Accessories Deal (10% off)

## 🧪 Testing the Application

### Test Scenario 1: Complete a Sale
1. Login as `cashier` / `123`
2. Click "Process Sale"
3. Select "Classic Cotton T-Shirt"
4. Quantity: 2
5. Click "Add to Cart"
6. Apply "Summer Sale" promotion
7. Select payment method: Card
8. Click "Complete Sale"
9. View generated receipt

### Test Scenario 2: Process a Refund
1. Login as `manager` / `123`
2. Click "Refund"
3. Select a recent transaction from the table
4. Click "Process Refund"
5. Confirm refund
6. Verify items returned to stock in Inventory

### Test Scenario 3: Manage Inventory
1. Login as `manager` / `123`
2. Click "Manage Inventory"
3. Select "Denim Jeans" from table
4. Update stock to 100
5. Update price to 45.99
6. Click "Update Product"
7. Verify changes in inventory

## 🎓 For Your Assignment

### Task 1: Practical Solution (50%)
This project covers:
- ✅ Use Case Diagram requirements (actors, relationships)
- ✅ Class Diagram with OOP principles
- ✅ Sequence Diagram scenarios (MVC interactions)
- ✅ Working prototype with professional UI
- ✅ Test plan scenarios

### Task 2: Critical Discussion (50%)
Topics to discuss:
- **SDLC**: This project follows iterative/agile methodology
- **Professional Issues**: Role-based access control, data privacy
- **Ethical Issues**: Employee monitoring, customer data handling
- **Security Issues**: Password storage, transaction integrity
- **Legal Issues**: GDPR compliance, financial regulations
- **Social Issues**: Impact on retail workers, digital divide

## 📝 Creating Your UML Diagrams

### Use Case Diagram Should Include:
- Actors: Cashier, Sales Associate, Manager
- Use Cases: Login, Process Sale, Refund, Check Inventory, etc.
- Relationships: <<include>>, <<extend>>, inheritance
- Document 2 primary use cases with house style

### Class Diagram Should Show:
- All model classes: User, Product, Transaction, Promotion
- Attributes with data types and access modifiers
- Methods with parameters and return types
- Relationships: Association, Aggregation, Composition, Inheritance

### Sequence Diagram Should Illustrate:
Pick 2 scenarios:
1. **Process Sale**: LoginFrame → DashboardFrame → ProcessSaleFrame → DataStore
2. **Check Inventory**: LoginFrame → DashboardFrame → InventoryFrame → DataStore

Show: Objects, messages, parameters, return values, loops, alternatives

## 📹 Recording Your Video Demo

Record a 2-3 minute video showing:
1. Login with different roles
2. Process a sale transaction
3. Check inventory
4. Generate a report (if manager)
5. Process a refund
6. Navigate between screens

## ⚠️ Important Notes

- **No Database**: All data is stored in memory (DataStore class)
- **Prototype Level**: Focus is on UI flow and navigation, not advanced algorithms
- **Executable**: The program runs without errors
- **Professional UI**: Color-coded, consistent design
- **Role-Based**: Different users see different features

## 🚀 Troubleshooting

### Problem: "Main class not found"
**Solution**: Set main class in Project Properties → Run → Main Class: `main.Main`

### Problem: "Package does not exist"
**Solution**: Ensure all files are in correct package folders (main/, model/, controller/, view/)

### Problem: UI looks different
**Solution**: The application uses system Look and Feel, appearance may vary by OS

### Problem: Can't run the project
**Solution**: Make sure you have JDK 8 or higher installed

## 📚 Key Learning Points

1. **MVC Architecture**: Clear separation between data, logic, and presentation
2. **Singleton Pattern**: Central data management with DataStore
3. **Encapsulation**: Private fields with public getters/setters
4. **Event-Driven Programming**: Button clicks trigger actions
5. **Role-Based Access**: Different permissions for different users
6. **Transaction Management**: Complete workflow from selection to receipt
7. **Data Validation**: Input validation and error handling

## 🎯 Grading Alignment

This project is designed to score well on the rubric:

| Criteria | Coverage |
|----------|----------|
| Use Case Diagram (10%) | All actors and relationships included |
| Class Diagram (10%) | Complete with OOP principles |
| Sequence Diagram (10%) | Two detailed scenarios with MVC |
| Program & Testing (20%) | Fully working, professional UI |
| SDLC Evaluation (20%) | Discuss agile/iterative approach |
| LSEP Issues (20%) | Cover all professional/ethical/security aspects |
| Citations & Structure (10%) | Use academic references in report |

## 🤝 Support

If you have any questions about running or understanding the code:
1. Read the code comments - every class is well documented
2. Check variable/method names - they're descriptive
3. Follow the flow: Main → LoginFrame → DashboardFrame → Feature Frames

## 📜 License & Academic Integrity

This project is created for educational purposes. Use it as a reference and learning tool, but make sure you:
- Understand how each part works
- Can explain the code in your own words
- Customize it to make it your own
- Properly cite if using concepts in your report

## ✅ Final Checklist

Before submission, ensure:
- [ ] Project runs without errors
- [ ] All screens are accessible
- [ ] Role-based access works correctly
- [ ] UML diagrams match the code structure
- [ ] Video demonstrates all key features
- [ ] Report discusses SDLC and LSEP issues
- [ ] Code is properly commented
- [ ] Test plan documents key scenarios

---

**Good Luck with Your Assignment! 🎓**

Remember: This is a prototype to demonstrate OOP principles and software engineering concepts. Focus on understanding the architecture and being able to explain your design decisions!
