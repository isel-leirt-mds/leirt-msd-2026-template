package pt.isel.mpd.music_stand.async.utils;

import pt.isel.mpd.music_stand.async.MusicStandServiceAsync;
import pt.isel.mpd.music_stand.async.model.Album;
import pt.isel.mpd.music_stand.async.model.Artist;

import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

import static pt.isel.mpd.utils.resources.BuildUtils.TODO;

public class MusicStandQueries {

    /**
     * Returns a CompletableFuture<Integer> that represents the total duration
     * of the tracks of the album with name "albumName"
     * given the album owner artist "artist"
     *
     * @param artist      instance of Artist that is the album creator.
     * @param albumName   excert of the name of the album to process
     * @param nAlbumPages total of albums pages necessary to retrieve the album
     * @return
     */
    public static CompletableFuture<Integer> getAlbumDuration(
            Artist artist,
            String albumName,
            int nAlbumPages) {

         TODO("getAlbumDuration");
         return null;
    }


    /**
     * Returns the CompletableFuture<Stream<String>> with the mbids
     * of artists whose name contains "artistName" and are associated with genre "genre"
     * @param srv
     * @param artistName
     * @param genre
     * @param nPages
     * @return
     */
    public static CompletableFuture<Stream<String>>
    getMBidsOfArtistsWithGenre(
            MusicStandServiceAsync srv,
            String artistName,
            String genre,
            int nPages) {
        TODO("getMBidsOfArtistsWithGenre");
        return null;

    }

    /**
     * returns the  CompletableFuture<Stream<Album>> with
     * all albums with name containing "albumTemplate" of artists whose names contains "artistTemplate"
     * @param srv
     * @param artistTemplate    name of artists to search albums
     * @param albumTemplate     name of albums to get
     * @param nPages            pages of artist and artist albums to retrieve
     * @return                  the completable future with a stream of all retrieved albums
     */
    public static CompletableFuture<Stream<Album>>
    getAlbumsOfArtists(
            MusicStandServiceAsync srv,
            String artistTemplate,
            String albumTemplate,
            int nPages) {

        TODO("getAlbumsOfArtists");
        return null;

    }
}
