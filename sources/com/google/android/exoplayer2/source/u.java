package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.k3;
import com.google.android.exoplayer2.offline.StreamKey;
import com.google.android.exoplayer2.source.r0;
import java.io.IOException;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface u extends r0 {

    public interface a extends r0.a {
        @Override // com.google.android.exoplayer2.source.r0.a
        /* synthetic */ void onContinueLoadingRequested(r0 r0Var);

        void onPrepared(u uVar);
    }

    @Override // com.google.android.exoplayer2.source.r0
    boolean continueLoading(long j10);

    void discardBuffer(long j10, boolean z10);

    long getAdjustedSeekPositionUs(long j10, k3 k3Var);

    @Override // com.google.android.exoplayer2.source.r0
    long getBufferedPositionUs();

    @Override // com.google.android.exoplayer2.source.r0
    long getNextLoadPositionUs();

    default List<StreamKey> getStreamKeys(List<com.google.android.exoplayer2.trackselection.q> list) {
        return Collections.emptyList();
    }

    b1 getTrackGroups();

    @Override // com.google.android.exoplayer2.source.r0
    boolean isLoading();

    void maybeThrowPrepareError() throws IOException;

    void prepare(a aVar, long j10);

    long readDiscontinuity();

    @Override // com.google.android.exoplayer2.source.r0
    void reevaluateBuffer(long j10);

    long seekToUs(long j10);

    long selectTracks(com.google.android.exoplayer2.trackselection.q[] qVarArr, boolean[] zArr, q0[] q0VarArr, boolean[] zArr2, long j10);
}
