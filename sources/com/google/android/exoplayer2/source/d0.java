package com.google.android.exoplayer2.source;

import android.os.Handler;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.w;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes5.dex */
public interface d0 {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f23718a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final w.b f23719b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final CopyOnWriteArrayList f23720c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long f23721d;

        /* JADX INFO: renamed from: com.google.android.exoplayer2.source.d0$a$a, reason: collision with other inner class name */
        private static final class C0311a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public Handler f23722a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public d0 f23723b;

            public C0311a(Handler handler, d0 d0Var) {
                this.f23722a = handler;
                this.f23723b = d0Var;
            }
        }

        public a() {
            this(new CopyOnWriteArrayList(), 0, null, 0L);
        }

        private long g(long j10) {
            long jUsToMs = Util.usToMs(j10);
            if (jUsToMs == -9223372036854775807L) {
                return -9223372036854775807L;
            }
            return this.f23721d + jUsToMs;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void h(d0 d0Var, t tVar) {
            d0Var.onDownstreamFormatChanged(this.f23718a, this.f23719b, tVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void i(d0 d0Var, LoadEventInfo loadEventInfo, t tVar) {
            d0Var.onLoadCanceled(this.f23718a, this.f23719b, loadEventInfo, tVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void j(d0 d0Var, LoadEventInfo loadEventInfo, t tVar) {
            d0Var.onLoadCompleted(this.f23718a, this.f23719b, loadEventInfo, tVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void k(d0 d0Var, LoadEventInfo loadEventInfo, t tVar, IOException iOException, boolean z10) {
            d0Var.onLoadError(this.f23718a, this.f23719b, loadEventInfo, tVar, iOException, z10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void l(d0 d0Var, LoadEventInfo loadEventInfo, t tVar) {
            d0Var.onLoadStarted(this.f23718a, this.f23719b, loadEventInfo, tVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void m(d0 d0Var, w.b bVar, t tVar) {
            d0Var.onUpstreamDiscarded(this.f23718a, bVar, tVar);
        }

        public void addEventListener(Handler handler, d0 d0Var) {
            Assertions.checkNotNull(handler);
            Assertions.checkNotNull(d0Var);
            this.f23720c.add(new C0311a(handler, d0Var));
        }

        public void downstreamFormatChanged(int i10, @Nullable Format format, int i11, @Nullable Object obj, long j10) {
            downstreamFormatChanged(new t(1, i10, format, i11, obj, g(j10), -9223372036854775807L));
        }

        public void loadCanceled(LoadEventInfo loadEventInfo, int i10) {
            loadCanceled(loadEventInfo, i10, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        }

        public void loadCompleted(LoadEventInfo loadEventInfo, int i10) {
            loadCompleted(loadEventInfo, i10, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        }

        public void loadError(LoadEventInfo loadEventInfo, int i10, IOException iOException, boolean z10) {
            loadError(loadEventInfo, i10, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, iOException, z10);
        }

        public void loadStarted(LoadEventInfo loadEventInfo, int i10) {
            loadStarted(loadEventInfo, i10, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        }

        public void removeEventListener(d0 d0Var) {
            for (C0311a c0311a : this.f23720c) {
                if (c0311a.f23723b == d0Var) {
                    this.f23720c.remove(c0311a);
                }
            }
        }

        public void upstreamDiscarded(int i10, long j10, long j11) {
            upstreamDiscarded(new t(1, i10, null, 3, null, g(j10), g(j11)));
        }

        @CheckResult
        public a withParameters(int i10, @Nullable w.b bVar, long j10) {
            return new a(this.f23720c, i10, bVar, j10);
        }

        private a(CopyOnWriteArrayList copyOnWriteArrayList, int i10, w.b bVar, long j10) {
            this.f23720c = copyOnWriteArrayList;
            this.f23718a = i10;
            this.f23719b = bVar;
            this.f23721d = j10;
        }

        public void loadCanceled(LoadEventInfo loadEventInfo, int i10, int i11, @Nullable Format format, int i12, @Nullable Object obj, long j10, long j11) {
            loadCanceled(loadEventInfo, new t(i10, i11, format, i12, obj, g(j10), g(j11)));
        }

        public void loadCompleted(LoadEventInfo loadEventInfo, int i10, int i11, @Nullable Format format, int i12, @Nullable Object obj, long j10, long j11) {
            loadCompleted(loadEventInfo, new t(i10, i11, format, i12, obj, g(j10), g(j11)));
        }

        public void loadError(LoadEventInfo loadEventInfo, int i10, int i11, @Nullable Format format, int i12, @Nullable Object obj, long j10, long j11, IOException iOException, boolean z10) {
            loadError(loadEventInfo, new t(i10, i11, format, i12, obj, g(j10), g(j11)), iOException, z10);
        }

        public void loadStarted(LoadEventInfo loadEventInfo, int i10, int i11, @Nullable Format format, int i12, @Nullable Object obj, long j10, long j11) {
            loadStarted(loadEventInfo, new t(i10, i11, format, i12, obj, g(j10), g(j11)));
        }

        public void downstreamFormatChanged(final t tVar) {
            for (C0311a c0311a : this.f23720c) {
                final d0 d0Var = c0311a.f23723b;
                Util.postOrRun(c0311a.f23722a, new Runnable() { // from class: com.google.android.exoplayer2.source.c0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f23711a.h(d0Var, tVar);
                    }
                });
            }
        }

        public void upstreamDiscarded(final t tVar) {
            final w.b bVar = (w.b) Assertions.checkNotNull(this.f23719b);
            for (C0311a c0311a : this.f23720c) {
                final d0 d0Var = c0311a.f23723b;
                Util.postOrRun(c0311a.f23722a, new Runnable() { // from class: com.google.android.exoplayer2.source.b0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f23692a.m(d0Var, bVar, tVar);
                    }
                });
            }
        }

        public void loadCanceled(final LoadEventInfo loadEventInfo, final t tVar) {
            for (C0311a c0311a : this.f23720c) {
                final d0 d0Var = c0311a.f23723b;
                Util.postOrRun(c0311a.f23722a, new Runnable() { // from class: com.google.android.exoplayer2.source.z
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f23956a.i(d0Var, loadEventInfo, tVar);
                    }
                });
            }
        }

        public void loadCompleted(final LoadEventInfo loadEventInfo, final t tVar) {
            for (C0311a c0311a : this.f23720c) {
                final d0 d0Var = c0311a.f23723b;
                Util.postOrRun(c0311a.f23722a, new Runnable() { // from class: com.google.android.exoplayer2.source.x
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f23943a.j(d0Var, loadEventInfo, tVar);
                    }
                });
            }
        }

        public void loadError(final LoadEventInfo loadEventInfo, final t tVar, final IOException iOException, final boolean z10) {
            for (C0311a c0311a : this.f23720c) {
                final d0 d0Var = c0311a.f23723b;
                Util.postOrRun(c0311a.f23722a, new Runnable() { // from class: com.google.android.exoplayer2.source.y
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f23950a.k(d0Var, loadEventInfo, tVar, iOException, z10);
                    }
                });
            }
        }

        public void loadStarted(final LoadEventInfo loadEventInfo, final t tVar) {
            for (C0311a c0311a : this.f23720c) {
                final d0 d0Var = c0311a.f23723b;
                Util.postOrRun(c0311a.f23722a, new Runnable() { // from class: com.google.android.exoplayer2.source.a0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f23667a.l(d0Var, loadEventInfo, tVar);
                    }
                });
            }
        }
    }

    default void onDownstreamFormatChanged(int i10, @Nullable w.b bVar, t tVar) {
    }

    default void onLoadCanceled(int i10, @Nullable w.b bVar, LoadEventInfo loadEventInfo, t tVar) {
    }

    default void onLoadCompleted(int i10, @Nullable w.b bVar, LoadEventInfo loadEventInfo, t tVar) {
    }

    default void onLoadError(int i10, @Nullable w.b bVar, LoadEventInfo loadEventInfo, t tVar, IOException iOException, boolean z10) {
    }

    default void onLoadStarted(int i10, @Nullable w.b bVar, LoadEventInfo loadEventInfo, t tVar) {
    }

    default void onUpstreamDiscarded(int i10, w.b bVar, t tVar) {
    }
}
