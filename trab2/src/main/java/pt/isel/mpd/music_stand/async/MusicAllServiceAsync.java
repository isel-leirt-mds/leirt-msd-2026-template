
package pt.isel.mpd.music_stand.async;

import pt.isel.mpd.music_stand.async.dto.*;
import pt.isel.mpd.music_stand.async.model.*;
import pt.isel.mpd.music_stand.async.utils.requests.HttpAsyncRequest;

import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

import static pt.isel.mpd.utils.resources.BuildUtils.TODO;


public class MusicAllServiceAsync {
    
    final LastfmWebApiAsync api;
    
    public MusicAllServiceAsync(LastfmWebApiAsync api) {
        this.api = api;
    }
    
    public MusicAllServiceAsync() {
        this(new LastfmWebApiAsync(new HttpAsyncRequest()));
    }
    
    
    public CompletableFuture<Stream<Artist>> searchArtist(String name, int nPages) {
        TODO("searchArtist");
        return CompletableFuture.completedFuture(Stream.empty());
    }
    
    public CompletableFuture<Stream<Album>> getAlbums(String name, int nPages) {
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