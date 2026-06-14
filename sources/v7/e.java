package v7;

import androidx.annotation.Nullable;
import io.bidmachine.media3.exoplayer.hls.playlist.HlsMultivariantPlaylist;
import io.bidmachine.media3.exoplayer.upstream.ParsingLoadable;

/* JADX INFO: loaded from: classes9.dex */
public interface e {
    ParsingLoadable.a createPlaylistParser();

    ParsingLoadable.a createPlaylistParser(HlsMultivariantPlaylist hlsMultivariantPlaylist, @Nullable io.bidmachine.media3.exoplayer.hls.playlist.c cVar);
}
