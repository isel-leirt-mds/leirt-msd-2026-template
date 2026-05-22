package pt.isel.mpd.music_stand.async.model;

import java.util.List;

import static pt.isel.mpd.utils.resources.PrintUtils.EOL;

public class ArtistDetail {
    private  String artistMbid;

    private  List<String> similarArtists;
    private  List<String> genres;
    private  String bio;

    public ArtistDetail(String artistMBid,
                        List<String> similarArtists,
                        List<String> genres,
                        String bio) {
        this.artistMbid = artistMBid;
        this.bio = bio;
        this.similarArtists = similarArtists;
        this.genres = genres;
    }

    public String getArtistMBid() { return artistMbid; }
    public List<String> getSimilarArtists() {
        return similarArtists;
    }

    public List<String> getGenres() {
        return genres;
    }

    public String getBioSummary() {
        return bio;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("similar:");
        sb.append(EOL);

        sb.append(similarArtists);
        sb.append(EOL);

        sb.append("genres: ");
        sb.append(genres);
        sb.append(EOL);
        sb.append(bio);
        sb.append(EOL);
        return sb.toString();
    }
}
