package io.bidmachine.rendering.internal;

import androidx.annotation.CallSuper;
import io.bidmachine.rendering.utils.UiUtils;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes9.dex */
public abstract class f0 implements c0, v, a0, x, e0, d0, m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final io.bidmachine.rendering.internal.event.b f63960a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f63961b = new CopyOnWriteArrayList();

    class a extends b {
        a() {
            super(null);
        }

        @Override // io.bidmachine.rendering.internal.f0.b, io.bidmachine.rendering.internal.t, io.bidmachine.util.n
        public void onRun() {
            f0.this.p().j();
            f0.this.f63961b.remove(this);
        }

        @Override // io.bidmachine.rendering.internal.f0.b, io.bidmachine.rendering.internal.t, io.bidmachine.util.n
        public /* bridge */ /* synthetic */ void onThrows(Throwable th) {
            super.onThrows(th);
        }

        @Override // io.bidmachine.rendering.internal.f0.b, io.bidmachine.rendering.internal.t, io.bidmachine.util.n, java.lang.Runnable
        @CallSuper
        public /* bridge */ /* synthetic */ void run() {
            super.run();
        }
    }

    private static abstract class b implements t {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f63963a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f63964b;

        private b() {
        }

        private long c() {
            return Math.max(this.f63964b - System.currentTimeMillis(), 0L);
        }

        public void a(long j10) {
            this.f63963a = j10;
            this.f63964b = System.currentTimeMillis() + j10;
            b();
        }

        public void b() {
            long j10 = this.f63963a;
            if (j10 > 0) {
                UiUtils.onUiThread(this, j10);
            } else {
                UiUtils.onUiThread(this);
            }
        }

        @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
        public abstract /* synthetic */ void onRun() throws Throwable;

        @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
        public /* bridge */ /* synthetic */ void onThrows(Throwable th) {
            super.onThrows(th);
        }

        @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n, java.lang.Runnable
        @CallSuper
        public /* bridge */ /* synthetic */ void run() {
            super.run();
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        public void a() {
            this.f63963a = c();
            UiUtils.cancelOnUiThread(this);
        }
    }

    public f0(io.bidmachine.rendering.internal.event.b bVar) {
        this.f63960a = bVar;
    }

    @Override // io.bidmachine.rendering.internal.x
    public void a(long j10, long j11, float f10) {
    }

    public void b() {
    }

    public void e() {
    }

    public void k() {
    }

    @Override // io.bidmachine.rendering.internal.c0
    public void l() {
        Iterator it = this.f63961b.iterator();
        while (it.hasNext()) {
            ((b) it.next()).b();
        }
    }

    public io.bidmachine.rendering.internal.event.b p() {
        return this.f63960a;
    }

    @Override // io.bidmachine.rendering.internal.c0
    public void pause() {
        Iterator it = this.f63961b.iterator();
        while (it.hasNext()) {
            ((b) it.next()).a();
        }
    }

    public abstract String q();

    public void a(Integer num) {
    }

    public void b(Integer num) {
    }

    public void a(String str) {
    }

    @Override // io.bidmachine.rendering.internal.c0
    public void a(long j10) {
        a aVar = new a();
        this.f63961b.add(aVar);
        aVar.a(j10);
    }

    public void a() {
        Iterator it = this.f63961b.iterator();
        while (it.hasNext()) {
            ((b) it.next()).a();
        }
        this.f63961b.clear();
    }
}
