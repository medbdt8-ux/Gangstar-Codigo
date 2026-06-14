package com.google.android.exoplayer2.source;

import android.os.Handler;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.s3;
import i2.u1;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public interface w {

    public interface a {
        w createMediaSource(MediaItem mediaItem);

        int[] getSupportedTypes();

        a setDrmSessionManagerProvider(com.google.android.exoplayer2.drm.r rVar);

        a setLoadErrorHandlingPolicy(com.google.android.exoplayer2.upstream.i iVar);
    }

    public static final class b extends v {
        public b(Object obj) {
            super(obj);
        }

        public b(Object obj, long j10) {
            super(obj, j10);
        }

        @Override // com.google.android.exoplayer2.source.v
        public b copyWithPeriodUid(Object obj) {
            return new b(super.copyWithPeriodUid(obj));
        }

        @Override // com.google.android.exoplayer2.source.v
        public b copyWithWindowSequenceNumber(long j10) {
            return new b(super.copyWithWindowSequenceNumber(j10));
        }

        public b(Object obj, long j10, int i10) {
            super(obj, j10, i10);
        }

        public b(Object obj, int i10, int i11, long j10) {
            super(obj, i10, i11, j10);
        }

        public b(v vVar) {
            super(vVar);
        }
    }

    public interface c {
        void onSourceInfoRefreshed(w wVar, s3 s3Var);
    }

    void addDrmEventListener(Handler handler, com.google.android.exoplayer2.drm.p pVar);

    void addEventListener(Handler handler, d0 d0Var);

    u createPeriod(b bVar, f3.b bVar2, long j10);

    void disable(c cVar);

    void enable(c cVar);

    @Nullable
    default s3 getInitialTimeline() {
        return null;
    }

    MediaItem getMediaItem();

    default boolean isSingleWindow() {
        return true;
    }

    void maybeThrowSourceInfoRefreshError() throws IOException;

    @Deprecated
    default void prepareSource(c cVar, @Nullable f3.r rVar) {
        prepareSource(cVar, rVar, u1.f55202b);
    }

    void prepareSource(c cVar, @Nullable f3.r rVar, u1 u1Var);

    void releasePeriod(u uVar);

    void releaseSource(c cVar);

    void removeDrmEventListener(com.google.android.exoplayer2.drm.p pVar);

    void removeEventListener(d0 d0Var);
}
