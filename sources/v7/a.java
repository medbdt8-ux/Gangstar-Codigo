package v7;

import androidx.annotation.Nullable;
import io.bidmachine.media3.exoplayer.hls.playlist.HlsMultivariantPlaylist;
import io.bidmachine.media3.exoplayer.hls.playlist.HlsPlaylistParser;
import io.bidmachine.media3.exoplayer.upstream.ParsingLoadable;

/* JADX INFO: loaded from: classes9.dex */
public final class a implements e {
    @Override // v7.e
    public ParsingLoadable.a createPlaylistParser() {
        return new HlsPlaylistParser();
    }

    @Override // v7.e
    public ParsingLoadable.a createPlaylistParser(HlsMultivariantPlaylist hlsMultivariantPlaylist, @Nullable io.bidmachine.media3.exoplayer.hls.playlist.c cVar) {
        return new HlsPlaylistParser(hlsMultivariantPlaylist, cVar);
    }
}
