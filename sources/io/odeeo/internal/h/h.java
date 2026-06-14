package io.odeeo.internal.h;

import android.os.Looper;
import androidx.annotation.Nullable;
import io.odeeo.internal.h.f;
import io.odeeo.internal.h.g;
import io.odeeo.internal.h.h;

/* JADX INFO: loaded from: classes10.dex */
public interface h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f72286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Deprecated
    public static final h f72287b;

    public class a implements h {
        @Override // io.odeeo.internal.h.h
        @Nullable
        public f acquireSession(Looper looper, @Nullable g.a aVar, io.odeeo.internal.d.t tVar) {
            if (tVar.f71251o == null) {
                return null;
            }
            return new l(new f.a(new t(1), 6001));
        }

        @Override // io.odeeo.internal.h.h
        public int getCryptoType(io.odeeo.internal.d.t tVar) {
            return tVar.f71251o != null ? 1 : 0;
        }

        @Override // io.odeeo.internal.h.h
        public /* bridge */ /* synthetic */ b preacquireSession(Looper looper, @Nullable g.a aVar, io.odeeo.internal.d.t tVar) {
            return super.preacquireSession(looper, aVar, tVar);
        }

        @Override // io.odeeo.internal.h.h
        public /* bridge */ /* synthetic */ void prepare() {
            super.prepare();
        }

        @Override // io.odeeo.internal.h.h
        public /* bridge */ /* synthetic */ void release() {
            super.release();
        }
    }

    public interface b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f72288a = new b() { // from class: gb.o
            @Override // io.odeeo.internal.h.h.b
            public final void release() {
                h.b.a();
            }
        };

        static /* synthetic */ void a() {
        }

        void release();
    }

    static {
        a aVar = new a();
        f72286a = aVar;
        f72287b = aVar;
    }

    @Deprecated
    static h getDummyDrmSessionManager() {
        return f72286a;
    }

    @Nullable
    f acquireSession(Looper looper, @Nullable g.a aVar, io.odeeo.internal.d.t tVar);

    int getCryptoType(io.odeeo.internal.d.t tVar);

    default b preacquireSession(Looper looper, @Nullable g.a aVar, io.odeeo.internal.d.t tVar) {
        return b.f72288a;
    }

    default void prepare() {
    }

    default void release() {
    }
}
