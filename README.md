# LazyUser

[cite\_start]**Script Version:** 0.3 Alpha [cite: 1]

[cite\_start]`LazyUser` is a simple command-line tool designed to make common Linux tasks easier by providing a menu-driven interface[cite: 1]. It combines a Bash script entry point with Java-based logic to execute system commands.

## 📝 About the Project

[cite\_start]This script provides a simple numbered list of common tasks[cite: 1]. The user selects a number, and the script executes the corresponding command. It is intended to simplify tasks like updating the system, managing packages, and viewing system information.

[cite\_start]This project is authored by **Moh2ad.THR**[cite: 1].

## ✨ Features

Based on the current code, the following options are functional:

  * **1. Update system:** Runs `sudo dnf update`.
  * **2. Upgrade system:** Runs `sudo dnf upgrade`.
  * **3. Install package:** Asks for a package name and runs `sudo dnf install <pkgName>`.
  * **4. Remove package:** Asks for a package name and runs `sudo dnf remove <pkgName>`.
  * **5. Clean:** Runs `sudo dnf autoremove`.
  * **6. Show all system info:** Runs `neofetch`.

## 🚦 Current Status & Limitations

[cite\_start]This is an **Alpha** version [cite: 1] and has several limitations:

  * [cite\_start]**Fedora/DNF Specific:** Although the menu description mentions `apt`[cite: 1], the backend Java code is **only** implemented for the `dnf` package manager (used by Fedora, RHEL, etc.).
  * [cite\_start]**Unimplemented Options:** Options 7 (Time & date), 8 (Calendar), 9 (Search for file), and 10 (Search for word) are listed in the menu (`list.txt`) [cite: 1] but are **not yet implemented** in the Java logic (`Inputget.java`). Selecting these options will result in an "option invalid" error.

## 🚀 Getting Started

### Prerequisites

To run this script, you will need:

  * A Linux system with `bash`.
  * A Java Runtime Environment (JRE) or Java Development Kit (JDK) to execute the `.java` file.
  * The `dnf` package manager.
  * `sudo` privileges for package management commands.
  * `neofetch` installed (for option 6).

### How to Run

1. just make the file Run.sh excutable
   then run it
2.  The script will display the menu from `list.txt` and wait for your input.
3.  Enter a number (1-6) to execute a command.
4.  If you select option 3 or 4, you will be prompted to enter a package name after the option number.
5.  [cite\_start]To cancel at any time, press `CTRL + C`[cite: 1].
