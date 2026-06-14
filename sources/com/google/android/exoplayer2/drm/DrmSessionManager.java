package com.google.android.exoplayer2.drm;

import android.os.Looper;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.drm.DrmSessionManager;
import com.google.android.exoplayer2.drm.p;
import i2.u1;

/* JADX INFO: loaded from: classes5.dex */
public interface DrmSessionManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final DrmSessionManager f21866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final DrmSessionManager f21867b;

    public interface b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f21868a = new b() { // from class: com.google.android.exoplayer2.drm.q
            @Override // com.google.android.exoplayer2.drm.DrmSessionManager.b
            public final void release() {
                DrmSessionManager.b.lambda$static$0();
            }
        };

        /* JADX INFO: Access modifiers changed from: private */
        static /* synthetic */ void lambda$static$0() {
        }

        void release();
    }

    static {
        a aVar = new a();
        f21866a = aVar;
        f21867b = aVar;
    }

    @Deprecated
    static DrmSessionManager getDummyDrmSessionManager() {
        return f21866a;
    }

    @Nullable
    DrmSession acquireSession(@Nullable p.a aVar, Format format);

    int getCryptoType(Format format);

    default b preacquireSession(@Nullable p.a aVar, Format format) {
        return b.f21868a;
    }

    default void prepare() {
    }

    default void release() {
    }

    void setPlayer(Looper looper, u1 u1Var);

    class a implements DrmSessionManager {
        a() {
        }

        @Override // com.google.android.exoplayer2.drm.DrmSessionManager
        @Nullable
        public DrmSession acquireSession(@Nullable p.a aVar, Format format) {
            if (format.f21101p == null) {
                return null;
            }
            return new s(new DrmSession.DrmSessionException(new UnsupportedDrmException(1), 6001));
        }

        @Override // com.google.android.exoplayer2.drm.DrmSessionManager
        public int getCryptoType(Format format) {
            return format.f21101p != null ? 1 : 0;
        }

        @Override // com.google.android.exoplayer2.drm.DrmSessionManager
        public /* bridge */ /* synthetic */ b preacquireSession(@Nullable p.a aVar, Format format) {
            return super.preacquireSession(aVar, format);
        }

        @Override // com.google.android.exoplayer2.drm.DrmSessionManager
        public /* bridge */ /* synthetic */ void prepare() {
            super.prepare();
        }

        @Override // com.google.android.exoplayer2.drm.DrmSessionManager
        public /* bridge */ /* synthetic */ void release() {
            super.release();
        }

        @Override // com.google.android.exoplayer2.drm.DrmSessionManager
        public void setPlayer(Looper looper, u1 u1Var) {
        }
    }
}
