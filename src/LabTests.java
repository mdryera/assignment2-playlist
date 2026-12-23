public class LabTests {
    private static int passed = 0, failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS " + name);
        } else {
            failed++;
            System.out.println("FAIL " + name);
        }
    }

    public static void main(String[] args) {
        Artist artist = new Artist("The Weeknd", "R&B", 2010);

        Song song1 = new Song("Starboy", artist, 230);
        Song song2 = new Song("Blinding Lights", artist, 200);
        Song song3 = new Song("Yerassyl", artist, 185);

        Playlist playlist = new Playlist("Favorites", 5);

        System.out.println("=== Normal tests ===");

        check("Artist name", artist.getName().equals("The Weeknd"));
        check("Artist genre", artist.getGenre().equals("R&B"));
        check("Debut year", artist.getDebutYear() == 2010);
        check("Active artist", artist.isActiveIn(2020));
        check("Song title", song1.getTitle().equals("Starboy"));
        check("Same artist", song1.getArtist() == artist);
        check("Duration", song1.duration().equals("3:50"));

        song1.play();
        check("Play song", song1.getPlays() == 1);
        check("Like song", song1.like());
        check("Like count", song1.getLikes() == 1);

        song1.play();
        check("Like rate", song1.likeRate() == 0.5);

        check("Add song", playlist.add(song1));
        playlist.add(song2);
        playlist.add(song3);

        check("Song count", playlist.getCount() == 3);
        check("Get song", playlist.get(0) == song1);
        check("Total seconds", playlist.totalSeconds() == 615);
        check("Most played", playlist.mostPlayed() == song1);

        System.out.println("\n=== Boundary tests ===");

        Artist first = new Artist("First", "Pop", 1900);
        Artist last = new Artist("Last", "Rap", 2026);

        check("Minimum year", first.getDebutYear() == 1900);
        check("Maximum year", last.getDebutYear() == 2026);
        check("Debut year activity", artist.isActiveIn(2010));

        Song shortest = new Song("Short", artist, 1);
        Song longest = new Song("Long", artist, 3600);

        check("Minimum duration", shortest.duration().equals("0:01"));
        check("Maximum duration", longest.duration().equals("60:00"));
        check("Zero plays", shortest.likeRate() == 0.0);

        Playlist small = new Playlist("Small", 0);
        Playlist large = new Playlist("Large", 101);

        check("Minimum capacity", small.getCapacity() == 1);
        check("Maximum capacity", large.getCapacity() == 100);
        check("Empty playlist", small.mostPlayed() == null);

        System.out.println("\n=== Invalid tests ===");

        Artist invalidArtist = new Artist(null, "", 1800);
        Song invalidSong = new Song("", null, -10);

        check("Invalid artist name",
                invalidArtist.getName().equals("Unknown artist"));
        check("Invalid genre", invalidArtist.getGenre().equals("other"));
        check("Invalid year", invalidArtist.getDebutYear() == 0);
        check("Unknown year activity", !invalidArtist.isActiveIn(2026));
        check("Invalid title", invalidSong.getTitle().equals("Untitled"));
        check("Invalid duration", invalidSong.duration().equals("-:--"));
        check("Null song", !playlist.add(null));
        check("Duplicate song", !playlist.add(song1));
        check("Invalid index", playlist.get(-1) == null);

        System.out.println("\n=== Array copy test ===");

        Song[] copy = playlist.getSongs();
        copy[0] = null;

        check("Original playlist unchanged", playlist.get(0) == song1);
        System.out.println("\n=== Additional tests ===");

        check("Move up", playlist.moveUp(2));
        check("Correct position", playlist.get(1) == song3);
        check("Move first song", !playlist.moveUp(0));
        check("Invalid move", !playlist.moveUp(10));

        check("Remove song", playlist.remove(1) == song3);
        check("Count after removal", playlist.getCount() == 2);
        check("Shift after removal", playlist.get(1) == song2);
        check("Invalid removal", playlist.remove(-1) == null);

        playlist.playAll();

        check("Play all first song", song1.getPlays() == 3);
        check("Play all second song", song2.getPlays() == 1);

        check("Like without plays", !shortest.like());

        small.add(song1);
        check("Full playlist", !small.add(song2));

        check("Copy length", playlist.getSongs().length == 2);
        check("Same song reference", playlist.getSongs()[0] == song1);

        Playlist empty = new Playlist(null, 5);
        check("Default playlist name", empty.getName().equals("New playlist"));

        System.out.println("\n=== Results ===");
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
    }
}