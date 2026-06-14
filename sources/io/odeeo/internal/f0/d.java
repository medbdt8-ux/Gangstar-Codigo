package io.odeeo.internal.f0;

import androidx.annotation.Nullable;
import io.odeeo.internal.w0.h1;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public final class d implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.odeeo.internal.f0.b f71911a = new io.odeeo.internal.f0.b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f71912b = new k();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Deque<l> f71913c = new ArrayDeque();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f71914d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f71915e;

    public class a extends l {
        public a() {
        }

        @Override // io.odeeo.internal.g.h
        public void release() {
            d.this.a(this);
        }
    }

    public static final class b implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f71917a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final h1<io.odeeo.internal.f0.a> f71918b;

        public b(long j10, h1<io.odeeo.internal.f0.a> h1Var) {
            this.f71917a = j10;
            this.f71918b = h1Var;
        }

        @Override // io.odeeo.internal.f0.f
        public List<io.odeeo.internal.f0.a> getCues(long j10) {
            return j10 >= this.f71917a ? this.f71918b : h1.of();
        }

        @Override // io.odeeo.internal.f0.f
        public long getEventTime(int i10) {
            io.odeeo.internal.s0.a.checkArgument(i10 == 0);
            return this.f71917a;
        }

        @Override // io.odeeo.internal.f0.f
        public int getEventTimeCount() {
            return 1;
        }

        @Override // io.odeeo.internal.f0.f
        public int getNextEventTimeIndex(long j10) {
            return this.f71917a > j10 ? 0 : -1;
        }
    }

    public d() {
        for (int i10 = 0; i10 < 2; i10++) {
            this.f71913c.addFirst(new a());
        }
        this.f71914d = 0;
    }

    @Override // io.odeeo.internal.f0.g, io.odeeo.internal.g.d
    public void flush() {
        io.odeeo.internal.s0.a.checkState(!this.f71915e);
        this.f71912b.clear();
        this.f71914d = 0;
    }

    @Override // io.odeeo.internal.f0.g, io.odeeo.internal.g.d
    public String getName() {
        return "ExoplayerCuesDecoder";
    }

    @Override // io.odeeo.internal.f0.g, io.odeeo.internal.g.d
    public void release() {
        this.f71915e = true;
    }

    @Override // io.odeeo.internal.f0.g
    public void setPositionUs(long j10) {
    }

    public final void a(l lVar) {
        io.odeeo.internal.s0.a.checkState(this.f71913c.size() < 2);
        io.odeeo.internal.s0.a.checkArgument(!this.f71913c.contains(lVar));
        lVar.clear();
        this.f71913c.addFirst(lVar);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // io.odeeo.internal.f0.g, io.odeeo.internal.g.d
    @Nullable
    public k dequeueInputBuffer() throws h {
        io.odeeo.internal.s0.a.checkState(!this.f71915e);
        if (this.f71914d != 0) {
            return null;
        }
        this.f71914d = 1;
        return this.f71912b;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // io.odeeo.internal.f0.g, io.odeeo.internal.g.d
    @Nullable
    public l dequeueOutputBuffer() throws h {
        io.odeeo.internal.s0.a.checkState(!this.f71915e);
        if (this.f71914d != 2 || this.f71913c.isEmpty()) {
            return null;
        }
        l lVarRemoveFirst = this.f71913c.removeFirst();
        if (this.f71912b.isEndOfStream()) {
            lVarRemoveFirst.addFlag(4);
        } else {
            k kVar = this.f71912b;
            lVarRemoveFirst.setContent(this.f71912b.f72048e, new b(kVar.f72048e, this.f71911a.decode(((ByteBuffer) io.odeeo.internal.s0.a.checkNotNull(kVar.f72046c)).array())), 0L);
        }
        this.f71912b.clear();
        this.f71914d = 0;
        return lVarRemoveFirst;
    }

    @Override // io.odeeo.internal.f0.g, io.odeeo.internal.g.d
    public void queueInputBuffer(k kVar) throws h {
        io.odeeo.internal.s0.a.checkState(!this.f71915e);
        io.odeeo.internal.s0.a.checkState(this.f71914d == 1);
        io.odeeo.internal.s0.a.checkArgument(this.f71912b == kVar);
        this.f71914d = 2;
    }
}
