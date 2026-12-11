package musicSystem;

import java.util.ArrayList;

public class Playlist implements Printable {
    private String name;
    private ArrayList<Song> songs;

    public Playlist(String name) {
        this.name = name;
        this.songs = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public ArrayList<Song> getSongs() {
        return songs;
    }

    boolean addSong(Song song) { // no public/private identifier makes it accessible to Library but not to things outside of this package. This is so no one can just add something directly to the playlist that doesn't already exist in the Library
        if (song == null || songs.contains(song)) {
            return false;
        }
        songs.add(song);
        return true;
    }

    public boolean removeSong(String title) {
        for (int i = 0; i < songs.size(); i++) {
            if (songs.get(i).getTitle().equalsIgnoreCase(title)) {
                songs.remove(i);
                return true;
            }
        }
        return false;
    }

    public int getTotalDuration() {
        int total = 0;
        for (Song song : songs) {
            total += song.getDuration();
        }
        return total;
    }

    // same indent as mediaItem
    private String indent(int depth) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < depth; i++) {
            sb.append("  ");
        }
        return sb.toString();
    }

    // Same idea as in Album
    private void printSongsRecursive(int index, int depth) {
        if (index >= songs.size()) {
            return;
        }
        Song current = songs.get(index);
        System.out.println(indent(depth) + current);
        printSongsRecursive(index + 1, depth);
    }

    @Override
    public void printTree(int depth) {
        System.out.println(indent(depth) + "[Playlist] " + this);
        printSongsRecursive(0, depth + 1);
    }

    @Override
    public String toString() {
        int total = getTotalDuration();
        return name + " (" + songs.size() + " songs, " + (total / 60) + ":"
                + String.format("%02d", total % 60) + ")";
    }
}
