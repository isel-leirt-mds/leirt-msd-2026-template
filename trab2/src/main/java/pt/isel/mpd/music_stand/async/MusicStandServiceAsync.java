
package pt.isel.mpd.music_stand.async;

import pt.isel.mpd.music_stand.async.dto.*;
import pt.isel.mpd.music_stand.async.model.*;
import pt.isel.mpd.music_stand.async.utils.requests.HttpAsyncRequest;

import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

import static pt.isel.mpd.utils.resources.BuildUtils.TODO;


public class MusicStandServiceAsync {
    
    final LastFmWebApiAsync api;
    
    public MusicStandServiceAsync(LastFmWebApiAsync api) {
        this.api = api;
    }
    
    public MusicStandServiceAsync() {
        this(new LastFmWebApiAsync(new HttpAsyncRequest()));
    }

    /**
     * Todas as páginas deverão ser obtidas em paralelo
     * usando as  thenCombine ou  allOf dos CompletableFuture
     * @param name   nome dos artistas a pesquisar
     * @param nPages total de páginas a obter
     * @return
     */
    public CompletableFuture<Stream<Artist>> searchArtist(String name, int nPages) {
        TODO("searchArtist");
        return CompletableFuture.completedFuture(Stream.empty());
    }

    /**
     * Todas as páginas deverão ser obtidas em paralelo
     * usando as  thenCombine ou  allOf dos CompletableFuture
     * @param artistMbid   id do artista cujos albums se pretendem obter
     * @param nPages total de páginas a obter
     * @return
     */
    public CompletableFuture<Stream<Album>> getAlbums(String artistMbid, int nPages) {
        TODO("getAlbums");
        return CompletableFuture.completedFuture(Stream.empty());
    }

    
    private CompletableFuture<Stream<Track>> getAlbumTracks(String albumMbid) {
        TODO("getAlbumTracks");
        return null;
    }
    
    
    public CompletableFuture<ArtistDetail> getArtistDetail(String artistMbid) {
        TODO("getArtistDetail");
        return null;
    }
    
    
    private Artist dtoToArtist(ArtistDto dto) {
        TODO("dtoToArtist");
        return null;
    }
    
    private Album dtoToAlbum(AlbumDto dto) {
        TODO("dtoToAlbum");
        return null;
    }
    
    private Track dtoToTrack(TrackDto dto) {
        TODO("dtoToTrack");
        return null;
    }
}