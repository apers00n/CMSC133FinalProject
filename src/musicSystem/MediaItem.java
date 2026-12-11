package musicSystem;

public abstract class MediaItem implements Printable {
    protected String artist;
	protected String title;
	protected String releaseDate;

    public MediaItem(String title, String artist, String releaseDate) {
        this.title = title;
        this.artist = artist;
        this.releaseDate = releaseDate;
    }
    
    public MediaItem(String title, String artist) {
    	this(title,artist, null);
    }

    public String getTitle() {
        return title;
    }
    
    public String getArtist() {
    	return artist;
    }
    
    public String getReleaseDate() {
    	return releaseDate;
    }

    // to indent for recursive printing
    protected String indent(int depth) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < depth; i++) {
            sb.append("  ");
        }
        return sb.toString();
    }

    // to format duration for printing in subclasses
    protected String formatDuration(int totalSeconds) {
        int minutes = totalSeconds / 60;
        int seconds = totalSeconds % 60;
        return String.format("%d:%02d", minutes, seconds);
    }

    @Override
    public String toString() {
        return artist + ": " + title;
    }
}

