# Assignment 2 — Playlist

## 1. What the program does

This Java program manages songs and playlists. Each song has one artist and keeps track of its plays and likes. A playlist stores songs in an array and lets you add, remove or move a song up one position. In the demo, two playlists share the same song, so both show the same play count.

![UML class diagram of Playlist, Song and Artist](docs/classes.png)

## 2. How to compile and run

Use JDK 17 or newer. Open a terminal in the project folder and compile the Java files.

```bash
javac -d out src/*.java
```

Run the demo.

```bash
java -cp out Main
```

![Main output with both playlists and the array copy check](docs/screenshots/main.png)

Run the tests.

```bash
java -cp out LabTests
```

All 50 checks passed. The two screenshots overlap by two lines.

![Normal tests and the first boundary tests](docs/screenshots/tests1.png)

![Remaining checks and the final result of 50 passed and 0 failed](docs/screenshots/tests2.png)

## 3. Design decisions and a bug I fixed

### Why can getArtist() return the artist directly while getSongs() returns a new array?

An `Artist` has private final fields and no setters. Its name and genre are immutable strings, and its debut year is an integer. Getting a reference to the artist gives me no way to change its data.

An array works differently. If `getSongs()` returned the internal array, I could set the first element to `null` and leave a gap in the playlist. In `Main`, I set `copy[0]` to `null` and checked that the first song in Favorites was still Starboy. The copy holds the same song references, so playing a song through the copy still updates its play count.

### Why is the relationship between Playlist and Song an aggregation?

A song can exist on its own and belong to several playlists. I added the same Starboy object to Favorites and My Music. I played Favorites twice and My Music once, so both playlists showed three plays for Starboy. Removing it from one playlist would leave it in the other.

### What went wrong in moveUp()?

I used `songs[count - 1]` to get the previous song. That expression always selects the last song. For example, moving Mockingbird up from the last position would put it in two slots and overwrite Blinding Lights. I changed the swap to use `songs[index - 1]` and added a check for `index < 1` because the first song has no previous song.

## 4. AI use

I used ChatGPT Subscription to understand the assignment requirements,
get code examples, identify mistakes in my code and receive
suggestions on how to fix them. It also helped me understand
object relationships, prepare the UML diagram and improve
the English and formatting of this README.
