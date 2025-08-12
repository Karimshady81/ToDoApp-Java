# Command-Line To-Do List App (Java)

## 📌 Overview
This is a **Command-Line To-Do List Application** built in **Java**.  
It allows users to manage daily tasks with priority levels, tags, and completion status.  
Tasks are stored in a **JSON file** for persistence using **Gson**.

---
## How to Run

### Using IntelliJ IDEA
1. Open the project in IntelliJ IDEA.
2. Locate `Main.java` in the `src/App` folder.
3. Right-click on `Main.java` and select **Run 'Main.main()'**.
4. Follow the on-screen menu to add, list, and manage tasks.

### Using Terminal
1. Navigate to the project root.
2. Open the terminal in the project root folder 
3. From the project root, run:
   ```bash
   javac -cp "lib/gson-2.11.0.jar" -d out src/App/*.java src/Model/*.java src/Services/*.java src/Utils/*.java
4. Run the project:
   ```bash
   java -cp "out;lib/gson-2.11.0.jar" App.Main

---
## 🛠 Technologies Used
- **Java 17**
- **Gson** (for JSON serialization & deserialization)
- **IntelliJ IDEA**

---
## ✨ Features
- **Add new tasks** with:
    - Title
    - Optional Priority (1–3)
    - Optional Tags
- **List all tasks** with:
    - Index, ID, Status, Priority, Tags, Created Date & Time
- **Mark tasks as completed**
- **Delete tasks**
- **List only completed tasks**
- **Persistent storage** using `tasks.json`
- **Formatted creation date** in `DD-MM-YYYY hh:mm a` format

---
## 📂 Project Structure
```
ToDoApp/
│-- src/
│   ├── App/
│   │   └── Main.java
│   ├── Model/
│   │   └── ToDo.java
│   ├── Services/
│   │   └── ToDoList.java
│   └── Utils/
│       └── InputHelper.java
│-- tasks.json
│-- README.md
│-- .gitignore

