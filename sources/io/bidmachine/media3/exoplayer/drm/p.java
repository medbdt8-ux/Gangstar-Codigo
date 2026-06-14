package io.bidmachine.media3.exoplayer.drm;

import android.os.Handler;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.exoplayer.source.z;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes9.dex */
public interface p {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f59320a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final z.b f59321b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final CopyOnWriteArrayList f59322c;

        /* JADX INFO: renamed from: io.bidmachine.media3.exoplayer.drm.p$a$a, reason: collision with other inner class name */
        private static final class C0840a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public Handler f59323a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public p f59324b;

            public C0840a(Handler handler, p pVar) {
                this.f59323a = handler;
                this.f59324b = pVar;
            }
        }

        public a() {
            this(new CopyOnWriteArrayList(), 0, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void g(p pVar) {
            pVar.onDrmKeysLoaded(this.f59320a, this.f59321b);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void h(p pVar) {
            pVar.onDrmKeysRemoved(this.f59320a, this.f59321b);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void i(p pVar) {
            pVar.onDrmKeysRestored(this.f59320a, this.f59321b);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void j(p pVar, int i10) {
            pVar.onDrmSessionAcquired(this.f59320a, this.f59321b, i10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void k(p pVar, Exception exc) {
            pVar.onDrmSessionManagerError(this.f59320a, this.f59321b, exc);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void l(p pVar) {
            pVar.onDrmSessionReleased(this.f59320a, this.f59321b);
        }

        public void addEventListener(Handler handler, p pVar) {
            Assertions.checkNotNull(handler);
            Assertions.checkNotNull(pVar);
            this.f59322c.add(new C0840a(handler, pVar));
        }

        public void drmKeysLoaded() {
            for (C0840a c0840a : this.f59322c) {
                final p pVar = c0840a.f59324b;
                Util.postOrRun(c0840a.f59323a, new Runnable() { // from class: io.bidmachine.media3.exoplayer.drm.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f59312a.g(pVar);
                    }
                });
            }
        }

        public void drmKeysRemoved() {
            for (C0840a c0840a : this.f59322c) {
                final p pVar = c0840a.f59324b;
                Util.postOrRun(c0840a.f59323a, new Runnable() { // from class: io.bidmachine.media3.exoplayer.drm.o
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f59318a.h(pVar);
                    }
                });
            }
        }

        public void drmKeysRestored() {
            for (C0840a c0840a : this.f59322c) {
                final p pVar = c0840a.f59324b;
                Util.postOrRun(c0840a.f59323a, new Runnable() { // from class: io.bidmachine.media3.exoplayer.drm.m
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f59314a.i(pVar);
                    }
                });
            }
        }

        public void drmSessionAcquired(final int i10) {
            for (C0840a c0840a : this.f59322c) {
                final p pVar = c0840a.f59324b;
                Util.postOrRun(c0840a.f59323a, new Runnable() { // from class: io.bidmachine.media3.exoplayer.drm.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f59307a.j(pVar, i10);
                    }
                });
            }
        }

        public void drmSessionManagerError(final Exception exc) {
            for (C0840a c0840a : this.f59322c) {
                final p pVar = c0840a.f59324b;
                Util.postOrRun(c0840a.f59323a, new Runnable() { // from class: io.bidmachine.media3.exoplayer.drm.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f59301a.k(pVar, exc);
                    }
                });
            }
        }

        public void drmSessionReleased() {
            for (C0840a c0840a : this.f59322c) {
                final p pVar = c0840a.f59324b;
                Util.postOrRun(c0840a.f59323a, new Runnable() { // from class: io.bidmachine.media3.exoplayer.drm.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f59316a.l(pVar);
                    }
                });
            }
        }

        public void removeEventListener(p pVar) {
            for (C0840a c0840a : this.f59322c) {
                if (c0840a.f59324b == pVar) {
                    this.f59322c.remove(c0840a);
                }
            }
        }

        @CheckResult
        public a withParameters(int i10, @Nullable z.b bVar) {
            return new a(this.f59322c, i10, bVar);
        }

        private a(CopyOnWriteArrayList copyOnWriteArrayList, int i10, z.b bVar) {
            this.f59322c = copyOnWriteArrayList;
            this.f59320a = i10;
            this.f59321b = bVar;
        }
    }

    default void onDrmKeysLoaded(int i10, @Nullable z.b bVar) {
    }

    default void onDrmKeysRemoved(int i10, @Nullable z.b bVar) {
    }

    default void onDrmKeysRestored(int i10, @Nullable z.b bVar) {
    }

    default void onDrmSessionAcquired(int i10, @Nullable z.b bVar, int i11) {
    }

    default void onDrmSessionManagerError(int i10, @Nullable z.b bVar, Exception exc) {
    }

    default void onDrmSessionReleased(int i10, @Nullable z.b bVar) {
    }
}
