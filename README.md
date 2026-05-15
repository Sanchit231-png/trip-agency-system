# Trip Agency System

A Java EE web application for managing travel bookings. Users can browse available trips and make bookings; administrators can manage the trip catalogue and view all bookings. Built as a full-stack Java Servlet/JSP application with a relational database backend.

---

## Features

**User-facing:**
- Register and log in securely
- Browse available trips with destination, duration, price, and activity type
- Book a trip by selecting a date and number of participants

**Admin panel:**
- Add, edit, and remove trips from the catalogue
- View all bookings across users
- Role-based access control (user / admin)

---

## Tech Stack

| Layer | Technology |
|-------|-----------|
| Language | Java 17 |
| Web framework | Java Servlet API 4.0 / JSP |
| Build tool | Maven (WAR packaging) |
| Database | MySQL / SQLite |
| DB connector | MySQL Connector/J, sqlite-jdbc |
| ML library | Weka (booking data analysis) |
| Server | Apache Tomcat (or any Java EE container) |

---

## Database Schema

Three core tables:

```sql
users     (id, name, email, password, role)
trips     (id, title, destination, duration, price, activity_type, description, availability)
bookings  (id, user_id, trip_id, participants, date, status)
```

Booking `status` supports three states: `pending`, `confirmed`, `cancelled`.

---

## Servlet Routes

| URL Pattern | Servlet | Purpose |
|-------------|---------|---------|
| `/auth` | AuthServlet | Login / registration |
| `/trips` | TripServlet | Browse and manage trips |
| `/book` | BookingServlet | Create and manage bookings |
| `/admin` | AdminServlet | Admin dashboard |

---

## Getting Started

### Prerequisites
- JDK 17+
- Apache Tomcat 9+
- MySQL (or use the bundled SQLite DB for local testing)
- Maven

### Build and Deploy

```bash
# Build the WAR file
mvn clean package

# Deploy to Tomcat
cp target/demosanchit.war $TOMCAT_HOME/webapps/

# Start Tomcat and navigate to
http://localhost:8080/demosanchit/
```

### Database Setup (MySQL)

```bash
mysql -u root -p < db/schema.sql
```

---

## Project Structure

```
TripAgencySystem_WAR/
├── WEB-INF/
│   └── web.xml          # Servlet mappings
├── admin/               # Admin JSP pages
├── index.jsp            # Landing page
├── login.jsp
├── register.jsp
├── trips.jsp
└── bookTrip.jsp
db/
└── schema.sql           # Database schema
```

---

## Author

**Sanchit Mukherjee** — [LinkedIn](https://www.linkedin.com/in/sanchit-m-872819262/) · [GitHub](https://github.com/Sanchit231-png)
