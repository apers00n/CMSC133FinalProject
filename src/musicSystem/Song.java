package musicSystem;

public class Song extends MediaItem {
    protected int durationSeconds; // So subclasses can access it but keeps it private in general

    public Song(String title, String artist, int durationSeconds) {
        super(title, artist);
        this.durationSeconds = Math.max(0, durationSeconds);
    }

    public int getDuration() {
        return durationSeconds;
    }
    
    @Override
    public void printTree(int depth) {
        System.out.println(indent(depth) + "[Track] " + this);
    }

    @Override
    public String toString() {
        return title + "(" + formatDuration(durationSeconds) + ")";
    }
}
