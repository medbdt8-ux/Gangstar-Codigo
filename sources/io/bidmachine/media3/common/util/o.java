package io.bidmachine.media3.common.util;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.j;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes9.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f58095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l f58096b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f58097c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final CopyOnWriteArraySet f58098d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ArrayDeque f58099e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ArrayDeque f58100f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Object f58101g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f58102h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f58103i;

    public interface a {
        void invoke(Object obj);
    }

    public interface b {
        void invoke(Object obj, io.bidmachine.media3.common.j jVar);
    }

    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f58104a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private j.b f58105b = new j.b();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f58106c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f58107d;

        public c(Object obj) {
            this.f58104a = obj;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || c.class != obj.getClass()) {
                return false;
            }
            return this.f58104a.equals(((c) obj).f58104a);
        }

        public int hashCode() {
            return this.f58104a.hashCode();
        }

        public void invoke(int i10, a aVar) {
            if (this.f58107d) {
                return;
            }
            if (i10 != -1) {
                this.f58105b.add(i10);
            }
            this.f58106c = true;
            aVar.invoke(this.f58104a);
        }

        public void iterationFinished(b bVar) {
            if (this.f58107d || !this.f58106c) {
                return;
            }
            io.bidmachine.media3.common.j jVarBuild = this.f58105b.build();
            this.f58105b = new j.b();
            this.f58106c = false;
            bVar.invoke(this.f58104a, jVarBuild);
        }

        public void release(b bVar) {
            this.f58107d = true;
            if (this.f58106c) {
                this.f58106c = false;
                bVar.invoke(this.f58104a, this.f58105b.build());
            }
        }
    }

    public o(Looper looper, f fVar, b bVar) {
        this(new CopyOnWriteArraySet(), looper, fVar, bVar, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean c(Message message) {
        Iterator it = this.f58098d.iterator();
        while (it.hasNext()) {
            ((c) it.next()).iterationFinished(this.f58097c);
            if (this.f58096b.hasMessages(1)) {
                break;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void d(CopyOnWriteArraySet copyOnWriteArraySet, int i10, a aVar) {
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ((c) it.next()).invoke(i10, aVar);
        }
    }

    private void e() {
        if (this.f58103i) {
            Assertions.checkState(Thread.currentThread() == this.f58096b.getLooper().getThread());
        }
    }

    public void add(Object obj) {
        Assertions.checkNotNull(obj);
        synchronized (this.f58101g) {
            try {
                if (this.f58102h) {
                    return;
                }
                this.f58098d.add(new c(obj));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void clear() {
        e();
        Iterator it = this.f58098d.iterator();
        while (it.hasNext()) {
            ((c) it.next()).release(this.f58097c);
        }
        this.f58098d.clear();
    }

    @CheckResult
    public o copy(Looper looper, b bVar) {
        return copy(looper, this.f58095a, bVar);
    }

    public void flushEvents() {
        e();
        if (this.f58100f.isEmpty()) {
            return;
        }
        if (!this.f58096b.hasMessages(1)) {
            l lVar = this.f58096b;
            lVar.sendMessageAtFrontOfQueue(lVar.obtainMessage(1));
        }
        boolean zIsEmpty = this.f58099e.isEmpty();
        this.f58099e.addAll(this.f58100f);
        this.f58100f.clear();
        if (zIsEmpty) {
            while (!this.f58099e.isEmpty()) {
                ((Runnable) this.f58099e.peekFirst()).run();
                this.f58099e.removeFirst();
            }
        }
    }

    public void queueEvent(final int i10, final a aVar) {
        e();
        final CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet(this.f58098d);
        this.f58100f.add(new Runnable() { // from class: io.bidmachine.media3.common.util.n
            @Override // java.lang.Runnable
            public final void run() {
                o.d(copyOnWriteArraySet, i10, aVar);
            }
        });
    }

    public void release() {
        e();
        synchronized (this.f58101g) {
            this.f58102h = true;
        }
        Iterator it = this.f58098d.iterator();
        while (it.hasNext()) {
            ((c) it.next()).release(this.f58097c);
        }
        this.f58098d.clear();
    }

    public void remove(Object obj) {
        e();
        for (c cVar : this.f58098d) {
            if (cVar.f58104a.equals(obj)) {
                cVar.release(this.f58097c);
                this.f58098d.remove(cVar);
            }
        }
    }

    public void sendEvent(int i10, a aVar) {
        queueEvent(i10, aVar);
        flushEvents();
    }

    @Deprecated
    public void setThrowsWhenUsingWrongThread(boolean z10) {
        this.f58103i = z10;
    }

    public int size() {
        e();
        return this.f58098d.size();
    }

    private o(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, f fVar, b bVar, boolean z10) {
        this.f58095a = fVar;
        this.f58098d = copyOnWriteArraySet;
        this.f58097c = bVar;
        this.f58101g = new Object();
        this.f58099e = new ArrayDeque();
        this.f58100f = new ArrayDeque();
        this.f58096b = fVar.createHandler(looper, new Handler.Callback() { // from class: io.bidmachine.media3.common.util.m
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.f58091a.c(message);
            }
        });
        this.f58103i = z10;
    }

    @CheckResult
    public o copy(Looper looper, f fVar, b bVar) {
        return new o(this.f58098d, looper, fVar, bVar, this.f58103i);
    }
}
