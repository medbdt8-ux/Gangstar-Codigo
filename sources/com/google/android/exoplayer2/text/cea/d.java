package com.google.android.exoplayer2.text.cea;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.text.cea.d;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayDeque;
import java.util.PriorityQueue;
import k2.f;
import z2.i;
import z2.j;
import z2.m;
import z2.n;

/* JADX INFO: loaded from: classes5.dex */
abstract class d implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayDeque f24046a = new ArrayDeque();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayDeque f24047b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final PriorityQueue f24048c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f24049d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f24050e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f24051f;

    private static final class b extends m implements Comparable {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private long f24052k;

        private b() {
        }

        @Override // java.lang.Comparable
        public int compareTo(b bVar) {
            if (isEndOfStream() != bVar.isEndOfStream()) {
                return isEndOfStream() ? 1 : -1;
            }
            long j10 = this.f21780f - bVar.f21780f;
            if (j10 == 0) {
                j10 = this.f24052k - bVar.f24052k;
                if (j10 == 0) {
                    return 0;
                }
            }
            return j10 > 0 ? 1 : -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class c extends n {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private f.a f24053g;

        public c(f.a aVar) {
            this.f24053g = aVar;
        }

        @Override // k2.f
        public final void release() {
            this.f24053g.releaseOutputBuffer(this);
        }
    }

    public d() {
        for (int i10 = 0; i10 < 10; i10++) {
            this.f24046a.add(new b());
        }
        this.f24047b = new ArrayDeque();
        for (int i11 = 0; i11 < 2; i11++) {
            this.f24047b.add(new c(new f.a() { // from class: com.google.android.exoplayer2.text.cea.c
                @Override // k2.f.a
                public final void releaseOutputBuffer(f fVar) {
                    this.f24045a.g((d.c) fVar);
                }
            }));
        }
        this.f24048c = new PriorityQueue();
    }

    private void f(b bVar) {
        bVar.clear();
        this.f24046a.add(bVar);
    }

    protected abstract i a();

    protected abstract void b(m mVar);

    protected final n c() {
        return (n) this.f24047b.pollFirst();
    }

    protected final long d() {
        return this.f24050e;
    }

    protected abstract boolean e();

    @Override // z2.j, k2.d
    public void flush() {
        this.f24051f = 0L;
        this.f24050e = 0L;
        while (!this.f24048c.isEmpty()) {
            f((b) Util.castNonNull((b) this.f24048c.poll()));
        }
        b bVar = this.f24049d;
        if (bVar != null) {
            f(bVar);
            this.f24049d = null;
        }
    }

    protected void g(n nVar) {
        nVar.clear();
        this.f24047b.add(nVar);
    }

    @Override // z2.j, k2.d
    public abstract String getName();

    @Override // z2.j, k2.d
    public void release() {
    }

    @Override // z2.j
    public void setPositionUs(long j10) {
        this.f24050e = j10;
    }

    @Override // z2.j, k2.d
    @Nullable
    public m dequeueInputBuffer() throws SubtitleDecoderException {
        Assertions.checkState(this.f24049d == null);
        if (this.f24046a.isEmpty()) {
            return null;
        }
        b bVar = (b) this.f24046a.pollFirst();
        this.f24049d = bVar;
        return bVar;
    }

    @Override // z2.j, k2.d
    @Nullable
    public n dequeueOutputBuffer() throws SubtitleDecoderException {
        if (this.f24047b.isEmpty()) {
            return null;
        }
        while (!this.f24048c.isEmpty() && ((b) Util.castNonNull((b) this.f24048c.peek())).f21780f <= this.f24050e) {
            b bVar = (b) Util.castNonNull((b) this.f24048c.poll());
            if (bVar.isEndOfStream()) {
                n nVar = (n) Util.castNonNull((n) this.f24047b.pollFirst());
                nVar.addFlag(4);
                f(bVar);
                return nVar;
            }
            b(bVar);
            if (e()) {
                i iVarA = a();
                n nVar2 = (n) Util.castNonNull((n) this.f24047b.pollFirst());
                nVar2.setContent(bVar.f21780f, iVarA, Long.MAX_VALUE);
                f(bVar);
                return nVar2;
            }
            f(bVar);
        }
        return null;
    }

    @Override // z2.j, k2.d
    public void queueInputBuffer(m mVar) throws SubtitleDecoderException {
        Assertions.checkArgument(mVar == this.f24049d);
        b bVar = (b) mVar;
        if (bVar.isDecodeOnly()) {
            f(bVar);
        } else {
            long j10 = this.f24051f;
            this.f24051f = 1 + j10;
            bVar.f24052k = j10;
            this.f24048c.add(bVar);
        }
        this.f24049d = null;
    }
}
