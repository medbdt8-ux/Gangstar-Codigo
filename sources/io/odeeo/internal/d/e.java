package io.odeeo.internal.d;

import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public abstract class e implements p0, q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f70947a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public r0 f70949c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f70950e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f70951f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public io.odeeo.internal.c0.d0 f70952g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public t[] f70953h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f70954i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f70955j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f70957l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f70958m;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u f70948b = new u();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f70956k = Long.MIN_VALUE;

    public e(int i10) {
        this.f70947a = i10;
    }

    public void a(long j10, boolean z10) throws n {
    }

    public final u b() {
        this.f70948b.clear();
        return this.f70948b;
    }

    public final int c() {
        return this.f70950e;
    }

    public final t[] d() {
        return (t[]) io.odeeo.internal.s0.a.checkNotNull(this.f70953h);
    }

    @Override // io.odeeo.internal.d.p0
    public final void disable() {
        io.odeeo.internal.s0.a.checkState(this.f70951f == 1);
        this.f70948b.clear();
        this.f70951f = 0;
        this.f70952g = null;
        this.f70953h = null;
        this.f70957l = false;
        f();
    }

    public final boolean e() {
        return hasReadStreamToEnd() ? this.f70957l : ((io.odeeo.internal.c0.d0) io.odeeo.internal.s0.a.checkNotNull(this.f70952g)).isReady();
    }

    @Override // io.odeeo.internal.d.p0
    public final void enable(r0 r0Var, t[] tVarArr, io.odeeo.internal.c0.d0 d0Var, long j10, boolean z10, boolean z11, long j11, long j12) throws n {
        io.odeeo.internal.s0.a.checkState(this.f70951f == 0);
        this.f70949c = r0Var;
        this.f70951f = 1;
        this.f70955j = j10;
        a(z10, z11);
        replaceStream(tVarArr, d0Var, j11, j12);
        a(j10, z10);
    }

    public void f() {
    }

    public void g() {
    }

    @Override // io.odeeo.internal.d.p0
    public final q0 getCapabilities() {
        return this;
    }

    @Override // io.odeeo.internal.d.p0
    @Nullable
    public io.odeeo.internal.s0.r getMediaClock() {
        return null;
    }

    @Override // io.odeeo.internal.d.p0, io.odeeo.internal.d.q0
    public abstract /* synthetic */ String getName();

    @Override // io.odeeo.internal.d.p0
    public final long getReadingPositionUs() {
        return this.f70956k;
    }

    @Override // io.odeeo.internal.d.p0
    public final int getState() {
        return this.f70951f;
    }

    @Override // io.odeeo.internal.d.p0
    @Nullable
    public final io.odeeo.internal.c0.d0 getStream() {
        return this.f70952g;
    }

    @Override // io.odeeo.internal.d.p0, io.odeeo.internal.d.q0
    public final int getTrackType() {
        return this.f70947a;
    }

    public void h() throws n {
    }

    @Override // io.odeeo.internal.d.p0, io.odeeo.internal.d.m0.b
    public void handleMessage(int i10, @Nullable Object obj) throws n {
    }

    @Override // io.odeeo.internal.d.p0
    public final boolean hasReadStreamToEnd() {
        return this.f70956k == Long.MIN_VALUE;
    }

    public void i() {
    }

    @Override // io.odeeo.internal.d.p0
    public final boolean isCurrentStreamFinal() {
        return this.f70957l;
    }

    @Override // io.odeeo.internal.d.p0
    public abstract /* synthetic */ boolean isEnded();

    @Override // io.odeeo.internal.d.p0
    public abstract /* synthetic */ boolean isReady();

    @Override // io.odeeo.internal.d.p0
    public final void maybeThrowStreamError() throws IOException {
        ((io.odeeo.internal.c0.d0) io.odeeo.internal.s0.a.checkNotNull(this.f70952g)).maybeThrowError();
    }

    @Override // io.odeeo.internal.d.p0
    public abstract /* synthetic */ void render(long j10, long j11) throws n;

    @Override // io.odeeo.internal.d.p0
    public final void replaceStream(t[] tVarArr, io.odeeo.internal.c0.d0 d0Var, long j10, long j11) throws n {
        io.odeeo.internal.s0.a.checkState(!this.f70957l);
        this.f70952g = d0Var;
        if (this.f70956k == Long.MIN_VALUE) {
            this.f70956k = j10;
        }
        this.f70953h = tVarArr;
        this.f70954i = j11;
        a(tVarArr, j10, j11);
    }

    @Override // io.odeeo.internal.d.p0
    public final void reset() {
        io.odeeo.internal.s0.a.checkState(this.f70951f == 0);
        this.f70948b.clear();
        g();
    }

    @Override // io.odeeo.internal.d.p0
    public final void resetPosition(long j10) throws n {
        this.f70957l = false;
        this.f70955j = j10;
        this.f70956k = j10;
        a(j10, false);
    }

    @Override // io.odeeo.internal.d.p0
    public final void setCurrentStreamFinal() {
        this.f70957l = true;
    }

    @Override // io.odeeo.internal.d.p0
    public final void setIndex(int i10) {
        this.f70950e = i10;
    }

    @Override // io.odeeo.internal.d.p0
    public /* bridge */ /* synthetic */ void setPlaybackSpeed(float f10, float f11) throws n {
        super.setPlaybackSpeed(f10, f11);
    }

    @Override // io.odeeo.internal.d.p0
    public final void start() throws n {
        io.odeeo.internal.s0.a.checkState(this.f70951f == 1);
        this.f70951f = 2;
        h();
    }

    @Override // io.odeeo.internal.d.p0
    public final void stop() {
        io.odeeo.internal.s0.a.checkState(this.f70951f == 2);
        this.f70951f = 1;
        i();
    }

    @Override // io.odeeo.internal.d.q0
    public abstract /* synthetic */ int supportsFormat(t tVar) throws n;

    @Override // io.odeeo.internal.d.q0
    public int supportsMixedMimeTypeAdaptation() throws n {
        return 0;
    }

    public void a(boolean z10, boolean z11) throws n {
    }

    public void a(t[] tVarArr, long j10, long j11) throws n {
    }

    public final r0 a() {
        return (r0) io.odeeo.internal.s0.a.checkNotNull(this.f70949c);
    }

    public final n a(Throwable th, @Nullable t tVar, int i10) {
        return a(th, tVar, false, i10);
    }

    public final n a(Throwable th, @Nullable t tVar, boolean z10, int i10) {
        int formatSupport;
        if (tVar == null || this.f70958m) {
            formatSupport = 4;
        } else {
            this.f70958m = true;
            try {
                formatSupport = q0.getFormatSupport(supportsFormat(tVar));
            } catch (n unused) {
                formatSupport = 4;
            } finally {
                this.f70958m = false;
            }
        }
        return n.createForRenderer(th, getName(), c(), tVar, formatSupport, z10, i10);
    }

    public final int a(u uVar, io.odeeo.internal.g.g gVar, int i10) {
        int data = ((io.odeeo.internal.c0.d0) io.odeeo.internal.s0.a.checkNotNull(this.f70952g)).readData(uVar, gVar, i10);
        if (data == -4) {
            if (gVar.isEndOfStream()) {
                this.f70956k = Long.MIN_VALUE;
                return this.f70957l ? -4 : -3;
            }
            long j10 = gVar.f72048e + this.f70954i;
            gVar.f72048e = j10;
            this.f70956k = Math.max(this.f70956k, j10);
        } else if (data == -5) {
            t tVar = (t) io.odeeo.internal.s0.a.checkNotNull(uVar.f71297b);
            if (tVar.f71252p != Long.MAX_VALUE) {
                uVar.f71297b = tVar.buildUpon().setSubsampleOffsetUs(tVar.f71252p + this.f70954i).build();
            }
        }
        return data;
    }

    public int a(long j10) {
        return ((io.odeeo.internal.c0.d0) io.odeeo.internal.s0.a.checkNotNull(this.f70952g)).skipData(j10 - this.f70954i);
    }
}
