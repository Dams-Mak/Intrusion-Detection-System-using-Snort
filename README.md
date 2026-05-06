# Intrusion Detection System (IDS)

A web-based **Network Intrusion Detection System** that monitors network activity to identify potential intrusions and attacks from internal or external sources, and sends real-time alerts to users and network administrators.

---

## 📌 Project Profile

| Field              | Details                                                                 |
|--------------------|-------------------------------------------------------------------------|
| **Project Name**   | Intrusion Detection System                                              |
| **Type**           | Rule-Based System & Web Application                                     |
| **Team Size**      | 1                                                                       |
| **Institution**    | Smt. Chandaben Mohanbhai Patel Institute of Computer Applications (CMPICA), CHARUSAT |
| **Guided By**      | Mr. K.K. Patel                                                          |
| **Team Members**   | Daminee Makwana (14MCA012)                   |

---

## 📖 Overview

This system was developed to address the lack of an Intrusion Detection System in the CMPICA network, which previously relied only on antivirus software and a firewall. The IDS uses **Snort** (an open-source network IDS) to detect malicious network packets and provides a web interface for monitoring, analysis, and administration.

### What the IDS Can Detect

- **DoS (Denial of Service) Attacks** — including Ping of Death attacks
- **Probe / Port Scanning Attacks**
- **R2L (Remote to Local) Attacks**
- **U2R (User to Root) Attacks**
- Normal protocol-level attacks: UDP, TCP, ICMP

---

## 🛠️ Tech Stack

| Layer         | Technology                          |
|---------------|--------------------------------------|
| **Frontend**  | Java, Spring MVC (NetBeans 8.2, Eclipse 4.6.2) |
| **Backend**   | Oracle 10g                           |
| **IDS Engine**| Snort 2.9.5                          |
| **Packet Capture** | WinPcap 4.1.3                   |
| **Network Scanner** | Nmap 7.40                      |
| **Browser**   | Google Chrome 58.0                   |
| **OS**        | Windows 7 and above                  |

---

## ⚙️ System Requirements

### Hardware

| Component     | Requirement                  |
|---------------|-------------------------------|
| Processor     | Dual Core, 2 GHz or above     |
| RAM           | 2 GB                          |
| Hard Disk     | 10 GB                         |
| Other Devices | Keyboard, Mouse               |

### Software

| Software      | Version/Details                         |
|---------------|-----------------------------------------|
| IDE           | NetBeans 8.2 / Eclipse 4.6.2            |
| Browser       | Google Chrome 58.0                      |
| OS            | Windows 7 and above                     |
| Database      | Oracle 10g                              |
| Other         | MS-Office 2010, MS-Visio 2013           |

---

## 🚀 Getting Started

### Prerequisites

Before running the project, ensure the following are installed:

1. **Java JDK** (compatible with NetBeans 8.2 / Eclipse 4.6.2)
2. **NetBeans 8.2** or **Eclipse 4.6.2**
3. **Oracle 10g** database
4. **Snort 2.9.5** — [https://www.snort.org/](https://www.snort.org/)
5. **WinPcap 4.1.3** (required by Snort for packet capturing)
6. **Nmap 7.40** (for network scanning)

### Installation & Setup

1. **Clone or extract the project** into your IDE workspace.
2. **Configure Oracle 10g**:
   - Create the required tables: `registration` and `attack` (see Database Schema below).
   - Update the database connection credentials in the project configuration files.
3. **Configure Snort**:
   - Install Snort and WinPcap.
   - Add your detection rules (configurable via the Admin panel in the web app).
   - Start Snort to begin monitoring the network interface.
4. **Build and deploy** the Spring MVC web application via your IDE.
5. **Access the application** in Google Chrome at `http://localhost:<port>/`.

---

## 🗂️ System Modules

### User Modules

| Module           | Description                                                                                   |
|------------------|-----------------------------------------------------------------------------------------------|
| **Registration** | Users register with First Name, Last Name, Email, and Password. Forgot-password via email.   |
| **Login**        | Secure login for both users and admins. Invalid credentials are rejected.                    |
| **Threat**       | Analyse TCP/IP network packets by source/destination IP & port, packet length, attack type.  |
| **Analysis**     | View all attacks detected on the network; filter by own IP address.                          |

### User Roles

**Network User:**
- Register and log in to the site
- Receive attack notifications
- View reports and analysis
- Update profile and change password

**Network Administrator:**
- All user capabilities
- View and manage all registered users
- Delete specific users
- Add/manage Snort rules and attack message types
- Change admin password

---

## 🗄️ Database Schema

### `registration` Table

| Field      | Data Type  | Size | Constraint  | Description            |
|------------|------------|------|-------------|------------------------|
| userid     | INT        | —    | Primary Key | User ID                |
| fname      | VARCHAR    | 30   | Not Null    | First Name             |
| lname      | VARCHAR    | 30   | Not Null    | Last Name              |
| email      | VARCHAR2   | 50   | Primary Key | User Email             |
| password   | VARCHAR2   | 60   | Not Null    | Encrypted Password     |

### `attack` Table

| Field       | Data Type | Size | Constraint  | Description      |
|-------------|-----------|------|-------------|------------------|
| attack_id   | INT       | —    | Primary Key | Attack ID        |
| attack_name | VARCHAR2  | 30   | Not Null    | Type of Attack   |
| msg         | VARCHAR2  | 60   | Not Null    | Alert Message    |

---

## 🖥️ Application Screens

- Login & Registration
- Home Dashboard
- Threat Monitor (live packet analysis)
- Live Attack View
- Analysis Dashboard
- Admin: User Management, Add Rules, Add Attack Messages
- Change Password / Forgot Password
- About Us / Contact Us

---

## 🔬 System Testing

| Scenario                              | Input                       | Expected Output               | Status |
|---------------------------------------|-----------------------------|-------------------------------|--------|
| Login without credentials             | None                        | Mandatory field error message | ✅ Pass |
| Email validation                      | damineemakwana@gmail.com | Valid                         | ✅ Pass |
| Password validation                   | Daminee@123                  | Valid                         | ✅ Pass |
| Submit form with missing required field | None                      | Prompt to enter required field | ✅ Pass |

---

## 🚧 Future Enhancements

- Convert to a **mobile application** for on-the-go monitoring
- **Email alerts** when an attack is detected
- Allow users to **block specific IP addresses** from the interface

---

## 📚 References

### Books
- *Snort 2.1 Intrusion Detection* (2nd Edition) — Andrew R. Baker, Brian Caswell, Mike Poor
- *Build Your Own Network Testing Lab*
- Research paper by Kailas Patil (PhD, National University of Singapore)

### Web References
- [https://www.snort.org/](https://www.snort.org/)
- [https://www.tutorialspoint.com](https://www.tutorialspoint.com)
- [https://www.w3schools.com](https://www.w3schools.com)
- [https://stackoverflow.com](https://stackoverflow.com)
- [https://www.fireeye.com/](https://www.fireeye.com/)

---

## 📄 License

This project was developed as an academic submission to **Smt. Chandaben Mohanbhai Patel Institute of Computer Applications, CHARUSAT**. Please contact the authors for any usage permissions.
