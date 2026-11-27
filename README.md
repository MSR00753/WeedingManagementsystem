# Wedding Management System

Wedding Management System is a Java Swing desktop application for exploring wedding packages and estimating the cost of a custom event. It includes account registration, a package browser, a demo payment screen, and an administrator panel for managing local user records.

## Features

| Area | Functionality |
| --- | --- |
| User accounts | Register and sign in using a local user record. |
| Wedding packages | Browse standard wedding packages or choose a domestic or international destination. |
| Custom weddings | Select a destination, guest count, number of days, lodging, and travel options to see a cost estimate. |
| Demo checkout | Open a payment form from a package or custom estimate and see a confirmation with filled-in test fields. |
| Administration | Use a separate administrator sign-in to view, add, refresh, and delete local user records. |
| Information screens | Browse facilities, achievements, and the About Us page. |

## Technology and tools

- **Java and Java Swing/AWT** for desktop windows, forms, tables, dialogs, and event handling.
- **Java file I/O** for local text-file storage in `data/user_data.txt`.
- **JDK 22** for compiling and running the application. The repository includes IntelliJ IDEA project settings for JDK 22.
- **Git and GitHub** for version control and repository hosting.

The application runs locally with the JDK standard library. It requires a graphical desktop and uses bundled image assets.

## Run locally

Install JDK 22 and confirm that both `java` and `javac` are on your PATH. Run the commands from the repository root so the application can find the local data folder.

### Linux or macOS

```bash
git clone https://github.com/MSR00753/WeedingManagementsystem.git
cd WeedingManagementsystem
mkdir -p out/images
javac -encoding UTF-8 -d out *.java
cp -R Images/. out/images/
if [ ! -e Data ]; then ln -s data Data; fi
java -cp out Start
```

### Windows PowerShell

```powershell
git clone https://github.com/MSR00753/WeedingManagementsystem.git
Set-Location WeedingManagementsystem
New-Item -ItemType Directory -Force out/images | Out-Null
$sources = (Get-ChildItem -File *.java).Name
javac -encoding UTF-8 -d out $sources
Copy-Item -Path Images/* -Destination out/images -Recurse -Force
java -cp out Start
```

The source loads icons from the lowercase classpath directory `/images/`, while the repository stores them in `Images/`. The copy step makes those resources available to Swing. Registration writes to `data/`, while login reads from `Data/`. The Linux/macOS commands create an alias when these names resolve to different paths. Standard case-insensitive Windows filesystems resolve both names to the same folder.

## Try the demo

1. Open the welcome screen, select **Register** from the login screen, and create a fictional user.
2. Sign in and open **Catagorys**. Explore the normal, destination, and customized wedding options.
3. To see an estimate, choose the required custom wedding options and continue to checkout.
4. Use fictional values only when exploring the payment form. The confirmation is simulated and the app has no payment gateway.

The prototype stores local account details and passwords in plaintext. Use a disposable clone and fictional information for demonstrations.

## Source layout

| Path | Contents |
| --- | --- |
| `Start.java` and `WeedingMaker.java` | Application entry point and welcome window |
| `Login.java`, `Registration.java`, and `Home.java` | User sign-in, registration, and home screen |
| `Catagory.java`, `DestinationWeeding.java`, `NormalWeeding.java`, and `CustomizeWeeding.java` | Wedding selection and custom estimates |
| `Domestic.java`, `International.java`, `Package1.java`, and `Package2.java` | Destination and package screens |
| `Payment.java` | Demo checkout form |
| `AdminLogin.java`, `AdminPanel.java`, `UserData.java`, and `UserAdd.java` | Administrator screens and local user management |
| `Images/` and `data/` | Image assets and local user records |
