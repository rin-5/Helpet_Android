# Helpet (Android Version)
Mobile version of Helpet, a project for an app designed to help pet owners to find trustworthy information about their pets, ideas to take care of them and to help them find a community they can help each other with.
This version of the app is quite limited, as you can only sign-in/up and see, add, update and remove articles.

## Prerequisites
To run this project, you'll need:
- MySQL and Tomcat installed (Use of XAMPP is recommended!)
- An IDE (IntelliJ IDEA Community is highly recommended)
- Android Studio (Quail 4+)
## How To Install (IntelliJ IDEA)
This tutorial was made with IntelliJ IDEA in mind. The Spring Application running method should change depending on what your IDE is, so if you're going to use any other IDE, please check how to run Spring apps there.
In order to install this project, make sure to open a Git Terminal (Or your terminal of choice) on a folder, and type in
```
git clone https://github.com/rin-5/Helpet_Android.git
```

With this, you'll have the project installed with all its necessary dependencies.
Before you run the frontend, you ***need*** to run the backend beforehand.
### Step 1: Running the Database
First, ensure that MySQL is running and open a terminal. In this case, we'll be using XAMPP's MySQL/MariaDB incorporated terminal.
Grab the route of the SQL file you have saved in ``{your route goes here}\backend\src\main\resources\db\migration\helpet_db_v2.sql``.
Then, on the MySQL terminal, input the following command:
```
mysql -u root
```
Once you're in, create a database named "helpet":
```
CREATE DATABASE IF NOT EXISTS helpet;
```
Leave the MariaDB monitor by typing exit, and once that's done, input in the terminal the following commands:
```
mysql -u root -p helpet < "{your route goes here}\backend\src\main\resources\db\migration\helpet_db_v2.sql"
```
If all goes well, you'll have a database saved as "helpet".

### Step 2: Running the Springboot backend
Then, while your database is running, you need to run the Springboot web server. It runs on a Tomcat port. 
Without getting into any more technicalities, you launch it by opening the project (in the root folder, which coincidentally is this one!) in an IDE.

Click on backend/src/main/java/com.ieselrincon.jvr.Helpet/HelpetApplication.java and install the latest JDK version (for example, 27) in the message popup that will appear on your screen.
Wait until it installs, and right-click the file, and select Run "HelpetApplication.main()" to execute the application.
If all goes well, you should have the HelpetApplication running.

### Step 3: Running the Android App on Android Studio
Before you continue with this step, make sure that you installed an Android emulator within the Studio. 
![Android Studio Interface with the Add emulator button marked](./assets/sc1.png)
Open up Android Studio and open a new project from a folder.
You'll need to select the \frontend folder, and wait a while until Android Studio loads everything correctly and builds the Gradle configuration.
After that is done, you'll need to do a few configs before you can run the app.

The app needs to have a certain variable, specifically the IP address, changed.
In order to do so, you'll need to open a command prompt and type into the terminal:
```
ipconfig
```
Search for your Wi-Fi Adapter in the output, and right there, search for the IPv4 address and copy it.

Now that you have your IP address copied, head back into Android Studio and click on ``\network\Retrofit.kt``.
Within that file, there's a parameter called **BASE_URL**. You'll need to replace its value with your own IP and save it with Control+S.

After that, press the green "play" button to run the application, and wait a bit until it launches.
