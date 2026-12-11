package musicSystem;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

public class Library {
    private ArrayList<MediaItem> mediaItems;
    private ArrayList<Playlist> playlists;

    public Library() {
        this.mediaItems = new ArrayList<>();
        this.playlists = new ArrayList<>();
    }

    public void addMedia(MediaItem item) {
        if (item != null && item.getClass() != Song.class) { // only accepts singles and albums
            mediaItems.add(item);
        }
    }

    public boolean createPlaylist(String name) {
        if (name == null || name.trim().isEmpty() || findPlaylist(name.trim()) != null) {
            return false;
        }
        playlists.add(new Playlist(name.trim()));
        return true;
    }

    public Playlist findPlaylist(String name) {
        for (Playlist p : playlists) {
            if (p.getName().equalsIgnoreCase(name)) {
                return p;
            }
        }
        return null;
    }

    // find a song inside of the mediaItems
    public Song findSong(String title) {
        for (MediaItem item : mediaItems) {
            if (item instanceof Song) {
                Song song = (Song) item;
                if (song.getTitle().equalsIgnoreCase(title)) {
                    return song;
                }
            } else if (item instanceof Album) {
                Album album = (Album) item;
                for (Song track : album.getTracks()) {
                    if (track != null && track.getTitle().equalsIgnoreCase(title)) {
                        return track;
                    }
                }
            }
        }
        return null;
    }

    // Only add songs to playlists if the song already exists in the media library
    public boolean addSongToPlaylist(String playlistName, String songTitle) {
        Playlist playlist = findPlaylist(playlistName);
        Song existingSong = findSong(songTitle);
        if (playlist == null || existingSong == null) {
            return false;
        }
        return playlist.addSong(existingSong);
    }

    private void printItemsRecursive(ArrayList<? extends Printable> items, int index, int depth) {
        if (index >= items.size()) {
            return;
        }
        items.get(index).printTree(depth);
        printItemsRecursive(items, index + 1, depth);
    }

    public void printAll(int depth) {
        System.out.println("=== Catalog (Singles & Albums) ===");
        printItemsRecursive(mediaItems, 0, depth);
        System.out.println("=== Playlists ===");
        printItemsRecursive(playlists, 0, depth);
    }

    
    // saves content to file in an easily processable way
    public void saveToFile(String filePath) throws IOException {
        try (PrintWriter out = new PrintWriter(new FileWriter(filePath))) {
            for (MediaItem item : mediaItems) {
                if (item instanceof Song) {
                	Song s = (Song) item;
                    out.println("SINGLE|" + s.getTitle() + "|" + s.getArtist() + "|"
                           + s.getDuration() + "|" + s.getReleaseDate());
                } else if (item instanceof Album) {
                    Album a = (Album) item;
                    out.print("ALBUM|" + a.getTitle() + "|" + a.getArtist());
                    for (int i = 0; i < a.getTracks().length; i++) {
                    	Song t = a.getTracks()[i]; 
                        out.print(";" + t.getTitle() + "," + t.getDuration() + "," + (i + 1));
                    }
                    out.println();
                }
            }
            for (Playlist p : playlists) {
                out.print("PLAYLIST|" + p.getName());
                for (Song s : p.getSongs()) {
                    out.print(";" + s.getTitle());
                }
                out.println();
            }
        }
    }

    @Override
    public String toString() {
        return "Library{mediaItems=" + mediaItems.size() + ", playlists=" + playlists.size() + "}";
    }
}
