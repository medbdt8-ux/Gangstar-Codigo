package io.odeeo.internal.c0;

import android.os.Handler;
import androidx.annotation.Nullable;
import io.odeeo.internal.d.y0;
import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public interface t {

    public static final class a extends s {
        public a(Object obj) {
            super(obj);
        }

        public a(Object obj, long j10) {
            super(obj, j10);
        }

        @Override // io.odeeo.internal.c0.s
        public a copyWithPeriodUid(Object obj) {
            return new a(super.copyWithPeriodUid(obj));
        }

        @Override // io.odeeo.internal.c0.s
        public a copyWithWindowSequenceNumber(long j10) {
            return new a(super.copyWithWindowSequenceNumber(j10));
        }

        public a(Object obj, long j10, int i10) {
            super(obj, j10, i10);
        }

        public a(Object obj, int i10, int i11, long j10) {
            super(obj, i10, i11, j10);
        }

        public a(s sVar) {
            super(sVar);
        }
    }

    public interface b {
        void onSourceInfoRefreshed(t tVar, y0 y0Var);
    }

    void addDrmEventListener(Handler handler, io.odeeo.internal.h.g gVar);

    void addEventListener(Handler handler, u uVar);

    r createPeriod(a aVar, io.odeeo.internal.r0.b bVar, long j10);

    void disable(b bVar);

    void enable(b bVar);

    @Nullable
    default y0 getInitialTimeline() {
        return null;
    }

    io.odeeo.internal.d.z getMediaItem();

    default boolean isSingleWindow() {
        return true;
    }

    void maybeThrowSourceInfoRefreshError() throws IOException;

    void prepareSource(b bVar, @Nullable io.odeeo.internal.r0.b0 b0Var);

    void releasePeriod(r rVar);

    void releaseSource(b bVar);

    void removeDrmEventListener(io.odeeo.internal.h.g gVar);

    void removeEventListener(u uVar);
}
