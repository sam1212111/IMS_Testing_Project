# Inventory Management System Testing Project

## 📌 Overview
This project demonstrates **end-to-end testing** for an Inventory Management System using:
- **Manual Testing** (Test Plan, Test Cases, Bug Reports)
- **API Testing** (Postman Collection for FakeStore API)
- **Automation Testing** (Selenium + Java + TestNG + Maven + ExtentReports)

## 🛠 Tech Stack
- **Automation**: Java, Selenium WebDriver, TestNG, Maven, ExtentReports
- **API Testing**: Postman, Newman
- **Manual Testing**: Excel, Jira-style bug reporting

## 📂 Project Structure
```
IMS_Testing_Project/
│── Documents/              # Test Plan, Test Cases, Bug Reports, Final Report
│── API/                    # Postman Collection & Sample Reports
│── Automation/             # Maven Project with Selenium + TestNG + ExtentReports
│── Screenshots/            # Execution proofs
│── README.md               
```

## 🚀 How to Run Automation
1. Install Java 17+ and Maven
2. Navigate to `Automation` folder
3. Run tests:
   ```sh
   mvn clean test
   ```
4. Open `extent-report.html` in the `test-output` folder

## 📊 API Testing with Newman
1. Install Newman:
   ```sh
   npm install -g newman
   ```
2. Run collection:
   ```sh
   newman run API/FakeStore_Collection.json -r html
   ```
3. Open the generated HTML report

## 📜 License
This project is free to use for learning and portfolio purposes.
