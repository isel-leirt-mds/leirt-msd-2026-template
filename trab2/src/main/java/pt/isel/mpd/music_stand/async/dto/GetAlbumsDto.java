package pt.isel.mpd.music_stand.async.dto;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class GetAlbumsDto {

    @SerializedName("topalbums")
    private AlbumsDto topAlbums;

    public List<AlbumDto> getAlbums() { return topAlbums.getAlbums(); }

}
