# 🎫 HelpDesk - Ticket Manager

A desktop application for IT ticket management built with Java Swing and MySQL.

---

## 📋 Description

HelpDesk is a Java desktop application that allows companies to manage their IT support tickets efficiently. The system supports three types of users: Administrator, Technician, and Employee, each with their own dashboard and permissions.

---

## ✨ Features

### 👑 Administrator
- View all tickets with statistics dashboard
- Create, assign, and delete tickets
- Filter tickets by status
- Manage users (add, delete)
- View ticket details and comments

### 🔧 Technician
- View tickets assigned to them
- Update ticket status (Open, In Progress, Resolved, Closed)
- Add comments to tickets
- Personal statistics dashboard

### 👤 Employee
- Create new support tickets
- Track their own tickets status
- Add comments to tickets
- View who the ticket is assigned to

---

## 🛠️ Technologies Used

| Technology | Version |
|---|---|
| Java | JDK 8+ |
| Java Swing | UI Framework |
| MySQL | Database |
| JDBC | Database connector |
| Eclipse IDE | Development environment |

---

## 🗄️ Database Setup

1. Open **phpMyAdmin** or MySQL Workbench
2. Import the file `ticket_db.sql` from the project root
3. The database `ticket_db` will be created automatically with all tables

**Default test accounts:**

| Email | Password | Role |
|---|---|---|
| admin@helpdesk.com | admin123 | Administrator |
| ahmed@helpdesk.com | tech123 | Technician |
| sara@helpdesk.com | emp123 | Employee |

---

## ⚙️ Installation & Setup

### Prerequisites
- Java JDK 8 or higher
- MySQL Server running locally
- Eclipse IDE

### Steps

1. **Clone the repository**
```bash
git clone https://github.com/khaliliche/HelpDesk-Java-ticketmanager-.git
```

2. **Import into Eclipse**
   - Open Eclipse
   - File → Import → Existing Projects into Workspace
   - Select the cloned folder → Finish

3. **Add MySQL connector**
   - Right-click project → Build Path → Add External JARs
   - Select `mysql-connector-j-9.7.0.jar` from the `lib/` folder

4. **Setup the database**
   - Open phpMyAdmin
   - Import `ticket_db.sql`

5. **Configure database connection**
   - Open `src/com/ticketmanager/utils/ConnexionDB.java`
   - Update if needed:
```java
private static final String URL = "jdbc:mysql://localhost:3306/ticket_db";
private static final String UTILISATEUR = "root";
private static final String MOT_DE_PASSE = "";
```

6. **Run the application**
   - Right-click `Main.java` → Run As → Java Application

---

## 📁 Project Structure

TicketManager/
├── src/
│   └── com/ticketmanager/
│       ├── model/
│       │   ├── Ticket.java
│       │   ├── Utilisateur.java
│       │   └── Commentaire.java
│       ├── dao/
│       │   ├── TicketDAO.java
│       │   ├── UtilisateurDAO.java
│       │   └── CommentaireDAO.java
│       ├── utils/
│       │   └── ConnexionDB.java
│       └── ui/
│           ├── Main.java
│           ├── FenetreConnexion.java
│           ├── TableauDeBordAdmin.java
│           ├── TableauDeBordTechnicien.java
│           ├── TableauDeBordEmploye.java
│           ├── FenetreDetailTicket.java
│           ├── FenetreNouveauTicket.java
│           ├── FenetreNouveauTicketEmploye.java
│           └── FenetreUtilisateurs.java
├── lib/
│   └── mysql-connector-j-9.7.0.jar
└── ticket_db.sql

## 👨‍💻 Author

**khaliliche**
- GitHub: [@khaliliche](https://github.com/khaliliche)

---

## 📄 License

This project is for educational purposes.
