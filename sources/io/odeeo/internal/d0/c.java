package io.odeeo.internal.d0;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import io.odeeo.internal.c0.f;
import io.odeeo.internal.c0.n;
import io.odeeo.internal.c0.o;
import io.odeeo.internal.c0.r;
import io.odeeo.internal.c0.t;
import io.odeeo.internal.c0.v;
import io.odeeo.internal.d.y0;
import io.odeeo.internal.d.z;
import io.odeeo.internal.d0.a;
import io.odeeo.internal.d0.b;
import io.odeeo.internal.r0.b0;
import io.odeeo.internal.r0.m;
import io.odeeo.internal.s0.g0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public final class c extends f<t.a> {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final t.a f71499v = new t.a(new Object());

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final t f71500j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final v f71501k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final io.odeeo.internal.d0.b f71502l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final io.odeeo.internal.q0.a f71503m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final m f71504n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Object f71505o;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    public d f71508r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    public y0 f71509s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @Nullable
    public io.odeeo.internal.d0.a f71510t;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Handler f71506p = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final y0.b f71507q = new y0.b();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public b[][] f71511u = new b[0][];

    public static final class a extends IOException {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f71512a;

        public a(int i10, Exception exc) {
            super(exc);
            this.f71512a = i10;
        }

        public static a createForAd(Exception exc) {
            return new a(0, exc);
        }

        public static a createForAdGroup(Exception exc, int i10) {
            return new a(1, new IOException("Failed to load ad group " + i10, exc));
        }

        public static a createForAllAds(Exception exc) {
            return new a(2, exc);
        }

        public static a createForUnexpected(RuntimeException runtimeException) {
            return new a(3, runtimeException);
        }

        public RuntimeException getRuntimeExceptionForUnexpected() {
            io.odeeo.internal.s0.a.checkState(this.f71512a == 3);
            return (RuntimeException) io.odeeo.internal.s0.a.checkNotNull(getCause());
        }
    }

    public final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final t.a f71513a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List<o> f71514b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Uri f71515c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public t f71516d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public y0 f71517e;

        public b(t.a aVar) {
            this.f71513a = aVar;
        }

        public r createMediaPeriod(t.a aVar, io.odeeo.internal.r0.b bVar, long j10) {
            o oVar = new o(aVar, bVar, j10);
            this.f71514b.add(oVar);
            t tVar = this.f71516d;
            if (tVar != null) {
                oVar.setMediaSource(tVar);
                oVar.setPrepareListener(c.this.new C0950c((Uri) io.odeeo.internal.s0.a.checkNotNull(this.f71515c)));
            }
            y0 y0Var = this.f71517e;
            if (y0Var != null) {
                oVar.createPeriod(new t.a(y0Var.getUidOfPeriod(0), aVar.f70667d));
            }
            return oVar;
        }

        public long getDurationUs() {
            y0 y0Var = this.f71517e;
            if (y0Var == null) {
                return -9223372036854775807L;
            }
            return y0Var.getPeriod(0, c.this.f71507q).getDurationUs();
        }

        public void handleSourceInfoRefresh(y0 y0Var) {
            io.odeeo.internal.s0.a.checkArgument(y0Var.getPeriodCount() == 1);
            if (this.f71517e == null) {
                Object uidOfPeriod = y0Var.getUidOfPeriod(0);
                for (int i10 = 0; i10 < this.f71514b.size(); i10++) {
                    o oVar = this.f71514b.get(i10);
                    oVar.createPeriod(new t.a(uidOfPeriod, oVar.f70635a.f70667d));
                }
            }
            this.f71517e = y0Var;
        }

        public boolean hasMediaSource() {
            return this.f71516d != null;
        }

        public void initializeWithMediaSource(t tVar, Uri uri) {
            this.f71516d = tVar;
            this.f71515c = uri;
            for (int i10 = 0; i10 < this.f71514b.size(); i10++) {
                o oVar = this.f71514b.get(i10);
                oVar.setMediaSource(tVar);
                oVar.setPrepareListener(c.this.new C0950c(uri));
            }
            c.this.a(this.f71513a, tVar);
        }

        public boolean isInactive() {
            return this.f71514b.isEmpty();
        }

        public void release() {
            if (hasMediaSource()) {
                c.this.a(this.f71513a);
            }
        }

        public void releaseMediaPeriod(o oVar) {
            this.f71514b.remove(oVar);
            oVar.releasePeriod();
        }
    }

    /* JADX INFO: renamed from: io.odeeo.internal.d0.c$c, reason: collision with other inner class name */
    public final class C0950c implements o.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f71519a;

        public C0950c(Uri uri) {
            this.f71519a = uri;
        }

        @Override // io.odeeo.internal.c0.o.a
        public void onPrepareComplete(final t.a aVar) {
            c.this.f71506p.post(new Runnable() { // from class: ab.f
                @Override // java.lang.Runnable
                public final void run() {
                    this.f3425a.a(aVar);
                }
            });
        }

        @Override // io.odeeo.internal.c0.o.a
        public void onPrepareError(final t.a aVar, final IOException iOException) {
            c.this.b(aVar).loadError(new n(n.getNewId(), new m(this.f71519a), SystemClock.elapsedRealtime()), 6, (IOException) a.createForAd(iOException), true);
            c.this.f71506p.post(new Runnable() { // from class: ab.e
                @Override // java.lang.Runnable
                public final void run() {
                    this.f3422a.a(aVar, iOException);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(t.a aVar) {
            c.this.f71502l.handlePrepareComplete(c.this, aVar.f70665b, aVar.f70666c);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(t.a aVar, IOException iOException) {
            c.this.f71502l.handlePrepareError(c.this, aVar.f70665b, aVar.f70666c, iOException);
        }
    }

    public final class d implements b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Handler f71521a = g0.createHandlerForCurrentLooper();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public volatile boolean f71522b;

        public d() {
        }

        @Override // io.odeeo.internal.d0.b.a
        public /* bridge */ /* synthetic */ void onAdClicked() {
            super.onAdClicked();
        }

        @Override // io.odeeo.internal.d0.b.a
        public void onAdLoadError(a aVar, m mVar) {
            if (this.f71522b) {
                return;
            }
            c.this.b((t.a) null).loadError(new n(n.getNewId(), mVar, SystemClock.elapsedRealtime()), 6, (IOException) aVar, true);
        }

        @Override // io.odeeo.internal.d0.b.a
        public void onAdPlaybackState(final io.odeeo.internal.d0.a aVar) {
            if (this.f71522b) {
                return;
            }
            this.f71521a.post(new Runnable() { // from class: ab.g
                @Override // java.lang.Runnable
                public final void run() {
                    this.f3427a.a(aVar);
                }
            });
        }

        @Override // io.odeeo.internal.d0.b.a
        public /* bridge */ /* synthetic */ void onAdTapped() {
            super.onAdTapped();
        }

        public void stop() {
            this.f71522b = true;
            this.f71521a.removeCallbacksAndMessages(null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(io.odeeo.internal.d0.a aVar) {
            if (this.f71522b) {
                return;
            }
            c.this.a(aVar);
        }
    }

    public c(t tVar, m mVar, Object obj, v vVar, io.odeeo.internal.d0.b bVar, io.odeeo.internal.q0.a aVar) {
        this.f71500j = tVar;
        this.f71501k = vVar;
        this.f71502l = bVar;
        this.f71503m = aVar;
        this.f71504n = mVar;
        this.f71505o = obj;
        bVar.setSupportedContentTypes(vVar.getSupportedTypes());
    }

    @Override // io.odeeo.internal.c0.a, io.odeeo.internal.c0.t
    public r createPeriod(t.a aVar, io.odeeo.internal.r0.b bVar, long j10) {
        if (((io.odeeo.internal.d0.a) io.odeeo.internal.s0.a.checkNotNull(this.f71510t)).f71486b <= 0 || !aVar.isAd()) {
            o oVar = new o(aVar, bVar, j10);
            oVar.setMediaSource(this.f71500j);
            oVar.createPeriod(aVar);
            return oVar;
        }
        int i10 = aVar.f70665b;
        int i11 = aVar.f70666c;
        b[][] bVarArr = this.f71511u;
        b[] bVarArr2 = bVarArr[i10];
        if (bVarArr2.length <= i11) {
            bVarArr[i10] = (b[]) Arrays.copyOf(bVarArr2, i11 + 1);
        }
        b bVar2 = this.f71511u[i10][i11];
        if (bVar2 == null) {
            bVar2 = new b(aVar);
            this.f71511u[i10][i11] = bVar2;
            e();
        }
        return bVar2.createMediaPeriod(aVar, bVar, j10);
    }

    public final long[][] d() {
        long[][] jArr = new long[this.f71511u.length][];
        int i10 = 0;
        while (true) {
            b[][] bVarArr = this.f71511u;
            if (i10 >= bVarArr.length) {
                return jArr;
            }
            jArr[i10] = new long[bVarArr[i10].length];
            int i11 = 0;
            while (true) {
                b[] bVarArr2 = this.f71511u[i10];
                if (i11 < bVarArr2.length) {
                    b bVar = bVarArr2[i11];
                    jArr[i10][i11] = bVar == null ? -9223372036854775807L : bVar.getDurationUs();
                    i11++;
                }
            }
            i10++;
        }
    }

    @Override // io.odeeo.internal.c0.a, io.odeeo.internal.c0.t
    public z getMediaItem() {
        return this.f71500j.getMediaItem();
    }

    @Override // io.odeeo.internal.c0.f, io.odeeo.internal.c0.a
    public void prepareSourceInternal(@Nullable b0 b0Var) {
        super.prepareSourceInternal(b0Var);
        final d dVar = new d();
        this.f71508r = dVar;
        a(f71499v, this.f71500j);
        this.f71506p.post(new Runnable() { // from class: ab.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f3418a.a(dVar);
            }
        });
    }

    @Override // io.odeeo.internal.c0.a, io.odeeo.internal.c0.t
    public void releasePeriod(r rVar) {
        o oVar = (o) rVar;
        t.a aVar = oVar.f70635a;
        if (!aVar.isAd()) {
            oVar.releasePeriod();
            return;
        }
        b bVar = (b) io.odeeo.internal.s0.a.checkNotNull(this.f71511u[aVar.f70665b][aVar.f70666c]);
        bVar.releaseMediaPeriod(oVar);
        if (bVar.isInactive()) {
            bVar.release();
            this.f71511u[aVar.f70665b][aVar.f70666c] = null;
        }
    }

    @Override // io.odeeo.internal.c0.f, io.odeeo.internal.c0.a
    public void releaseSourceInternal() {
        super.releaseSourceInternal();
        final d dVar = (d) io.odeeo.internal.s0.a.checkNotNull(this.f71508r);
        this.f71508r = null;
        dVar.stop();
        this.f71509s = null;
        this.f71510t = null;
        this.f71511u = new b[0][];
        this.f71506p.post(new Runnable() { // from class: ab.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f3420a.b(dVar);
            }
        });
    }

    public final void e() {
        Uri uri;
        io.odeeo.internal.d0.a aVar = this.f71510t;
        if (aVar == null) {
            return;
        }
        for (int i10 = 0; i10 < this.f71511u.length; i10++) {
            int i11 = 0;
            while (true) {
                b[] bVarArr = this.f71511u[i10];
                if (i11 < bVarArr.length) {
                    b bVar = bVarArr[i11];
                    a.C0949a adGroup = aVar.getAdGroup(i10);
                    if (bVar != null && !bVar.hasMediaSource()) {
                        Uri[] uriArr = adGroup.f71494c;
                        if (i11 < uriArr.length && (uri = uriArr[i11]) != null) {
                            z.c uri2 = new z.c().setUri(uri);
                            z.h hVar = this.f71500j.getMediaItem().f71387b;
                            if (hVar != null) {
                                uri2.setDrmConfiguration(hVar.f71455c);
                            }
                            bVar.initializeWithMediaSource(this.f71501k.createMediaSource(uri2.build()), uri);
                        }
                    }
                    i11++;
                }
            }
        }
    }

    public final void f() {
        y0 y0Var = this.f71509s;
        io.odeeo.internal.d0.a aVar = this.f71510t;
        if (aVar == null || y0Var == null) {
            return;
        }
        if (aVar.f71486b == 0) {
            a(y0Var);
        } else {
            this.f71510t = aVar.withAdDurationsUs(d());
            a((y0) new io.odeeo.internal.d0.d(y0Var, this.f71510t));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(d dVar) {
        this.f71502l.stop(this, dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(d dVar) {
        this.f71502l.start(this, this.f71504n, this.f71505o, this.f71503m, dVar);
    }

    @Override // io.odeeo.internal.c0.f
    public void a(t.a aVar, t tVar, y0 y0Var) {
        if (aVar.isAd()) {
            ((b) io.odeeo.internal.s0.a.checkNotNull(this.f71511u[aVar.f70665b][aVar.f70666c])).handleSourceInfoRefresh(y0Var);
        } else {
            io.odeeo.internal.s0.a.checkArgument(y0Var.getPeriodCount() == 1);
            this.f71509s = y0Var;
        }
        f();
    }

    @Override // io.odeeo.internal.c0.f
    public t.a a(t.a aVar, t.a aVar2) {
        return aVar.isAd() ? aVar : aVar2;
    }

    public final void a(io.odeeo.internal.d0.a aVar) {
        io.odeeo.internal.d0.a aVar2 = this.f71510t;
        if (aVar2 == null) {
            b[][] bVarArr = new b[aVar.f71486b][];
            this.f71511u = bVarArr;
            Arrays.fill(bVarArr, new b[0]);
        } else {
            io.odeeo.internal.s0.a.checkState(aVar.f71486b == aVar2.f71486b);
        }
        this.f71510t = aVar;
        e();
        f();
    }
}
