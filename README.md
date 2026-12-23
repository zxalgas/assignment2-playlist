# Assignment 2 · Playlist

## 1. What the program does

The program keeps songs in a fixed order and tracks plays and likes for each song. Morning and Evening share the same song, so playing either playlist updates its play count. Moving or removing an entry changes only the playlist that owns the array. The reports show the playing time and the current order of each playlist.

![Playlist, Song and Artist class diagram](docs/classes.png)

[Editable diagram](docs/classes.drawio)

## 2. Compile and run

Use JDK 17 or later. From the project directory run the following commands.

```sh
javac -d out src/*.java
java -cp out Main
java -cp out LabTests
```

### Main

The shared song has three plays after two runs of Morning and one run of Evening. Removing Dawn shortens Morning from 8:59 to 6:29.

![Main output](docs/screenshots/main.png)

### LabTests

The tests cover normal inputs, boundary values, invalid inputs and the independence of the returned array.

![Test results](docs/screenshots/tests.png)

## 3. Design and debugging

An Artist has final fields and no setters. Getting a reference to the artist lets the caller read its details without changing them. A final array still has writable slots. If getSongs() returned the internal array, a caller could put null in the first slot while count still reported two songs. Copying the occupied slots protects the order while keeping the same Song objects.

The hollow diamond represents aggregation. A song can exist before either playlist and can stay in Evening after it leaves Morning. Each song points to one artist, and several songs can point to that same artist.

There weren't any troubles in making code, cause all problem found asked by ChatGPT, then was fixed.

## 4. AI use

ChatGPT helped to make me understand how to create assignment in github, where to add files, make commits and fix bugs in code.
