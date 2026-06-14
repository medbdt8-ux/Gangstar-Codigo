package io.bidmachine.media3.exoplayer.hls.playlist;

import android.net.Uri;
import androidx.annotation.Nullable;
import io.bidmachine.media3.exoplayer.hls.f;
import io.bidmachine.media3.exoplayer.source.h0;
import io.bidmachine.media3.exoplayer.upstream.d;
import java.io.IOException;
import v7.e;

/* JADX INFO: loaded from: classes9.dex */
public interface HlsPlaylistTracker {

    public static final class PlaylistResetException extends IOException {
        public final Uri url;

        public PlaylistResetException(Uri uri) {
            this.url = uri;
        }
    }

    public static final class PlaylistStuckException extends IOException {
        public final Uri url;

        public PlaylistStuckException(Uri uri) {
            this.url = uri;
        }
    }

    public interface a {
        HlsPlaylistTracker createTracker(f fVar, d dVar, e eVar, @Nullable c8.c cVar);
    }

    public interface b {
        void onPlaylistChanged();

        boolean onPlaylistError(Uri uri, d.c cVar, boolean z10);
    }

    public interface c {
        void onPrimaryPlaylistRefreshed(io.bidmachine.media3.exoplayer.hls.playlist.c cVar);
    }

    void addListener(b bVar);

    default void deactivatePlaylistForPlayback(Uri uri) {
    }

    boolean excludeMediaPlaylist(Uri uri, long j10);

    long getInitialStartTimeUs();

    @Nullable
    HlsMultivariantPlaylist getMultivariantPlaylist();

    @Nullable
    io.bidmachine.media3.exoplayer.hls.playlist.c getPlaylistSnapshot(Uri uri, boolean z10);

    boolean isLive();

    boolean isSnapshotValid(Uri uri);

    void maybeThrowPlaylistRefreshError(Uri uri) throws IOException;

    void maybeThrowPrimaryPlaylistRefreshError() throws IOException;

    void refreshPlaylist(Uri uri);

    void removeListener(b bVar);

    void start(Uri uri, h0.a aVar, c cVar);

    void stop();
}
