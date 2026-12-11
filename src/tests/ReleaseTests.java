package tests;

import static org.junit.Assert.*;
import java.io.IOException;
import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;
import musicSystem.*;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class ReleaseTests {

	@Test
	public void relRejectMissingSongAndDuplicatePlaylist() {
		String testName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		StringBuffer resultsBuffer = new StringBuffer();
		Library library = new Library();

		resultsBuffer.append("Create blank: " + library.createPlaylist("   ") + "\n");
		resultsBuffer.append("Create valid: " + library.createPlaylist("Favorites") + "\n");
		resultsBuffer.append("Create duplicate: " + library.createPlaylist("favorites") + "\n");
		resultsBuffer.append("Add missing song: " + library.addSongToPlaylist("Favorites", "Does Not Exist") + "\n");

		assertTrue(TestingSupport.isResultCorrect(testName, resultsBuffer.toString(), true));
	}

	@Test
	public void relRejectDuplicateSongAndInvalidMedia() {
		String testName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		StringBuffer resultsBuffer = new StringBuffer();
		Library library = new Library();

		library.addMedia(null);
		library.addMedia(new Song("Unwrapped Song", "Rihanna", 180));
		resultsBuffer.append("After invalid media: " + library.toString() + "\n");

		library.addMedia(new Single("Diamonds", "Rihanna", 225, "2012-09-26"));
		library.createPlaylist("Rihanna Mix");
		resultsBuffer.append("First add Diamonds: " + library.addSongToPlaylist("Rihanna Mix", "Diamonds") + "\n");
		resultsBuffer.append("Duplicate add Diamonds: " + library.addSongToPlaylist("Rihanna Mix", "Diamonds") + "\n");
		resultsBuffer.append("Playlist after duplicate attempt: " + library.findPlaylist("Rihanna Mix") + "\n");

		assertTrue(TestingSupport.isResultCorrect(testName, resultsBuffer.toString(), true));
	}

	@Test
	public void relEdgeDurationsAndNullAlbumTracks() {
		String testName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		StringBuffer resultsBuffer = new StringBuffer();
		Song negSong = new Song("Edge Track", "Billie Eilish", -15);
		Album nullTracksAlbum = new Album("Null Tracks", "Amy Winehouse", null);
		Album emptyTracksAlbum = new Album("Empty Tracks", "Rihanna", new Song[0]);

		resultsBuffer.append("Negative duration clamped: " + negSong.getDuration() + "\n");
		resultsBuffer.append("Null tracks album duration: " + nullTracksAlbum.getDuration() + "\n");
		resultsBuffer.append("Empty tracks album duration: " + emptyTracksAlbum.getDuration() + "\n");

		assertTrue(TestingSupport.isResultCorrect(testName, resultsBuffer.toString(), true));
	}

	@Test
	public void relSaveFileInvalidPath() {
		String testName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		StringBuffer resultsBuffer = new StringBuffer();
		Library library = new Library();
		library.addMedia(new Single("Umbrella", "Rihanna", 276, "2007-03-29"));

		boolean threw = false;
		try {
			library.saveToFile("/nonexistent_dir_check/test_out.txt");
		} catch (IOException e) {
			threw = true;
		}
		resultsBuffer.append("Threw IOException on bad path: " + threw + "\n");

		assertTrue(TestingSupport.isResultCorrect(testName, resultsBuffer.toString(), true));
	}
}
