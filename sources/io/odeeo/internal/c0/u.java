package io.odeeo.internal.c0;

import android.os.Handler;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import io.odeeo.internal.c0.t;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes10.dex */
public interface u {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f70669a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final t.a f70670b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final CopyOnWriteArrayList<C0945a> f70671c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f70672d;

        /* JADX INFO: renamed from: io.odeeo.internal.c0.u$a$a, reason: collision with other inner class name */
        public static final class C0945a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public Handler f70673a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public u f70674b;

            public C0945a(Handler handler, u uVar) {
                this.f70673a = handler;
                this.f70674b = uVar;
            }
        }

        public a() {
            this(new CopyOnWriteArrayList(), 0, null, 0L);
        }

        public void addEventListener(Handler handler, u uVar) {
            io.odeeo.internal.s0.a.checkNotNull(handler);
            io.odeeo.internal.s0.a.checkNotNull(uVar);
            this.f70671c.add(new C0945a(handler, uVar));
        }

        public void downstreamFormatChanged(int i10, @Nullable io.odeeo.internal.d.t tVar, int i11, @Nullable Object obj, long j10) {
            downstreamFormatChanged(new q(1, i10, tVar, i11, obj, a(j10), -9223372036854775807L));
        }

        public void loadCanceled(n nVar, int i10) {
            loadCanceled(nVar, i10, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        }

        public void loadCompleted(n nVar, int i10) {
            loadCompleted(nVar, i10, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        }

        public void loadError(n nVar, int i10, IOException iOException, boolean z10) {
            loadError(nVar, i10, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, iOException, z10);
        }

        public void loadStarted(n nVar, int i10) {
            loadStarted(nVar, i10, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        }

        public void removeEventListener(u uVar) {
            for (C0945a c0945a : this.f70671c) {
                if (c0945a.f70674b == uVar) {
                    this.f70671c.remove(c0945a);
                }
            }
        }

        public void upstreamDiscarded(int i10, long j10, long j11) {
            upstreamDiscarded(new q(1, i10, null, 3, null, a(j10), a(j11)));
        }

        @CheckResult
        public a withParameters(int i10, @Nullable t.a aVar, long j10) {
            return new a(this.f70671c, i10, aVar, j10);
        }

        public a(CopyOnWriteArrayList<C0945a> copyOnWriteArrayList, int i10, @Nullable t.a aVar, long j10) {
            this.f70671c = copyOnWriteArrayList;
            this.f70669a = i10;
            this.f70670b = aVar;
            this.f70672d = j10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(u uVar, n nVar, q qVar) {
            uVar.onLoadCanceled(this.f70669a, this.f70670b, nVar, qVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(u uVar, n nVar, q qVar) {
            uVar.onLoadCompleted(this.f70669a, this.f70670b, nVar, qVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c(u uVar, n nVar, q qVar) {
            uVar.onLoadStarted(this.f70669a, this.f70670b, nVar, qVar);
        }

        public void loadCanceled(n nVar, int i10, int i11, @Nullable io.odeeo.internal.d.t tVar, int i12, @Nullable Object obj, long j10, long j11) {
            loadCanceled(nVar, new q(i10, i11, tVar, i12, obj, a(j10), a(j11)));
        }

        public void loadCompleted(n nVar, int i10, int i11, @Nullable io.odeeo.internal.d.t tVar, int i12, @Nullable Object obj, long j10, long j11) {
            loadCompleted(nVar, new q(i10, i11, tVar, i12, obj, a(j10), a(j11)));
        }

        public void loadError(n nVar, int i10, int i11, @Nullable io.odeeo.internal.d.t tVar, int i12, @Nullable Object obj, long j10, long j11, IOException iOException, boolean z10) {
            loadError(nVar, new q(i10, i11, tVar, i12, obj, a(j10), a(j11)), iOException, z10);
        }

        public void loadStarted(n nVar, int i10, int i11, @Nullable io.odeeo.internal.d.t tVar, int i12, @Nullable Object obj, long j10, long j11) {
            loadStarted(nVar, new q(i10, i11, tVar, i12, obj, a(j10), a(j11)));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(u uVar, n nVar, q qVar, IOException iOException, boolean z10) {
            uVar.onLoadError(this.f70669a, this.f70670b, nVar, qVar, iOException, z10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(u uVar, t.a aVar, q qVar) {
            uVar.onUpstreamDiscarded(this.f70669a, aVar, qVar);
        }

        public void downstreamFormatChanged(final q qVar) {
            for (C0945a c0945a : this.f70671c) {
                final u uVar = c0945a.f70674b;
                io.odeeo.internal.s0.g0.postOrRun(c0945a.f70673a, new Runnable() { // from class: ya.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f83424a.a(uVar, qVar);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(u uVar, q qVar) {
            uVar.onDownstreamFormatChanged(this.f70669a, this.f70670b, qVar);
        }

        public void upstreamDiscarded(final q qVar) {
            final t.a aVar = (t.a) io.odeeo.internal.s0.a.checkNotNull(this.f70670b);
            for (C0945a c0945a : this.f70671c) {
                final u uVar = c0945a.f70674b;
                io.odeeo.internal.s0.g0.postOrRun(c0945a.f70673a, new Runnable() { // from class: ya.s
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f83435a.a(uVar, aVar, qVar);
                    }
                });
            }
        }

        public final long a(long j10) {
            long jUsToMs = io.odeeo.internal.s0.g0.usToMs(j10);
            if (jUsToMs == -9223372036854775807L) {
                return -9223372036854775807L;
            }
            return this.f70672d + jUsToMs;
        }

        public void loadCanceled(final n nVar, final q qVar) {
            for (C0945a c0945a : this.f70671c) {
                final u uVar = c0945a.f70674b;
                io.odeeo.internal.s0.g0.postOrRun(c0945a.f70673a, new Runnable() { // from class: ya.q
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f83427a.a(uVar, nVar, qVar);
                    }
                });
            }
        }

        public void loadCompleted(final n nVar, final q qVar) {
            for (C0945a c0945a : this.f70671c) {
                final u uVar = c0945a.f70674b;
                io.odeeo.internal.s0.g0.postOrRun(c0945a.f70673a, new Runnable() { // from class: ya.o
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f83420a.b(uVar, nVar, qVar);
                    }
                });
            }
        }

        public void loadError(final n nVar, final q qVar, final IOException iOException, final boolean z10) {
            for (C0945a c0945a : this.f70671c) {
                final u uVar = c0945a.f70674b;
                io.odeeo.internal.s0.g0.postOrRun(c0945a.f70673a, new Runnable() { // from class: ya.t
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f83439a.a(uVar, nVar, qVar, iOException, z10);
                    }
                });
            }
        }

        public void loadStarted(final n nVar, final q qVar) {
            for (C0945a c0945a : this.f70671c) {
                final u uVar = c0945a.f70674b;
                io.odeeo.internal.s0.g0.postOrRun(c0945a.f70673a, new Runnable() { // from class: ya.r
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f83431a.c(uVar, nVar, qVar);
                    }
                });
            }
        }
    }

    default void onDownstreamFormatChanged(int i10, @Nullable t.a aVar, q qVar) {
    }

    default void onLoadCanceled(int i10, @Nullable t.a aVar, n nVar, q qVar) {
    }

    default void onLoadCompleted(int i10, @Nullable t.a aVar, n nVar, q qVar) {
    }

    default void onLoadError(int i10, @Nullable t.a aVar, n nVar, q qVar, IOException iOException, boolean z10) {
    }

    default void onLoadStarted(int i10, @Nullable t.a aVar, n nVar, q qVar) {
    }

    default void onUpstreamDiscarded(int i10, t.a aVar, q qVar) {
    }
}
