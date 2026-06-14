package a8;

import io.bidmachine.media3.exoplayer.l3;
import io.bidmachine.media3.exoplayer.o4;
import io.bidmachine.media3.exoplayer.upstream.d;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public interface i {
    long getAdjustedSeekPositionUs(long j10, o4 o4Var);

    void getNextChunk(l3 l3Var, long j10, List<? extends m> list, g gVar);

    int getPreferredQueueSize(long j10, List<? extends m> list);

    void maybeThrowError() throws IOException;

    void onChunkLoadCompleted(e eVar);

    boolean onChunkLoadError(e eVar, boolean z10, d.c cVar, io.bidmachine.media3.exoplayer.upstream.d dVar);

    void release();

    boolean shouldCancelLoad(long j10, e eVar, List<? extends m> list);
}
