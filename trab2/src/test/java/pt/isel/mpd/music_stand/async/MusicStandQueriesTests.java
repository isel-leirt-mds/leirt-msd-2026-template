package pt.isel.mpd.music_stand.async;

import org.junit.jupiter.api.Test;
import pt.isel.mpd.music_stand.async.utils.requests.CountAsyncRequest;
import pt.isel.mpd.music_stand.async.utils.requests.HttpAsyncRequest;

import static java.lang.IO.println;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static pt.isel.mpd.music_stand.async.utils.MusicStandQueries.*;

public class MusicStandQueriesTests {

    @Test
    public void getDurationOfLastAlbumOfBillieEilish() {
        var countRequest = new CountAsyncRequest(
                new HttpAsyncRequest()
        );

        var service = new MusicStandServiceAsync(
                new LastFmWebApiAsync(countRequest)
        );

        var billie = service.searchArtist("Billie+Eilish", 1)
                .thenApply(artists -> artists.filter(a ->
                        a.getName().equalsIgnoreCase("Billie Eilish"))
                        .findFirst().get())
                .join();

        var duration = getAlbumDuration(
                billie,
                "HIT ME HARD AND SOFT",
                1).join();

        assertEquals(3, countRequest.getCount());
        assertEquals(2598, duration);

    }

    @Test
    public void getArtistsNamedPinkWithRockGenreTests() {
        var countRequest = new CountAsyncRequest(
                new HttpAsyncRequest()
        );

        var service = new MusicStandServiceAsync(
                new LastFmWebApiAsync(countRequest)
        );
        var nPages = 1;

        var artists = service.searchArtist("Pink", nPages).join();

        var genreMBids = getMBidsOfArtistsWithGenre(
                service,
                "Pink",
                "rock",
                nPages)
                .join()
                .toList();

        assertEquals(5, genreMBids.size());
        genreMBids.forEach(IO::println);

        artists.filter(a -> genreMBids.stream().anyMatch(a.getMbid()::equals))
                .forEach(a -> println(a.getName()));

        assertEquals(21, countRequest.getCount());
    }


    @Test
    public void getAllAlbumsContainDarkFromArtistsLeonard() {
        var countRequest = new CountAsyncRequest(
                new HttpAsyncRequest()
        );

        var service = new MusicStandServiceAsync(
                new LastFmWebApiAsync(countRequest)
        );

        int nPages = 2;

        var albums = getAlbumsOfArtists(
                service,
                "Leonard",
                "Dark",
                nPages).join().toList();

        assertEquals(86,countRequest.getCount());
        assertEquals(8, albums.size());
    }
}
