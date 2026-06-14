package io.bidmachine.media3.exoplayer.source;

import android.os.Handler;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.exoplayer.source.z;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes9.dex */
public interface h0 {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f60619a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final z.b f60620b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final CopyOnWriteArrayList f60621c;

        /* JADX INFO: renamed from: io.bidmachine.media3.exoplayer.source.h0$a$a, reason: collision with other inner class name */
        private static final class C0847a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public Handler f60622a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public h0 f60623b;

            public C0847a(Handler handler, h0 h0Var) {
                this.f60622a = handler;
                this.f60623b = h0Var;
            }
        }

        public a() {
            this(new CopyOnWriteArrayList(), 0, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void i(x xVar, h0 h0Var) {
            h0Var.onDownstreamFormatChanged(this.f60619a, this.f60620b, xVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void j(LoadEventInfo loadEventInfo, x xVar, h0 h0Var) {
            h0Var.onLoadCanceled(this.f60619a, this.f60620b, loadEventInfo, xVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void k(LoadEventInfo loadEventInfo, x xVar, h0 h0Var) {
            h0Var.onLoadCompleted(this.f60619a, this.f60620b, loadEventInfo, xVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void l(LoadEventInfo loadEventInfo, x xVar, IOException iOException, boolean z10, h0 h0Var) {
            h0Var.onLoadError(this.f60619a, this.f60620b, loadEventInfo, xVar, iOException, z10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void m(LoadEventInfo loadEventInfo, x xVar, int i10, h0 h0Var) {
            h0Var.onLoadStarted(this.f60619a, this.f60620b, loadEventInfo, xVar, i10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void n(z.b bVar, x xVar, h0 h0Var) {
            h0Var.onUpstreamDiscarded(this.f60619a, bVar, xVar);
        }

        public void addEventListener(Handler handler, h0 h0Var) {
            Assertions.checkNotNull(handler);
            Assertions.checkNotNull(h0Var);
            this.f60621c.add(new C0847a(handler, h0Var));
        }

        public void dispatchEvent(final io.bidmachine.media3.common.util.h hVar) {
            for (C0847a c0847a : this.f60621c) {
                final h0 h0Var = c0847a.f60623b;
                Util.postOrRun(c0847a.f60622a, new Runnable() { // from class: io.bidmachine.media3.exoplayer.source.g0
                    @Override // java.lang.Runnable
                    public final void run() {
                        hVar.accept(h0Var);
                    }
                });
            }
        }

        public void downstreamFormatChanged(int i10, @Nullable Format format, int i11, @Nullable Object obj, long j10) {
            downstreamFormatChanged(new x(1, i10, format, i11, obj, Util.usToMs(j10), -9223372036854775807L));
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

        @Deprecated
        public void loadStarted(LoadEventInfo loadEventInfo, int i10) {
            loadStarted(loadEventInfo, i10, 0);
        }

        public void removeEventListener(h0 h0Var) {
            for (C0847a c0847a : this.f60621c) {
                if (c0847a.f60623b == h0Var) {
                    this.f60621c.remove(c0847a);
                }
            }
        }

        public void upstreamDiscarded(int i10, long j10, long j11) {
            upstreamDiscarded(new x(1, i10, null, 3, null, Util.usToMs(j10), Util.usToMs(j11)));
        }

        @CheckResult
        public a withParameters(int i10, @Nullable z.b bVar) {
            return new a(this.f60621c, i10, bVar);
        }

        private a(CopyOnWriteArrayList copyOnWriteArrayList, int i10, z.b bVar) {
            this.f60621c = copyOnWriteArrayList;
            this.f60619a = i10;
            this.f60620b = bVar;
        }

        public void loadCanceled(LoadEventInfo loadEventInfo, int i10, int i11, @Nullable Format format, int i12, @Nullable Object obj, long j10, long j11) {
            loadCanceled(loadEventInfo, new x(i10, i11, format, i12, obj, Util.usToMs(j10), Util.usToMs(j11)));
        }

        public void loadCompleted(LoadEventInfo loadEventInfo, int i10, int i11, @Nullable Format format, int i12, @Nullable Object obj, long j10, long j11) {
            loadCompleted(loadEventInfo, new x(i10, i11, format, i12, obj, Util.usToMs(j10), Util.usToMs(j11)));
        }

        public void loadError(LoadEventInfo loadEventInfo, int i10, int i11, @Nullable Format format, int i12, @Nullable Object obj, long j10, long j11, IOException iOException, boolean z10) {
            loadError(loadEventInfo, new x(i10, i11, format, i12, obj, Util.usToMs(j10), Util.usToMs(j11)), iOException, z10);
        }

        public void loadStarted(LoadEventInfo loadEventInfo, int i10, int i11) {
            loadStarted(loadEventInfo, i10, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i11);
        }

        @CheckResult
        @Deprecated
        public a withParameters(int i10, @Nullable z.b bVar, long j10) {
            return new a(this.f60621c, i10, bVar);
        }

        @Deprecated
        public void loadStarted(LoadEventInfo loadEventInfo, int i10, int i11, @Nullable Format format, int i12, @Nullable Object obj, long j10, long j11) {
            loadStarted(loadEventInfo, new x(i10, i11, format, i12, obj, Util.usToMs(j10), Util.usToMs(j11)));
        }

        public void downstreamFormatChanged(final x xVar) {
            dispatchEvent(new io.bidmachine.media3.common.util.h() { // from class: io.bidmachine.media3.exoplayer.source.d0
                @Override // io.bidmachine.media3.common.util.h
                public final void accept(Object obj) {
                    this.f60584a.i(xVar, (h0) obj);
                }
            });
        }

        public void upstreamDiscarded(final x xVar) {
            final z.b bVar = (z.b) Assertions.checkNotNull(this.f60620b);
            dispatchEvent(new io.bidmachine.media3.common.util.h() { // from class: io.bidmachine.media3.exoplayer.source.f0
                @Override // io.bidmachine.media3.common.util.h
                public final void accept(Object obj) {
                    this.f60604a.n(bVar, xVar, (h0) obj);
                }
            });
        }

        public void loadCanceled(final LoadEventInfo loadEventInfo, final x xVar) {
            dispatchEvent(new io.bidmachine.media3.common.util.h() { // from class: io.bidmachine.media3.exoplayer.source.e0
                @Override // io.bidmachine.media3.common.util.h
                public final void accept(Object obj) {
                    this.f60588a.j(loadEventInfo, xVar, (h0) obj);
                }
            });
        }

        public void loadCompleted(final LoadEventInfo loadEventInfo, final x xVar) {
            dispatchEvent(new io.bidmachine.media3.common.util.h() { // from class: io.bidmachine.media3.exoplayer.source.c0
                @Override // io.bidmachine.media3.common.util.h
                public final void accept(Object obj) {
                    this.f60569a.k(loadEventInfo, xVar, (h0) obj);
                }
            });
        }

        public void loadError(final LoadEventInfo loadEventInfo, final x xVar, final IOException iOException, final boolean z10) {
            dispatchEvent(new io.bidmachine.media3.common.util.h() { // from class: io.bidmachine.media3.exoplayer.source.a0
                @Override // io.bidmachine.media3.common.util.h
                public final void accept(Object obj) {
                    this.f60520a.l(loadEventInfo, xVar, iOException, z10, (h0) obj);
                }
            });
        }

        public void loadStarted(LoadEventInfo loadEventInfo, int i10, int i11, @Nullable Format format, int i12, @Nullable Object obj, long j10, long j11, int i13) {
            loadStarted(loadEventInfo, new x(i10, i11, format, i12, obj, Util.usToMs(j10), Util.usToMs(j11)), i13);
        }

        @Deprecated
        public void loadStarted(LoadEventInfo loadEventInfo, x xVar) {
            loadStarted(loadEventInfo, xVar, 0);
        }

        public void loadStarted(final LoadEventInfo loadEventInfo, final x xVar, final int i10) {
            dispatchEvent(new io.bidmachine.media3.common.util.h() { // from class: io.bidmachine.media3.exoplayer.source.b0
                @Override // io.bidmachine.media3.common.util.h
                public final void accept(Object obj) {
                    this.f60546a.m(loadEventInfo, xVar, i10, (h0) obj);
                }
            });
        }
    }

    default void onDownstreamFormatChanged(int i10, @Nullable z.b bVar, x xVar) {
    }

    default void onLoadCanceled(int i10, @Nullable z.b bVar, LoadEventInfo loadEventInfo, x xVar) {
    }

    default void onLoadCompleted(int i10, @Nullable z.b bVar, LoadEventInfo loadEventInfo, x xVar) {
    }

    default void onLoadError(int i10, @Nullable z.b bVar, LoadEventInfo loadEventInfo, x xVar, IOException iOException, boolean z10) {
    }

    default void onLoadStarted(int i10, @Nullable z.b bVar, LoadEventInfo loadEventInfo, x xVar, int i11) {
    }

    default void onUpstreamDiscarded(int i10, z.b bVar, x xVar) {
    }
}
