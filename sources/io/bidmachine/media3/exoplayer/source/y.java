package io.bidmachine.media3.exoplayer.source;

import io.bidmachine.media3.common.StreamKey;
import io.bidmachine.media3.exoplayer.l3;
import io.bidmachine.media3.exoplayer.o4;
import io.bidmachine.media3.exoplayer.source.x0;
import java.io.IOException;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public interface y extends x0 {

    public interface a extends x0.a {
        @Override // io.bidmachine.media3.exoplayer.source.x0.a
        /* synthetic */ void onContinueLoadingRequested(x0 x0Var);

        void onPrepared(y yVar);
    }

    @Override // io.bidmachine.media3.exoplayer.source.x0
    boolean continueLoading(l3 l3Var);

    void discardBuffer(long j10, boolean z10);

    long getAdjustedSeekPositionUs(long j10, o4 o4Var);

    @Override // io.bidmachine.media3.exoplayer.source.x0
    long getBufferedPositionUs();

    @Override // io.bidmachine.media3.exoplayer.source.x0
    long getNextLoadPositionUs();

    default List<StreamKey> getStreamKeys(List<io.bidmachine.media3.exoplayer.trackselection.t> list) {
        return Collections.emptyList();
    }

    TrackGroupArray getTrackGroups();

    @Override // io.bidmachine.media3.exoplayer.source.x0
    boolean isLoading();

    void maybeThrowPrepareError() throws IOException;

    void prepare(a aVar, long j10);

    long readDiscontinuity();

    @Override // io.bidmachine.media3.exoplayer.source.x0
    void reevaluateBuffer(long j10);

    long seekToUs(long j10);

    long selectTracks(io.bidmachine.media3.exoplayer.trackselection.t[] tVarArr, boolean[] zArr, w0[] w0VarArr, boolean[] zArr2, long j10);
}
