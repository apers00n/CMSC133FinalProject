package musicSystem;

public class Single extends Song {
	
    public Single(String title, String artist, int durationSeconds, String releaseDate) {
        super(title, artist, durationSeconds);
        this.releaseDate = releaseDate;
    }

    @Override
    public void printTree(int depth) {
        System.out.println(indent(depth) + "[Single] " + this);
    }

    @Override
    public String toString() {
        return super.toString() + " [Released: " + releaseDate + "]";
    }
}
