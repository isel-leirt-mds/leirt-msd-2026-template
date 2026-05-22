/*
 * GNU General Public License v3.0
 *
 * Copyright (c) 2019, Miguel Gamboa (gamboa.pt)
 *
 *   All rights granted under this License are granted for the term of
 * copyright on the Program, and are irrevocable provided the stated
 * conditions are met.  This License explicitly affirms your unlimited
 * permission to run the unmodified Program.  The output from running a
 * covered work is covered by this License only if the output, given its
 * content, constitutes a covered work.  This License acknowledges your
 * rights of fair use or other equivalent, as provided by copyright law.
 *
 *   You may make, run and propagate covered works that you do not
 * convey, without conditions so long as your license otherwise remains
 * in force.  You may convey covered works to others for the sole purpose
 * of having them make modifications exclusively for you, or provide you
 * with facilities for running those works, provided that you comply with
 * the terms of this License in conveying all material for which you do
 * not control copyright.  Those thus making or running the covered works
 * for you must do so exclusively on your behalf, under your direction
 * and control, on terms that prohibit them from making any copies of
 * your copyrighted material outside their relationship with you.
 *
 *   Conveying under any other circumstances is permitted solely under
 * the conditions stated below.  Sublicensing is not allowed; section 10
 * makes it unnecessary.
 *
 */

package pt.isel.mpd.music_stand.async;


import org.junit.jupiter.api.Test;
import pt.isel.mpd.music_stand.async.dto.AlbumDto;
import pt.isel.mpd.music_stand.async.dto.ArtistDto;
import pt.isel.mpd.music_stand.async.dto.TrackDto;
import pt.isel.mpd.music_stand.async.utils.requests.CountAsyncRequest;
import pt.isel.mpd.music_stand.async.utils.requests.HttpAsyncRequest;

import java.util.List;
import java.util.stream.Stream;

import static java.lang.IO.println;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;


public class LastFmWebApiAsyncTests {


    @Test
    public void searchForArtistsNamedDavid(){
        var countReq = new CountAsyncRequest(new HttpAsyncRequest());
        LastFmWebApiAsync api = new LastFmWebApiAsync(countReq);
        var artists =
                api.searchArtist("David+Bowie", 1)
                .thenCombine(api.searchArtist("David+Bowie", 2),
                        (l1,l2) -> Stream.concat(l1.stream(),l2.stream()).toList())
                .join();

        assertEquals(2, countReq.getCount() );
        assertTrue(artists.size() == 17 || artists.size() == 18);
        String name = artists.get(0).getName();
        assertEquals("David Bowie", name);
    }

    @Test
    public void stingAndFerryArtistDetails(){
        var countReq = new CountAsyncRequest(new HttpAsyncRequest());
        LastFmWebApiAsync api = new LastFmWebApiAsync(countReq);
        var davidBowieMbid = "5441c29d-3602-4898-b1a1-b77fa23b8e50";
        var stingMBid = "7944ed53-2a58-4035-9b93-140a71e41c34";
        var details =
                api.getArtistDetail(stingMBid)
                .thenCombine(  api.getArtistDetail(davidBowieMbid), (a1,a2) -> List.of(a1,a2))
                .join();
        var allTags =
                Stream.concat(
                        details.get(0).getGenres().stream(),
                        details.get(1).getGenres().stream()
                )
                .distinct()
                .toList();
        assertEquals(2, details.size());
        assertEquals(2, countReq.getCount());
        var expected = List.of("rock", "pop", "classic rock", "british",
                "singer-songwriter", "glam rock", "80s", "alternative");
        assertEquals(expected, allTags);
        println(allTags);
    }

    @Test
    public void getRosaliaAndTravisScottAlbumTracks() {
        var albumMbid = "bff81614-33ee-4205-ab1b-f5c6e917f07f";
        var countrequest = new CountAsyncRequest(new HttpAsyncRequest());
        var api = new LastFmWebApiAsync(countrequest);

        var albumTracks =  api.getAlbumTracks(albumMbid).join();
        assertEquals(2, countrequest.getCount());
        assertEquals(1, albumTracks.size());
        albumTracks.forEach(IO::println);
    }

    public void getTopAlbumsFromMuse(){
        LastFmWebApiAsync api = new LastFmWebApiAsync(new HttpAsyncRequest());
        List<ArtistDto> artists = api.searchArtist("muse", 1).join();
        assertTrue(artists.size() > 0, "list must not be empty");
        String mbid = artists.get(0).getMbid();
        List<AlbumDto>  albums = api.getAlbums(mbid, 1).join();
        assertEquals("Black Holes and Revelations", albums.get(0).getName());
    }

    
    @Test
    public void getStarlightFromBlackHolesAlbumOfMuse(){
        LastFmWebApiAsync api = new LastFmWebApiAsync(new HttpAsyncRequest());
        List<ArtistDto> artists = api.searchArtist("muse", 1).join();
        assertTrue(artists.size() > 0, "list must not be empty");
        String mbid = artists.get(0).getMbid();
        AlbumDto album = api.getAlbums(mbid, 1).join().get(0);
        TrackDto track = api.getAlbumTracks(album.getMbid()).join().get(1);
        assertEquals("Starlight", track.getName());

    }
    
}
