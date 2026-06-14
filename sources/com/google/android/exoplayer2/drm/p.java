package com.google.android.exoplayer2.drm;

import android.os.Handler;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.w;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes5.dex */
public interface p {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f21904a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final w.b f21905b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final CopyOnWriteArrayList f21906c;

        /* JADX INFO: renamed from: com.google.android.exoplayer2.drm.p$a$a, reason: collision with other inner class name */
        private static final class C0303a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public Handler f21907a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public p f21908b;

            public C0303a(Handler handler, p pVar) {
                this.f21907a = handler;
                this.f21908b = pVar;
            }
        }

        public a() {
            this(new CopyOnWriteArrayList(), 0, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void g(p pVar) {
            pVar.onDrmKeysLoaded(this.f21904a, this.f21905b);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void h(p pVar) {
            pVar.onDrmKeysRemoved(this.f21904a, this.f21905b);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void i(p pVar) {
            pVar.onDrmKeysRestored(this.f21904a, this.f21905b);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void j(p pVar, int i10) {
            pVar.onDrmSessionAcquired(this.f21904a, this.f21905b);
            pVar.onDrmSessionAcquired(this.f21904a, this.f21905b, i10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void k(p pVar, Exception exc) {
            pVar.onDrmSessionManagerError(this.f21904a, this.f21905b, exc);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void l(p pVar) {
            pVar.onDrmSessionReleased(this.f21904a, this.f21905b);
        }

        public void addEventListener(Handler handler, p pVar) {
            Assertions.checkNotNull(handler);
            Assertions.checkNotNull(pVar);
            this.f21906c.add(new C0303a(handler, pVar));
        }

        public void drmKeysLoaded() {
            for (C0303a c0303a : this.f21906c) {
                final p pVar = c0303a.f21908b;
                Util.postOrRun(c0303a.f21907a, new Runnable() { // from class: com.google.android.exoplayer2.drm.m
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f21897a.g(pVar);
                    }
                });
            }
        }

        public void drmKeysRemoved() {
            for (C0303a c0303a : this.f21906c) {
                final p pVar = c0303a.f21908b;
                Util.postOrRun(c0303a.f21907a, new Runnable() { // from class: com.google.android.exoplayer2.drm.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f21890a.h(pVar);
                    }
                });
            }
        }

        public void drmKeysRestored() {
            for (C0303a c0303a : this.f21906c) {
                final p pVar = c0303a.f21908b;
                Util.postOrRun(c0303a.f21907a, new Runnable() { // from class: com.google.android.exoplayer2.drm.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f21892a.i(pVar);
                    }
                });
            }
        }

        public void drmSessionAcquired(final int i10) {
            for (C0303a c0303a : this.f21906c) {
                final p pVar = c0303a.f21908b;
                Util.postOrRun(c0303a.f21907a, new Runnable() { // from class: com.google.android.exoplayer2.drm.o
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f21901a.j(pVar, i10);
                    }
                });
            }
        }

        public void drmSessionManagerError(final Exception exc) {
            for (C0303a c0303a : this.f21906c) {
                final p pVar = c0303a.f21908b;
                Util.postOrRun(c0303a.f21907a, new Runnable() { // from class: com.google.android.exoplayer2.drm.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f21894a.k(pVar, exc);
                    }
                });
            }
        }

        public void drmSessionReleased() {
            for (C0303a c0303a : this.f21906c) {
                final p pVar = c0303a.f21908b;
                Util.postOrRun(c0303a.f21907a, new Runnable() { // from class: com.google.android.exoplayer2.drm.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f21899a.l(pVar);
                    }
                });
            }
        }

        public void removeEventListener(p pVar) {
            for (C0303a c0303a : this.f21906c) {
                if (c0303a.f21908b == pVar) {
                    this.f21906c.remove(c0303a);
                }
            }
        }

        @CheckResult
        public a withParameters(int i10, @Nullable w.b bVar) {
            return new a(this.f21906c, i10, bVar);
        }

        private a(CopyOnWriteArrayList copyOnWriteArrayList, int i10, w.b bVar) {
            this.f21906c = copyOnWriteArrayList;
            this.f21904a = i10;
            this.f21905b = bVar;
        }
    }

    default void onDrmKeysLoaded(int i10, @Nullable w.b bVar) {
    }

    default void onDrmKeysRemoved(int i10, @Nullable w.b bVar) {
    }

    default void onDrmKeysRestored(int i10, @Nullable w.b bVar) {
    }

    @Deprecated
    default void onDrmSessionAcquired(int i10, @Nullable w.b bVar) {
    }

    default void onDrmSessionManagerError(int i10, @Nullable w.b bVar, Exception exc) {
    }

    default void onDrmSessionReleased(int i10, @Nullable w.b bVar) {
    }

    default void onDrmSessionAcquired(int i10, @Nullable w.b bVar, int i11) {
    }
}
