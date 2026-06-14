package io.odeeo.internal.g0;

import androidx.annotation.Nullable;
import io.odeeo.internal.f0.f;
import io.odeeo.internal.f0.g;
import io.odeeo.internal.f0.k;
import io.odeeo.internal.f0.l;
import io.odeeo.internal.g.h;
import io.odeeo.internal.g0.c;
import io.odeeo.internal.s0.g0;
import java.util.ArrayDeque;
import java.util.PriorityQueue;

/* JADX INFO: loaded from: classes10.dex */
public abstract class c implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayDeque<b> f72159a = new ArrayDeque<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayDeque<l> f72160b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PriorityQueue<b> f72161c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public b f72162d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f72163e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f72164f;

    public static final class b extends k implements Comparable<b> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public long f72165j;

        public b() {
        }

        @Override // java.lang.Comparable
        public int compareTo(b bVar) {
            if (isEndOfStream() != bVar.isEndOfStream()) {
                return isEndOfStream() ? 1 : -1;
            }
            long j10 = this.f72048e - bVar.f72048e;
            if (j10 == 0) {
                j10 = this.f72165j - bVar.f72165j;
                if (j10 == 0) {
                    return 0;
                }
            }
            return j10 > 0 ? 1 : -1;
        }
    }

    /* JADX INFO: renamed from: io.odeeo.internal.g0.c$c, reason: collision with other inner class name */
    public static final class C0964c extends l {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public h.a<C0964c> f72166f;

        public C0964c(h.a<C0964c> aVar) {
            this.f72166f = aVar;
        }

        @Override // io.odeeo.internal.g.h
        public final void release() {
            this.f72166f.releaseOutputBuffer(this);
        }
    }

    public c() {
        for (int i10 = 0; i10 < 10; i10++) {
            this.f72159a.add(new b());
        }
        this.f72160b = new ArrayDeque<>();
        for (int i11 = 0; i11 < 2; i11++) {
            this.f72160b.add(new C0964c(new h.a() { // from class: fb.b
                @Override // io.odeeo.internal.g.h.a
                public final void releaseOutputBuffer(h hVar) {
                    this.f54802a.a((c.C0964c) hVar);
                }
            }));
        }
        this.f72161c = new PriorityQueue<>();
    }

    public abstract f a();

    public abstract void a(k kVar);

    public final void a(b bVar) {
        bVar.clear();
        this.f72159a.add(bVar);
    }

    @Nullable
    public final l b() {
        return this.f72160b.pollFirst();
    }

    public final long c() {
        return this.f72163e;
    }

    public abstract boolean d();

    @Override // io.odeeo.internal.f0.g, io.odeeo.internal.g.d
    public void flush() {
        this.f72164f = 0L;
        this.f72163e = 0L;
        while (!this.f72161c.isEmpty()) {
            a((b) g0.castNonNull(this.f72161c.poll()));
        }
        b bVar = this.f72162d;
        if (bVar != null) {
            a(bVar);
            this.f72162d = null;
        }
    }

    @Override // io.odeeo.internal.f0.g, io.odeeo.internal.g.d
    public abstract String getName();

    @Override // io.odeeo.internal.f0.g, io.odeeo.internal.g.d
    public void release() {
    }

    @Override // io.odeeo.internal.f0.g
    public void setPositionUs(long j10) {
        this.f72163e = j10;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // io.odeeo.internal.f0.g, io.odeeo.internal.g.d
    @Nullable
    public k dequeueInputBuffer() throws io.odeeo.internal.f0.h {
        io.odeeo.internal.s0.a.checkState(this.f72162d == null);
        if (this.f72159a.isEmpty()) {
            return null;
        }
        b bVarPollFirst = this.f72159a.pollFirst();
        this.f72162d = bVarPollFirst;
        return bVarPollFirst;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // io.odeeo.internal.f0.g, io.odeeo.internal.g.d
    @Nullable
    public l dequeueOutputBuffer() throws io.odeeo.internal.f0.h {
        if (this.f72160b.isEmpty()) {
            return null;
        }
        while (!this.f72161c.isEmpty() && ((b) g0.castNonNull(this.f72161c.peek())).f72048e <= this.f72163e) {
            b bVar = (b) g0.castNonNull(this.f72161c.poll());
            if (bVar.isEndOfStream()) {
                l lVar = (l) g0.castNonNull(this.f72160b.pollFirst());
                lVar.addFlag(4);
                a(bVar);
                return lVar;
            }
            a((k) bVar);
            if (d()) {
                f fVarA = a();
                l lVar2 = (l) g0.castNonNull(this.f72160b.pollFirst());
                lVar2.setContent(bVar.f72048e, fVarA, Long.MAX_VALUE);
                a(bVar);
                return lVar2;
            }
            a(bVar);
        }
        return null;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // io.odeeo.internal.f0.g, io.odeeo.internal.g.d
    public void queueInputBuffer(k kVar) throws io.odeeo.internal.f0.h {
        io.odeeo.internal.s0.a.checkArgument(kVar == this.f72162d);
        b bVar = (b) kVar;
        if (bVar.isDecodeOnly()) {
            a(bVar);
        } else {
            long j10 = this.f72164f;
            this.f72164f = 1 + j10;
            bVar.f72165j = j10;
            this.f72161c.add(bVar);
        }
        this.f72162d = null;
    }

    public void a(l lVar) {
        lVar.clear();
        this.f72160b.add(lVar);
    }
}
