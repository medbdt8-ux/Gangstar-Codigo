package io.odeeo.internal.c0;

import io.odeeo.internal.c0.e0;
import io.odeeo.internal.d.t0;
import java.io.IOException;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public interface r extends e0 {

    public interface a extends e0.a<r> {
        @Override // io.odeeo.internal.c0.e0.a
        /* synthetic */ void onContinueLoadingRequested(e0 e0Var);

        void onPrepared(r rVar);
    }

    @Override // io.odeeo.internal.c0.e0
    boolean continueLoading(long j10);

    void discardBuffer(long j10, boolean z10);

    long getAdjustedSeekPositionUs(long j10, t0 t0Var);

    @Override // io.odeeo.internal.c0.e0
    long getBufferedPositionUs();

    @Override // io.odeeo.internal.c0.e0
    long getNextLoadPositionUs();

    default List<Object> getStreamKeys(List<io.odeeo.internal.p0.d> list) {
        return Collections.emptyList();
    }

    l0 getTrackGroups();

    @Override // io.odeeo.internal.c0.e0
    boolean isLoading();

    void maybeThrowPrepareError() throws IOException;

    void prepare(a aVar, long j10);

    long readDiscontinuity();

    @Override // io.odeeo.internal.c0.e0
    void reevaluateBuffer(long j10);

    long seekToUs(long j10);

    long selectTracks(io.odeeo.internal.p0.d[] dVarArr, boolean[] zArr, d0[] d0VarArr, boolean[] zArr2, long j10);
}
