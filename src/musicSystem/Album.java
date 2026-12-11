package musicSystem;

public class Album extends MediaItem {
    private AlbumTrack[] tracks;

    public Album(String title, String artist, AlbumTrack[] tracks) {
        super(title, artist);
        this.tracks = (tracks != null) ? tracks : new AlbumTrack[0];
    }
    
    public Album(String title, String artist, String releaseDate, AlbumTrack[] tracks) {
        super(title, artist, releaseDate);
        this.tracks = (tracks != null) ? tracks : new AlbumTrack[0];
    }

    private static int sumTrackDurations(Song[] tracks) {
        if (tracks == null) {
            return 0;
        }
        int total = 0;
        for (Song track : tracks) {
            if (track != null) {
                total += track.getDuration();
            }
        }
        return total;
    }

    public AlbumTrack[] getTracks() {
        return tracks;
    }

    public int getDuration() {
        return sumTrackDurations(tracks);
    }

    private void printTracksRecursive(int index, int depth) {
        if (index >= tracks.length) {
            return;
        }
        if (tracks[index] != null) {
            tracks[index].printTree(depth);
        }
        printTracksRecursive(index + 1, depth);
    }

    @Override
    public void printTree(int depth) {
        System.out.println(indent(depth) + "[Album] " + this);
        printTracksRecursive(0, depth + 1);
    }

    @Override
    public String toString() {
        return super.toString() + " - " + tracks.length + " tracks ("
                + formatDuration(getDuration()) + ")";
    }
}
