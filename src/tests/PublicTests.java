package tests;

import static org.junit.Assert.*;
import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;
import musicSystem.*;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)

public class PublicTests {

	@Test
	public void pubAddingMedia() {
		String testName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		StringBuffer resultsBuffer = new StringBuffer();
		Library library = new Library();
		loadMediaData(library);

		resultsBuffer.append(library.toString() + "\n");
		resultsBuffer.append("Found Rehab: " + library.findSong("Rehab") + "\n");
		resultsBuffer.append("Found Bad Guy: " + library.findSong("Bad Guy") + "\n");

		assertTrue(TestingSupport.isResultCorrect(testName, resultsBuffer.toString(), true));
	}

	@Test
	public void pubCreatingAndAddingToPlaylist() {
		String testName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		StringBuffer resultsBuffer = new StringBuffer();
		Library library = new Library();
		loadMediaData(library);

		resultsBuffer.append("Created Late Night Vibes: " + library.createPlaylist("Late Night Vibes") + "\n");
		resultsBuffer.append("Add Back to Black: " + library.addSongToPlaylist("Late Night Vibes", "Back to Black") + "\n");
		resultsBuffer.append("Add When the Party's Over: " + library.addSongToPlaylist("Late Night Vibes", "When the Party's Over") + "\n");
		resultsBuffer.append("Add Diamonds: " + library.addSongToPlaylist("Late Night Vibes", "Diamonds") + "\n");

		Playlist p = library.findPlaylist("Late Night Vibes");
		resultsBuffer.append("Playlist summary: " + p + "\n");

		assertTrue(TestingSupport.isResultCorrect(testName, resultsBuffer.toString(), true));
	}

	@Test
	public void pubRemovingFromPlaylist() {
		String testName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		StringBuffer resultsBuffer = new StringBuffer();
		Library library = new Library();
		loadMediaData(library);

		library.createPlaylist("Rihanna & Amy");
		library.addSongToPlaylist("Rihanna & Amy", "Umbrella");
		library.addSongToPlaylist("Rihanna & Amy", "You Know I'm No Good");

		Playlist p = library.findPlaylist("Rihanna & Amy");
		resultsBuffer.append("Before remove: " + p + "\n");

		boolean removed = p.removeSong("Umbrella");
		resultsBuffer.append("Removed Umbrella: " + removed + "\n");
		resultsBuffer.append("After remove: " + p + "\n");

		assertTrue(TestingSupport.isResultCorrect(testName, resultsBuffer.toString(), true));
	}

	@Test
	public void pubRecursivePrintTree() {
		String testName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		StringBuffer resultsBuffer = new StringBuffer();
		Library library = new Library();
		loadMediaData(library);

		library.createPlaylist("Study Mix");
		library.addSongToPlaylist("Study Mix", "Bad Guy");
		library.addSongToPlaylist("Study Mix", "Love Is a Losing Game");

		Single s = new Single("Rehab", "Amy Winehouse", 214, "2006-10-23");
		resultsBuffer.append("Single toString: " + s + "\n");
		resultsBuffer.append("Album count in library: " + library.toString() + "\n");
		resultsBuffer.append("Playlist count: " + library.findPlaylist("Study Mix").getSongs().size() + "\n");

		library.printAll(0);

		assertTrue(TestingSupport.isResultCorrect(testName, resultsBuffer.toString(), true));
	}

	// support methods
	private static void loadMediaData(Library library) {
		library.addMedia(new Single("Rehab", "Amy Winehouse", 214, "2006-10-23"));
		library.addMedia(new Single("Bury a Friend", "Billie Eilish", 193, "2019-01-30"));
		library.addMedia(new Single("Umbrella", "Rihanna", 276, "2007-03-29"));
		library.addMedia(new Single("Diamonds", "Rihanna", 225, "2012-09-26"));

		Song[] amyTracks = {
			new Song("Rehab", "Amy Winehouse", 214),
			new Song("You Know I'm No Good", "Amy Winehouse", 257),
			new Song("Back to Black", "Amy Winehouse", 241),
			new Song("Love Is a Losing Game", "Amy Winehouse", 155)
		};
		library.addMedia(new Album("Back to Black", "Amy Winehouse", "2006-10-27", amyTracks));

		Song[] billieTracks = {
			new Song("Bad Guy", "Billie Eilish", 194),
			new Song("Xanny", "Billie Eilish", 244),
			new Song("When the Party's Over", "Billie Eilish", 196)
		};
		library.addMedia(new Album("WHEN WE ALL FALL ASLEEP, WHERE DO WE GO?", "Billie Eilish", "2019-03-29", billieTracks));
	}
}
