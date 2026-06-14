package v7;

import androidx.annotation.Nullable;
import io.bidmachine.media3.common.StreamKey;
import io.bidmachine.media3.exoplayer.hls.playlist.HlsMultivariantPlaylist;
import io.bidmachine.media3.exoplayer.offline.v;
import io.bidmachine.media3.exoplayer.upstream.ParsingLoadable;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class c implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f82863a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f82864b;

    public c(e eVar, List<StreamKey> list) {
        this.f82863a = eVar;
        this.f82864b = list;
    }

    @Override // v7.e
    public ParsingLoadable.a createPlaylistParser() {
        return new v(this.f82863a.createPlaylistParser(), this.f82864b);
    }

    @Override // v7.e
    public ParsingLoadable.a createPlaylistParser(HlsMultivariantPlaylist hlsMultivariantPlaylist, @Nullable io.bidmachine.media3.exoplayer.hls.playlist.c cVar) {
        return new v(this.f82863a.createPlaylistParser(hlsMultivariantPlaylist, cVar), this.f82864b);
    }
}
