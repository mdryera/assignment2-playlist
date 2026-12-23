public class Main {
    public static void main(String[] args) {

        Artist artist1 = new Artist("The Weeknd", "R&B", 2010);
        Artist artist2 = new Artist("Eminem", "Rap", 1996);

        Song song1 = new Song("Starboy", artist1, 230);
        Song song2 = new Song("Blinding Lights", artist1, 200);
        Song song3 = new Song("Mockingbird", artist2, 250);
        Song song4 = new Song("Yerassyl", artist2, 185);

        System.out.println("=== Artists ===");
        System.out.println(artist1);
        System.out.println(artist2);

        Artist invalidArtist = new Artist(null, "", 1800);
        Song invalidSong = new Song("", null, -10);

        System.out.println("\n=== Invalid data ===");
        System.out.println(invalidArtist);
        System.out.println(invalidSong);

        Playlist playlist1 = new Playlist("Favorites", 10);
        Playlist playlist2 = new Playlist("My Music", 5);

        playlist1.add(song1);
        playlist1.add(song2);
        playlist1.add(song3);

        playlist2.add(song1);
        playlist2.add(song4);

        playlist1.playAll();
        playlist1.playAll();
        playlist2.playAll();

        song1.like();
        song1.like();
        song2.like();
        song4.like();

        System.out.println("\n=== Playlists ===");
        playlist1.printReport();
        playlist2.printReport();

        System.out.println("\n=== Shared song ===");
        System.out.println("Favorites plays: " + playlist1.get(0).getPlays());
        System.out.println("My Music plays: " + playlist2.get(0).getPlays());
        System.out.println("Same object: " + (playlist1.get(0) == playlist2.get(0)));

        System.out.println("\n=== Move up ===");
        playlist1.moveUp(2);
        playlist1.printReport();

        System.out.println("\n=== Remove song ===");
        Song removed = playlist1.remove(1);
        System.out.println("Removed: " + removed);
        playlist1.printReport();

        System.out.println("\n=== Most played song ===");
        System.out.println(playlist1.mostPlayed());

        System.out.println("\n=== Array copy test ===");
        Song[] copy = playlist1.getSongs();
        copy[0] = null;

        System.out.println("Copy first song: " + copy[0]);
        System.out.println("Original first song: " + playlist1.get(0));
        System.out.println("Original unchanged: " + (playlist1.get(0) == song1));
    }
}