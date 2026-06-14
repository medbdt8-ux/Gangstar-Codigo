package com.google.android.exoplayer2.util;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.h;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes5.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.b f25331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i f25332b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f25333c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final CopyOnWriteArraySet f25334d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ArrayDeque f25335e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ArrayDeque f25336f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f25337g;

    public interface a {
        void invoke(Object obj);
    }

    public interface b {
        void invoke(Object obj, h hVar);
    }

    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f25338a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private h.b f25339b = new h.b();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f25340c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f25341d;

        public c(Object obj) {
            this.f25338a = obj;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || c.class != obj.getClass()) {
                return false;
            }
            return this.f25338a.equals(((c) obj).f25338a);
        }

        public int hashCode() {
            return this.f25338a.hashCode();
        }

        public void invoke(int i10, a aVar) {
            if (this.f25341d) {
                return;
            }
            if (i10 != -1) {
                this.f25339b.add(i10);
            }
            this.f25340c = true;
            aVar.invoke(this.f25338a);
        }

        public void iterationFinished(b bVar) {
            if (this.f25341d || !this.f25340c) {
                return;
            }
            h hVarBuild = this.f25339b.build();
            this.f25339b = new h.b();
            this.f25340c = false;
            bVar.invoke(this.f25338a, hVarBuild);
        }

        public void release(b bVar) {
            this.f25341d = true;
            if (this.f25340c) {
                this.f25340c = false;
                bVar.invoke(this.f25338a, this.f25339b.build());
            }
        }
    }

    public l(Looper looper, com.google.android.exoplayer2.util.b bVar, b bVar2) {
        this(new CopyOnWriteArraySet(), looper, bVar, bVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean c(Message message) {
        Iterator it = this.f25334d.iterator();
        while (it.hasNext()) {
            ((c) it.next()).iterationFinished(this.f25333c);
            if (this.f25332b.hasMessages(0)) {
                return true;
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

    public void add(Object obj) {
        if (this.f25337g) {
            return;
        }
        Assertions.checkNotNull(obj);
        this.f25334d.add(new c(obj));
    }

    public void clear() {
        this.f25334d.clear();
    }

    @CheckResult
    public l copy(Looper looper, b bVar) {
        return copy(looper, this.f25331a, bVar);
    }

    public void flushEvents() {
        if (this.f25336f.isEmpty()) {
            return;
        }
        if (!this.f25332b.hasMessages(0)) {
            i iVar = this.f25332b;
            iVar.sendMessageAtFrontOfQueue(iVar.obtainMessage(0));
        }
        boolean zIsEmpty = this.f25335e.isEmpty();
        this.f25335e.addAll(this.f25336f);
        this.f25336f.clear();
        if (zIsEmpty) {
            while (!this.f25335e.isEmpty()) {
                ((Runnable) this.f25335e.peekFirst()).run();
                this.f25335e.removeFirst();
            }
        }
    }

    public void queueEvent(final int i10, final a aVar) {
        final CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet(this.f25334d);
        this.f25336f.add(new Runnable() { // from class: com.google.android.exoplayer2.util.j
            @Override // java.lang.Runnable
            public final void run() {
                l.d(copyOnWriteArraySet, i10, aVar);
            }
        });
    }

    public void release() {
        Iterator it = this.f25334d.iterator();
        while (it.hasNext()) {
            ((c) it.next()).release(this.f25333c);
        }
        this.f25334d.clear();
        this.f25337g = true;
    }

    public void remove(Object obj) {
        for (c cVar : this.f25334d) {
            if (cVar.f25338a.equals(obj)) {
                cVar.release(this.f25333c);
                this.f25334d.remove(cVar);
            }
        }
    }

    public void sendEvent(int i10, a aVar) {
        queueEvent(i10, aVar);
        flushEvents();
    }

    public int size() {
        return this.f25334d.size();
    }

    private l(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, com.google.android.exoplayer2.util.b bVar, b bVar2) {
        this.f25331a = bVar;
        this.f25334d = copyOnWriteArraySet;
        this.f25333c = bVar2;
        this.f25335e = new ArrayDeque();
        this.f25336f = new ArrayDeque();
        this.f25332b = bVar.createHandler(looper, new Handler.Callback() { // from class: com.google.android.exoplayer2.util.k
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.f25330a.c(message);
            }
        });
    }

    @CheckResult
    public l copy(Looper looper, com.google.android.exoplayer2.util.b bVar, b bVar2) {
        return new l(this.f25334d, looper, bVar, bVar2);
    }
}
