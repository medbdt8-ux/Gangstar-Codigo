package io.odeeo.internal.h;

import android.os.Handler;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import io.odeeo.internal.c0.t;
import io.odeeo.internal.s0.g0;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes10.dex */
public interface g {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f72281a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final t.a f72282b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final CopyOnWriteArrayList<C0968a> f72283c;

        /* JADX INFO: renamed from: io.odeeo.internal.h.g$a$a, reason: collision with other inner class name */
        public static final class C0968a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public Handler f72284a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public g f72285b;

            public C0968a(Handler handler, g gVar) {
                this.f72284a = handler;
                this.f72285b = gVar;
            }
        }

        public a() {
            this(new CopyOnWriteArrayList(), 0, null);
        }

        public void addEventListener(Handler handler, g gVar) {
            io.odeeo.internal.s0.a.checkNotNull(handler);
            io.odeeo.internal.s0.a.checkNotNull(gVar);
            this.f72283c.add(new C0968a(handler, gVar));
        }

        public void drmKeysLoaded() {
            for (C0968a c0968a : this.f72283c) {
                final g gVar = c0968a.f72285b;
                g0.postOrRun(c0968a.f72284a, new Runnable() { // from class: gb.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f54962a.a(gVar);
                    }
                });
            }
        }

        public void drmKeysRemoved() {
            for (C0968a c0968a : this.f72283c) {
                final g gVar = c0968a.f72285b;
                g0.postOrRun(c0968a.f72284a, new Runnable() { // from class: gb.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f54968a.b(gVar);
                    }
                });
            }
        }

        public void drmKeysRestored() {
            for (C0968a c0968a : this.f72283c) {
                final g gVar = c0968a.f72285b;
                g0.postOrRun(c0968a.f72284a, new Runnable() { // from class: gb.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f54964a.c(gVar);
                    }
                });
            }
        }

        public void drmSessionAcquired(final int i10) {
            for (C0968a c0968a : this.f72283c) {
                final g gVar = c0968a.f72285b;
                g0.postOrRun(c0968a.f72284a, new Runnable() { // from class: gb.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f54956a.a(gVar, i10);
                    }
                });
            }
        }

        public void drmSessionManagerError(final Exception exc) {
            for (C0968a c0968a : this.f72283c) {
                final g gVar = c0968a.f72285b;
                g0.postOrRun(c0968a.f72284a, new Runnable() { // from class: gb.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f54959a.a(gVar, exc);
                    }
                });
            }
        }

        public void drmSessionReleased() {
            for (C0968a c0968a : this.f72283c) {
                final g gVar = c0968a.f72285b;
                g0.postOrRun(c0968a.f72284a, new Runnable() { // from class: gb.m
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f54966a.d(gVar);
                    }
                });
            }
        }

        public void removeEventListener(g gVar) {
            for (C0968a c0968a : this.f72283c) {
                if (c0968a.f72285b == gVar) {
                    this.f72283c.remove(c0968a);
                }
            }
        }

        @CheckResult
        public a withParameters(int i10, @Nullable t.a aVar) {
            return new a(this.f72283c, i10, aVar);
        }

        public a(CopyOnWriteArrayList<C0968a> copyOnWriteArrayList, int i10, @Nullable t.a aVar) {
            this.f72283c = copyOnWriteArrayList;
            this.f72281a = i10;
            this.f72282b = aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(g gVar, int i10) {
            gVar.onDrmSessionAcquired(this.f72281a, this.f72282b);
            gVar.onDrmSessionAcquired(this.f72281a, this.f72282b, i10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(g gVar) {
            gVar.onDrmKeysRemoved(this.f72281a, this.f72282b);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c(g gVar) {
            gVar.onDrmKeysRestored(this.f72281a, this.f72282b);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d(g gVar) {
            gVar.onDrmSessionReleased(this.f72281a, this.f72282b);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(g gVar) {
            gVar.onDrmKeysLoaded(this.f72281a, this.f72282b);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(g gVar, Exception exc) {
            gVar.onDrmSessionManagerError(this.f72281a, this.f72282b, exc);
        }
    }

    default void onDrmKeysLoaded(int i10, @Nullable t.a aVar) {
    }

    default void onDrmKeysRemoved(int i10, @Nullable t.a aVar) {
    }

    default void onDrmKeysRestored(int i10, @Nullable t.a aVar) {
    }

    @Deprecated
    default void onDrmSessionAcquired(int i10, @Nullable t.a aVar) {
    }

    default void onDrmSessionManagerError(int i10, @Nullable t.a aVar, Exception exc) {
    }

    default void onDrmSessionReleased(int i10, @Nullable t.a aVar) {
    }

    default void onDrmSessionAcquired(int i10, @Nullable t.a aVar, int i11) {
    }
}
