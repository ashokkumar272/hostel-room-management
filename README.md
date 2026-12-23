# Hostel room management

Manage rooms, prices and availability from a Java console. The [menu](src/main/java/com/project/Main.java) delegates to [RoomService](src/main/java/com/project/services/RoomService.java), which uses JDBC prepared statements to read and update MySQL.

## Set up MySQL

Use JDK 22, Maven and MySQL on localhost port 3306. Run the following SQL with a local account that can create the schema.

~~~sql
CREATE DATABASE IF NOT EXISTS room_alloc;
USE room_alloc;
CREATE TABLE IF NOT EXISTS room (
    roomNo INT PRIMARY KEY,
    type VARCHAR(64) NOT NULL,
    price DECIMAL(10,2) NOT NULL,
    available BOOLEAN NOT NULL
);
~~~

## Start the console

Set `DB_USERNAME` and `DB_PASSWORD` in your terminal environment for a user with access to the table. Run this command from the folder containing `pom.xml`.

~~~sh
mvn compile org.codehaus.mojo:exec-maven-plugin:3.5.0:java "-Dexec.mainClass=com.project.Main"
~~~

Add room 101 as AC, set its price and mark it available. Search for AC rooms, toggle 101's availability, then list rooms again. Restart the console to check that the new state persisted.
