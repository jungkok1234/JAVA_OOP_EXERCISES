import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class Dalinog_OOP_15 {
    public static void main(String[] args) {
        MusicLibrary lib = new MusicLibrary();

        lib.addSong(new Song("Yesterday", "The Beatles", 125));
        lib.addSong(new Song("Imagine", "John Lennon", 183));
        lib.addSong(new Song("Billie Jean", "Michael Jackson", 294));

        System.out.println("All songs:");
        lib.listSongs();

        System.out.println("\nPlaying random song:");
        Song s = lib.playRandom();
        if (s != null) System.out.println("Now playing: " + s);
        else System.out.println("Library is empty.");

        System.out.println("\nRemoving 'Imagine'...");
        boolean removed = lib.removeSongByTitle("Imagine");
        System.out.println("Removed: " + removed);

        System.out.println("\nFinal songs:");
        lib.listSongs();
    }
}

class Song {
    private String title;
    private String artist;
    private int durationSeconds; // duration in seconds

    public Song(String title, String artist, int durationSeconds) {
        this.title = title == null ? "" : title;
        this.artist = artist == null ? "" : artist;
        this.durationSeconds = Math.max(0, durationSeconds);
    }

    public String getTitle() { return title; }
    public String getArtist() { return artist; }
    public int getDurationSeconds() { return durationSeconds; }

    public void setTitle(String title) { this.title = title == null ? "" : title; }
    public void setArtist(String artist) { this.artist = artist == null ? "" : artist; }
    public void setDurationSeconds(int seconds) { this.durationSeconds = Math.max(0, seconds); }

    @Override
    public String toString() {
        int mins = durationSeconds / 60;
        int secs = durationSeconds % 60;
        return String.format("%s - %s (%d:%02d)", title, artist, mins, secs);
    }
}

class MusicLibrary {
    private final List<Song> songs = new ArrayList<>();
    private final Random rnd = new Random();

    public void addSong(Song s) {
        if (s == null) return;
        songs.add(s);
    }

    public boolean removeSong(Song s) {
        if (s == null) return false;
        return songs.remove(s);
    }

    public boolean removeSongByTitle(String title) {
        if (title == null) return false;
        return songs.removeIf(song -> title.equalsIgnoreCase(song.getTitle()));
    }

    public Song findByTitle(String title) {
        if (title == null) return null;
        for (Song s : songs) if (title.equalsIgnoreCase(s.getTitle())) return s;
        return null;
    }

    public Song playRandom() {
        if (songs.isEmpty()) return null;
        int idx = rnd.nextInt(songs.size());
        return songs.get(idx);
    }

    public List<Song> listSongs() {
        if (songs.isEmpty()) {
            System.out.println("No songs in library.");
            return Collections.emptyList();
        }
        for (Song s : songs) System.out.println(s);
        return Collections.unmodifiableList(songs);
    }
}
