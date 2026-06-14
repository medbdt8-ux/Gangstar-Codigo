package io.odeeo.internal.f0;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.Nullable;
import io.odeeo.internal.d.q0;
import io.odeeo.internal.d.t;
import io.odeeo.internal.d.u;
import io.odeeo.internal.s0.g0;
import io.odeeo.internal.s0.p;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public final class n extends io.odeeo.internal.d.e implements Handler.Callback {
    public int A;
    public long B;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    public final Handler f71936n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final m f71937o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final i f71938p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final u f71939q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f71940r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f71941s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f71942t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f71943u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    public t f71944v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    public g f71945w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    public k f71946x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    public l f71947y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Nullable
    public l f71948z;

    public n(m mVar, @Nullable Looper looper) {
        this(mVar, looper, i.f71921a);
    }

    @Override // io.odeeo.internal.d.e
    public void a(t[] tVarArr, long j10, long j11) {
        this.f71944v = tVarArr[0];
        if (this.f71945w != null) {
            this.f71943u = 1;
        } else {
            l();
        }
    }

    public final void b(List<a> list) {
        Handler handler = this.f71936n;
        if (handler != null) {
            handler.obtainMessage(0, list).sendToTarget();
        } else {
            a(list);
        }
    }

    @Override // io.odeeo.internal.d.e
    public void f() {
        this.f71944v = null;
        this.B = -9223372036854775807L;
        j();
        n();
    }

    @Override // io.odeeo.internal.d.e, io.odeeo.internal.d.p0, io.odeeo.internal.d.q0
    public String getName() {
        return "TextRenderer";
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 0) {
            throw new IllegalStateException();
        }
        a((List<a>) message.obj);
        return true;
    }

    @Override // io.odeeo.internal.d.e, io.odeeo.internal.d.p0
    public boolean isEnded() {
        return this.f71941s;
    }

    @Override // io.odeeo.internal.d.e, io.odeeo.internal.d.p0
    public boolean isReady() {
        return true;
    }

    public final void j() {
        b(Collections.emptyList());
    }

    public final long k() {
        if (this.A == -1) {
            return Long.MAX_VALUE;
        }
        io.odeeo.internal.s0.a.checkNotNull(this.f71947y);
        if (this.A >= this.f71947y.getEventTimeCount()) {
            return Long.MAX_VALUE;
        }
        return this.f71947y.getEventTime(this.A);
    }

    public final void l() {
        this.f71942t = true;
        this.f71945w = this.f71938p.createDecoder((t) io.odeeo.internal.s0.a.checkNotNull(this.f71944v));
    }

    public final void m() {
        this.f71946x = null;
        this.A = -1;
        l lVar = this.f71947y;
        if (lVar != null) {
            lVar.release();
            this.f71947y = null;
        }
        l lVar2 = this.f71948z;
        if (lVar2 != null) {
            lVar2.release();
            this.f71948z = null;
        }
    }

    public final void n() {
        m();
        ((g) io.odeeo.internal.s0.a.checkNotNull(this.f71945w)).release();
        this.f71945w = null;
        this.f71943u = 0;
    }

    public final void o() {
        n();
        l();
    }

    @Override // io.odeeo.internal.d.e, io.odeeo.internal.d.p0
    public void render(long j10, long j11) throws io.odeeo.internal.g.f {
        boolean z10;
        if (isCurrentStreamFinal()) {
            long j12 = this.B;
            if (j12 != -9223372036854775807L && j10 >= j12) {
                m();
                this.f71941s = true;
            }
        }
        if (this.f71941s) {
            return;
        }
        if (this.f71948z == null) {
            ((g) io.odeeo.internal.s0.a.checkNotNull(this.f71945w)).setPositionUs(j10);
            try {
                this.f71948z = (l) ((g) io.odeeo.internal.s0.a.checkNotNull(this.f71945w)).dequeueOutputBuffer();
            } catch (h e10) {
                a(e10);
                return;
            }
        }
        if (getState() != 2) {
            return;
        }
        if (this.f71947y != null) {
            long jK = k();
            z10 = false;
            while (jK <= j10) {
                this.A++;
                jK = k();
                z10 = true;
            }
        } else {
            z10 = false;
        }
        l lVar = this.f71948z;
        if (lVar != null) {
            if (lVar.isEndOfStream()) {
                if (!z10 && k() == Long.MAX_VALUE) {
                    if (this.f71943u == 2) {
                        o();
                    } else {
                        m();
                        this.f71941s = true;
                    }
                }
            } else if (lVar.f72054b <= j10) {
                l lVar2 = this.f71947y;
                if (lVar2 != null) {
                    lVar2.release();
                }
                this.A = lVar.getNextEventTimeIndex(j10);
                this.f71947y = lVar;
                this.f71948z = null;
                z10 = true;
            }
        }
        if (z10) {
            io.odeeo.internal.s0.a.checkNotNull(this.f71947y);
            b(this.f71947y.getCues(j10));
        }
        if (this.f71943u == 2) {
            return;
        }
        while (!this.f71940r) {
            try {
                k kVar = this.f71946x;
                if (kVar == null) {
                    kVar = (k) ((g) io.odeeo.internal.s0.a.checkNotNull(this.f71945w)).dequeueInputBuffer();
                    if (kVar == null) {
                        return;
                    } else {
                        this.f71946x = kVar;
                    }
                }
                if (this.f71943u == 1) {
                    kVar.setFlags(4);
                    ((g) io.odeeo.internal.s0.a.checkNotNull(this.f71945w)).queueInputBuffer(kVar);
                    this.f71946x = null;
                    this.f71943u = 2;
                    return;
                }
                int iA = a(this.f71939q, kVar, 0);
                if (iA == -4) {
                    if (kVar.isEndOfStream()) {
                        this.f71940r = true;
                        this.f71942t = false;
                    } else {
                        t tVar = this.f71939q.f71297b;
                        if (tVar == null) {
                            return;
                        }
                        kVar.f71933i = tVar.f71252p;
                        kVar.flip();
                        this.f71942t &= !kVar.isKeyFrame();
                    }
                    if (!this.f71942t) {
                        ((g) io.odeeo.internal.s0.a.checkNotNull(this.f71945w)).queueInputBuffer(kVar);
                        this.f71946x = null;
                    }
                } else if (iA == -3) {
                    return;
                }
            } catch (h e11) {
                a(e11);
                return;
            }
        }
    }

    public void setFinalStreamEndPositionUs(long j10) {
        io.odeeo.internal.s0.a.checkState(isCurrentStreamFinal());
        this.B = j10;
    }

    @Override // io.odeeo.internal.d.e, io.odeeo.internal.d.q0
    public int supportsFormat(t tVar) {
        if (this.f71938p.supportsFormat(tVar)) {
            return q0.create(tVar.E == 0 ? 4 : 2);
        }
        return io.odeeo.internal.s0.t.isText(tVar.f71248l) ? q0.create(1) : q0.create(0);
    }

    public n(m mVar, @Nullable Looper looper, i iVar) {
        super(3);
        this.f71937o = (m) io.odeeo.internal.s0.a.checkNotNull(mVar);
        this.f71936n = looper == null ? null : g0.createHandler(looper, this);
        this.f71938p = iVar;
        this.f71939q = new u();
        this.B = -9223372036854775807L;
    }

    @Override // io.odeeo.internal.d.e
    public void a(long j10, boolean z10) {
        j();
        this.f71940r = false;
        this.f71941s = false;
        this.B = -9223372036854775807L;
        if (this.f71943u != 0) {
            o();
        } else {
            m();
            ((g) io.odeeo.internal.s0.a.checkNotNull(this.f71945w)).flush();
        }
    }

    public final void a(List<a> list) {
        this.f71937o.onCues(list);
    }

    public final void a(h hVar) {
        p.e("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.f71944v, hVar);
        j();
        o();
    }
}
