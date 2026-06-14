package io.bidmachine.media3.exoplayer.drm;

import android.os.Looper;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.exoplayer.drm.DrmSession;
import io.bidmachine.media3.exoplayer.drm.p;
import io.bidmachine.media3.exoplayer.drm.q;
import r7.b2;

/* JADX INFO: loaded from: classes9.dex */
public interface q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q f59325a = new a();

    public interface b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f59326a = new b() { // from class: io.bidmachine.media3.exoplayer.drm.r
            @Override // io.bidmachine.media3.exoplayer.drm.q.b
            public final void release() {
                q.b.lambda$static$0();
            }
        };

        /* JADX INFO: Access modifiers changed from: private */
        static /* synthetic */ void lambda$static$0() {
        }

        void release();
    }

    @Nullable
    DrmSession acquireSession(@Nullable p.a aVar, Format format);

    int getCryptoType(Format format);

    default b preacquireSession(@Nullable p.a aVar, Format format) {
        return b.f59326a;
    }

    default void prepare() {
    }

    default void release() {
    }

    void setPlayer(Looper looper, b2 b2Var);

    class a implements q {
        a() {
        }

        @Override // io.bidmachine.media3.exoplayer.drm.q
        @Nullable
        public DrmSession acquireSession(@Nullable p.a aVar, Format format) {
            if (format.f57313s == null) {
                return null;
            }
            return new t(new DrmSession.DrmSessionException(new UnsupportedDrmException(1), 6001));
        }

        @Override // io.bidmachine.media3.exoplayer.drm.q
        public int getCryptoType(Format format) {
            return format.f57313s != null ? 1 : 0;
        }

        @Override // io.bidmachine.media3.exoplayer.drm.q
        public /* bridge */ /* synthetic */ b preacquireSession(@Nullable p.a aVar, Format format) {
            return super.preacquireSession(aVar, format);
        }

        @Override // io.bidmachine.media3.exoplayer.drm.q
        public /* bridge */ /* synthetic */ void prepare() {
            super.prepare();
        }

        @Override // io.bidmachine.media3.exoplayer.drm.q
        public /* bridge */ /* synthetic */ void release() {
            super.release();
        }

        @Override // io.bidmachine.media3.exoplayer.drm.q
        public void setPlayer(Looper looper, b2 b2Var) {
        }
    }
}
