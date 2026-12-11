package musicSystem;

public class AlbumTrack extends Song {
    private int trackNumber;

    public AlbumTrack(String title, String artist, int durationSeconds, int trackNumber) {
        super(title, artist, durationSeconds);
        this.trackNumber = trackNumber;
    }

    public int getTrackNumber() {
        return trackNumber;
    }

    @Override
    public void printTree(int depth) {
        System.out.println(indent(depth) + "[Track " + trackNumber + "] " + this);
    }

    @Override
    public String toString() {
        return trackNumber + ". " + this;
    }
}