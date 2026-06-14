package io.odeeo.internal.s0;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import io.odeeo.internal.s0.l;
import io.odeeo.internal.s0.o;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes10.dex */
public final class o<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f74924a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f74925b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b<T> f74926c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CopyOnWriteArraySet<c<T>> f74927d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayDeque<Runnable> f74928e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayDeque<Runnable> f74929f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f74930g;

    public interface a<T> {
        void invoke(T t10);
    }

    public interface b<T> {
        void invoke(T t10, l lVar);
    }

    public static final class c<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final T f74931a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public l.b f74932b = new l.b();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f74933c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f74934d;

        public c(T t10) {
            this.f74931a = t10;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || c.class != obj.getClass()) {
                return false;
            }
            return this.f74931a.equals(((c) obj).f74931a);
        }

        public int hashCode() {
            return this.f74931a.hashCode();
        }

        public void invoke(int i10, a<T> aVar) {
            if (this.f74934d) {
                return;
            }
            if (i10 != -1) {
                this.f74932b.add(i10);
            }
            this.f74933c = true;
            aVar.invoke(this.f74931a);
        }

        public void iterationFinished(b<T> bVar) {
            if (this.f74934d || !this.f74933c) {
                return;
            }
            l lVarBuild = this.f74932b.build();
            this.f74932b = new l.b();
            this.f74933c = false;
            bVar.invoke(this.f74931a, lVarBuild);
        }

        public void release(b<T> bVar) {
            this.f74934d = true;
            if (this.f74933c) {
                bVar.invoke(this.f74931a, this.f74932b.build());
            }
        }
    }

    public o(Looper looper, d dVar, b<T> bVar) {
        this(new CopyOnWriteArraySet(), looper, dVar, bVar);
    }

    public static /* synthetic */ void a(CopyOnWriteArraySet copyOnWriteArraySet, int i10, a aVar) {
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ((c) it.next()).invoke(i10, aVar);
        }
    }

    public void add(T t10) {
        if (this.f74930g) {
            return;
        }
        io.odeeo.internal.s0.a.checkNotNull(t10);
        this.f74927d.add(new c<>(t10));
    }

    @CheckResult
    public o<T> copy(Looper looper, b<T> bVar) {
        return new o<>(this.f74927d, looper, this.f74924a, bVar);
    }

    public void flushEvents() {
        if (this.f74929f.isEmpty()) {
            return;
        }
        if (!this.f74925b.hasMessages(0)) {
            n nVar = this.f74925b;
            nVar.sendMessageAtFrontOfQueue(nVar.obtainMessage(0));
        }
        boolean zIsEmpty = this.f74928e.isEmpty();
        this.f74928e.addAll(this.f74929f);
        this.f74929f.clear();
        if (zIsEmpty) {
            while (!this.f74928e.isEmpty()) {
                this.f74928e.peekFirst().run();
                this.f74928e.removeFirst();
            }
        }
    }

    public void queueEvent(final int i10, final a<T> aVar) {
        final CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet(this.f74927d);
        this.f74929f.add(new Runnable() { // from class: zb.b
            @Override // java.lang.Runnable
            public final void run() {
                o.a(copyOnWriteArraySet, i10, aVar);
            }
        });
    }

    public void release() {
        Iterator<c<T>> it = this.f74927d.iterator();
        while (it.hasNext()) {
            it.next().release(this.f74926c);
        }
        this.f74927d.clear();
        this.f74930g = true;
    }

    public void remove(T t10) {
        for (c<T> cVar : this.f74927d) {
            if (cVar.f74931a.equals(t10)) {
                cVar.release(this.f74926c);
                this.f74927d.remove(cVar);
            }
        }
    }

    public void sendEvent(int i10, a<T> aVar) {
        queueEvent(i10, aVar);
        flushEvents();
    }

    public int size() {
        return this.f74927d.size();
    }

    public o(CopyOnWriteArraySet<c<T>> copyOnWriteArraySet, Looper looper, d dVar, b<T> bVar) {
        this.f74924a = dVar;
        this.f74927d = copyOnWriteArraySet;
        this.f74926c = bVar;
        this.f74928e = new ArrayDeque<>();
        this.f74929f = new ArrayDeque<>();
        this.f74925b = dVar.createHandler(looper, new Handler.Callback() { // from class: zb.c
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.f83641a.a(message);
            }
        });
    }

    public final boolean a(Message message) {
        Iterator<c<T>> it = this.f74927d.iterator();
        while (it.hasNext()) {
            it.next().iterationFinished(this.f74926c);
            if (this.f74925b.hasMessages(0)) {
                return true;
            }
        }
        return true;
    }
}
