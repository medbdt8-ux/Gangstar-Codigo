package io.odeeo.internal.t0;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Point;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import android.view.Surface;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.media3.common.MimeTypes;
import androidx.work.WorkRequest;
import com.google.android.gms.common.Scopes;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.services.core.di.ServiceProvider;
import io.odeeo.internal.d.n;
import io.odeeo.internal.d.q0;
import io.odeeo.internal.d.t;
import io.odeeo.internal.d.u;
import io.odeeo.internal.s0.f0;
import io.odeeo.internal.s0.g0;
import io.odeeo.internal.s0.p;
import io.odeeo.internal.s0.s;
import io.odeeo.internal.t.h;
import io.odeeo.internal.t.m;
import io.odeeo.internal.t0.l;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public class h extends io.odeeo.internal.t.k {

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    public static final int[] f75181p1 = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};

    /* JADX INFO: renamed from: q1, reason: collision with root package name */
    public static boolean f75182q1;

    /* JADX INFO: renamed from: r1, reason: collision with root package name */
    public static boolean f75183r1;
    public final Context G0;
    public final k H0;
    public final l.a I0;
    public final long J0;
    public final int K0;
    public final boolean L0;
    public a M0;
    public boolean N0;
    public boolean O0;

    @Nullable
    public Surface P0;

    @Nullable
    public d Q0;
    public boolean R0;
    public int S0;
    public boolean T0;
    public boolean U0;
    public boolean V0;
    public long W0;
    public long X0;
    public long Y0;
    public int Z0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    public int f75184a1;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public int f75185b1;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    public long f75186c1;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public long f75187d1;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    public long f75188e1;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    public int f75189f1;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    public int f75190g1;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    public int f75191h1;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public int f75192i1;

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    public float f75193j1;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    @Nullable
    public m f75194k1;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    public boolean f75195l1;

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    public int f75196m1;

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    @Nullable
    public b f75197n1;

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    @Nullable
    public j f75198o1;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f75199a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f75200b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f75201c;

        public a(int i10, int i11, int i12) {
            this.f75199a = i10;
            this.f75200b = i11;
            this.f75201c = i12;
        }
    }

    @RequiresApi(23)
    public final class b implements h.c, Handler.Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Handler f75202a;

        public b(io.odeeo.internal.t.h hVar) {
            Handler handlerCreateHandlerForCurrentLooper = g0.createHandlerForCurrentLooper(this);
            this.f75202a = handlerCreateHandlerForCurrentLooper;
            hVar.setOnFrameRenderedListener(this, handlerCreateHandlerForCurrentLooper);
        }

        public final void a(long j10) {
            h hVar = h.this;
            if (this != hVar.f75197n1) {
                return;
            }
            if (j10 == Long.MAX_VALUE) {
                hVar.W();
                return;
            }
            try {
                hVar.h(j10);
            } catch (n e10) {
                h.this.a(e10);
            }
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            a(g0.toLong(message.arg1, message.arg2));
            return true;
        }

        @Override // io.odeeo.internal.t.h.c
        public void onFrameRendered(io.odeeo.internal.t.h hVar, long j10, long j11) {
            if (g0.f74881a >= 30) {
                a(j10);
            } else {
                this.f75202a.sendMessageAtFrontOfQueue(Message.obtain(this.f75202a, 0, (int) (j10 >> 32), (int) j10));
            }
        }
    }

    public h(Context context, io.odeeo.internal.t.l lVar) {
        this(context, lVar, 0L);
    }

    public static boolean O() {
        return "NVIDIA".equals(g0.f74883c);
    }

    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1092)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:390)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:70)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:23)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:370)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:85)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:33)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:70)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1117)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1117)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:23)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    public static boolean P() {
        /*
            Method dump skipped, instruction units count: 3042
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.t0.h.P():boolean");
    }

    public static boolean f(long j10) {
        return j10 < -30000;
    }

    public static boolean g(long j10) {
        return j10 < -500000;
    }

    @Override // io.odeeo.internal.t.k
    public void A() {
        super.A();
        M();
    }

    @Override // io.odeeo.internal.t.k
    @CallSuper
    public void G() {
        super.G();
        this.f75185b1 = 0;
    }

    public final void M() {
        io.odeeo.internal.t.h hVarS;
        this.T0 = false;
        if (g0.f74881a < 23 || !this.f75195l1 || (hVarS = s()) == null) {
            return;
        }
        this.f75197n1 = new b(hVarS);
    }

    public final void N() {
        this.f75194k1 = null;
    }

    public final void Q() {
        if (this.Z0 > 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.I0.droppedFrames(this.Z0, jElapsedRealtime - this.Y0);
            this.Z0 = 0;
            this.Y0 = jElapsedRealtime;
        }
    }

    public void R() {
        this.V0 = true;
        if (this.T0) {
            return;
        }
        this.T0 = true;
        this.I0.renderedFirstFrame(this.P0);
        this.R0 = true;
    }

    public final void S() {
        int i10 = this.f75189f1;
        if (i10 != 0) {
            this.I0.reportVideoFrameProcessingOffset(this.f75188e1, i10);
            this.f75188e1 = 0L;
            this.f75189f1 = 0;
        }
    }

    public final void T() {
        int i10 = this.f75190g1;
        if (i10 == -1 && this.f75191h1 == -1) {
            return;
        }
        m mVar = this.f75194k1;
        if (mVar != null && mVar.f75234a == i10 && mVar.f75235b == this.f75191h1 && mVar.f75236c == this.f75192i1 && mVar.f75237d == this.f75193j1) {
            return;
        }
        m mVar2 = new m(this.f75190g1, this.f75191h1, this.f75192i1, this.f75193j1);
        this.f75194k1 = mVar2;
        this.I0.videoSizeChanged(mVar2);
    }

    public final void U() {
        if (this.R0) {
            this.I0.renderedFirstFrame(this.P0);
        }
    }

    public final void V() {
        m mVar = this.f75194k1;
        if (mVar != null) {
            this.I0.videoSizeChanged(mVar);
        }
    }

    public final void W() {
        K();
    }

    @RequiresApi(17)
    public final void X() {
        Surface surface = this.P0;
        d dVar = this.Q0;
        if (surface == dVar) {
            this.P0 = null;
        }
        dVar.release();
        this.Q0 = null;
    }

    public final void Y() {
        this.X0 = this.J0 > 0 ? SystemClock.elapsedRealtime() + this.J0 : -9223372036854775807L;
    }

    @Override // io.odeeo.internal.t.k
    public boolean b(io.odeeo.internal.t.j jVar) {
        return this.P0 != null || c(jVar);
    }

    @Override // io.odeeo.internal.t.k
    @CallSuper
    public void c(long j10) {
        super.c(j10);
        if (this.f75195l1) {
            return;
        }
        this.f75185b1--;
    }

    @Override // io.odeeo.internal.d.e, io.odeeo.internal.d.p0, io.odeeo.internal.d.q0
    public String getName() {
        return "MediaCodecVideoRenderer";
    }

    @Override // io.odeeo.internal.t.k, io.odeeo.internal.d.e
    public void h() {
        super.h();
        this.Z0 = 0;
        this.Y0 = SystemClock.elapsedRealtime();
        this.f75187d1 = SystemClock.elapsedRealtime() * 1000;
        this.f75188e1 = 0L;
        this.f75189f1 = 0;
        this.H0.onStarted();
    }

    @Override // io.odeeo.internal.d.e, io.odeeo.internal.d.p0, io.odeeo.internal.d.m0.b
    public void handleMessage(int i10, @Nullable Object obj) throws n {
        if (i10 == 1) {
            a(obj);
            return;
        }
        if (i10 == 7) {
            this.f75198o1 = (j) obj;
            return;
        }
        if (i10 == 10) {
            int iIntValue = ((Integer) obj).intValue();
            if (this.f75196m1 != iIntValue) {
                this.f75196m1 = iIntValue;
                if (this.f75195l1) {
                    E();
                    return;
                }
                return;
            }
            return;
        }
        if (i10 != 4) {
            if (i10 != 5) {
                super.handleMessage(i10, obj);
                return;
            } else {
                this.H0.setChangeFrameRateStrategy(((Integer) obj).intValue());
                return;
            }
        }
        this.S0 = ((Integer) obj).intValue();
        io.odeeo.internal.t.h hVarS = s();
        if (hVarS != null) {
            hVarS.setVideoScalingMode(this.S0);
        }
    }

    @Override // io.odeeo.internal.t.k, io.odeeo.internal.d.e
    public void i() {
        this.X0 = -9223372036854775807L;
        Q();
        S();
        this.H0.onStopped();
        super.i();
    }

    @Override // io.odeeo.internal.t.k, io.odeeo.internal.d.e, io.odeeo.internal.d.p0
    public boolean isReady() {
        d dVar;
        if (super.isReady() && (this.T0 || (((dVar = this.Q0) != null && this.P0 == dVar) || s() == null || this.f75195l1))) {
            this.X0 = -9223372036854775807L;
            return true;
        }
        if (this.X0 == -9223372036854775807L) {
            return false;
        }
        if (SystemClock.elapsedRealtime() < this.X0) {
            return true;
        }
        this.X0 = -9223372036854775807L;
        return false;
    }

    @Override // io.odeeo.internal.t.k, io.odeeo.internal.d.e, io.odeeo.internal.d.p0
    public void setPlaybackSpeed(float f10, float f11) throws n {
        super.setPlaybackSpeed(f10, f11);
        this.H0.onPlaybackSpeed(f10);
    }

    @Override // io.odeeo.internal.t.k
    public boolean u() {
        return this.f75195l1 && g0.f74881a < 23;
    }

    public h(Context context, io.odeeo.internal.t.l lVar, long j10) {
        this(context, lVar, j10, null, null, 0);
    }

    @Override // io.odeeo.internal.t.k
    @CallSuper
    public void b(io.odeeo.internal.g.g gVar) throws n {
        boolean z10 = this.f75195l1;
        if (!z10) {
            this.f75185b1++;
        }
        if (g0.f74881a >= 23 || !z10) {
            return;
        }
        h(gVar.f72048e);
    }

    @Override // io.odeeo.internal.t.k, io.odeeo.internal.d.e
    public void f() {
        N();
        M();
        this.R0 = false;
        this.H0.onDisabled();
        this.f75197n1 = null;
        try {
            super.f();
        } finally {
            this.I0.disabled(this.B0);
        }
    }

    @Override // io.odeeo.internal.t.k, io.odeeo.internal.d.e
    @TargetApi(17)
    public void g() {
        try {
            super.g();
        } finally {
            if (this.Q0 != null) {
                X();
            }
        }
    }

    public h(Context context, io.odeeo.internal.t.l lVar, long j10, @Nullable Handler handler, @Nullable l lVar2, int i10) {
        this(context, h.b.f75063a, lVar, j10, false, handler, lVar2, i10, 30.0f);
    }

    @Override // io.odeeo.internal.t.k
    public int a(io.odeeo.internal.t.l lVar, t tVar) throws m.c {
        int i10 = 0;
        if (!io.odeeo.internal.s0.t.isVideo(tVar.f71248l)) {
            return q0.create(0);
        }
        boolean z10 = tVar.f71251o != null;
        List<io.odeeo.internal.t.j> listA = a(lVar, tVar, z10, false);
        if (z10 && listA.isEmpty()) {
            listA = a(lVar, tVar, false, false);
        }
        if (listA.isEmpty()) {
            return q0.create(1);
        }
        if (!io.odeeo.internal.t.k.c(tVar)) {
            return q0.create(2);
        }
        io.odeeo.internal.t.j jVar = listA.get(0);
        boolean zIsFormatSupported = jVar.isFormatSupported(tVar);
        int i11 = jVar.isSeamlessAdaptationSupported(tVar) ? 16 : 8;
        if (zIsFormatSupported) {
            List<io.odeeo.internal.t.j> listA2 = a(lVar, tVar, z10, true);
            if (!listA2.isEmpty()) {
                io.odeeo.internal.t.j jVar2 = listA2.get(0);
                if (jVar2.isFormatSupported(tVar) && jVar2.isSeamlessAdaptationSupported(tVar)) {
                    i10 = 32;
                }
            }
        }
        return q0.create(zIsFormatSupported ? 4 : 3, i11, i10);
    }

    public h(Context context, io.odeeo.internal.t.l lVar, long j10, boolean z10, @Nullable Handler handler, @Nullable l lVar2, int i10) {
        this(context, h.b.f75063a, lVar, j10, z10, handler, lVar2, i10, 30.0f);
    }

    public boolean c(long j10, long j11) {
        return f(j10) && j11 > 100000;
    }

    public h(Context context, h.b bVar, io.odeeo.internal.t.l lVar, long j10, boolean z10, @Nullable Handler handler, @Nullable l lVar2, int i10) {
        this(context, bVar, lVar, j10, z10, handler, lVar2, i10, 30.0f);
    }

    public void c(io.odeeo.internal.t.h hVar, int i10, long j10) {
        f0.beginSection("skipVideoBuffer");
        hVar.releaseOutputBuffer(i10, false);
        f0.endSection();
        this.B0.f72039f++;
    }

    public h(Context context, h.b bVar, io.odeeo.internal.t.l lVar, long j10, boolean z10, @Nullable Handler handler, @Nullable l lVar2, int i10, float f10) {
        super(2, bVar, lVar, z10, f10);
        this.J0 = j10;
        this.K0 = i10;
        Context applicationContext = context.getApplicationContext();
        this.G0 = applicationContext;
        this.H0 = new k(applicationContext);
        this.I0 = new l.a(handler, lVar2);
        this.L0 = O();
        this.X0 = -9223372036854775807L;
        this.f75190g1 = -1;
        this.f75191h1 = -1;
        this.f75193j1 = -1.0f;
        this.S0 = 1;
        this.f75196m1 = 0;
        N();
    }

    public boolean b(long j10, long j11, boolean z10) {
        return f(j10) && !z10;
    }

    public void i(long j10) {
        this.B0.addVideoFrameProcessingOffset(j10);
        this.f75188e1 += j10;
        this.f75189f1++;
    }

    public boolean b(long j10, boolean z10) throws n {
        int iA = a(j10);
        if (iA == 0) {
            return false;
        }
        io.odeeo.internal.g.e eVar = this.B0;
        eVar.f72042i++;
        int i10 = this.f75185b1 + iA;
        if (z10) {
            eVar.f72039f += i10;
        } else {
            b(i10);
        }
        q();
        return true;
    }

    @Override // io.odeeo.internal.t.k
    public void g(String str) {
        this.I0.decoderReleased(str);
    }

    public void h(long j10) throws n {
        e(j10);
        T();
        this.B0.f72038e++;
        R();
        c(j10);
    }

    public final boolean c(io.odeeo.internal.t.j jVar) {
        return g0.f74881a >= 23 && !this.f75195l1 && !h(jVar.f75066a) && (!jVar.f75072g || d.isSecureSupported(this.G0));
    }

    public static int c(io.odeeo.internal.t.j jVar, t tVar) {
        if (tVar.f71249m != -1) {
            int size = tVar.f71250n.size();
            int length = 0;
            for (int i10 = 0; i10 < size; i10++) {
                length += tVar.f71250n.get(i10).length;
            }
            return tVar.f71249m + length;
        }
        return a(jVar, tVar);
    }

    public void b(int i10) {
        io.odeeo.internal.g.e eVar = this.B0;
        eVar.f72040g += i10;
        this.Z0 += i10;
        int i11 = this.f75184a1 + i10;
        this.f75184a1 = i11;
        eVar.f72041h = Math.max(i11, eVar.f72041h);
        int i12 = this.K0;
        if (i12 <= 0 || this.Z0 < i12) {
            return;
        }
        Q();
    }

    public boolean h(String str) {
        if (str.startsWith("OMX.google")) {
            return false;
        }
        synchronized (h.class) {
            try {
                if (!f75182q1) {
                    f75183r1 = P();
                    f75182q1 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f75183r1;
    }

    public void b(io.odeeo.internal.t.h hVar, int i10, long j10) {
        T();
        f0.beginSection("releaseOutputBuffer");
        hVar.releaseOutputBuffer(i10, true);
        f0.endSection();
        this.f75187d1 = SystemClock.elapsedRealtime() * 1000;
        this.B0.f72038e++;
        this.f75184a1 = 0;
        R();
    }

    @Override // io.odeeo.internal.t.k
    public List<io.odeeo.internal.t.j> a(io.odeeo.internal.t.l lVar, t tVar, boolean z10) throws m.c {
        return a(lVar, tVar, z10, this.f75195l1);
    }

    public static List<io.odeeo.internal.t.j> a(io.odeeo.internal.t.l lVar, t tVar, boolean z10, boolean z11) throws m.c {
        Pair<Integer, Integer> codecProfileAndLevel;
        String str = tVar.f71248l;
        if (str == null) {
            return Collections.emptyList();
        }
        List<io.odeeo.internal.t.j> decoderInfosSortedByFormatSupport = io.odeeo.internal.t.m.getDecoderInfosSortedByFormatSupport(lVar.getDecoderInfos(str, z10, z11), tVar);
        if (MimeTypes.VIDEO_DOLBY_VISION.equals(str) && (codecProfileAndLevel = io.odeeo.internal.t.m.getCodecProfileAndLevel(tVar)) != null) {
            int iIntValue = ((Integer) codecProfileAndLevel.first).intValue();
            if (iIntValue == 16 || iIntValue == 256) {
                decoderInfosSortedByFormatSupport.addAll(lVar.getDecoderInfos("video/hevc", z10, z11));
            } else if (iIntValue == 512) {
                decoderInfosSortedByFormatSupport.addAll(lVar.getDecoderInfos("video/avc", z10, z11));
            }
        }
        return Collections.unmodifiableList(decoderInfosSortedByFormatSupport);
    }

    public static Point b(io.odeeo.internal.t.j jVar, t tVar) {
        int i10 = tVar.f71254r;
        int i11 = tVar.f71253q;
        boolean z10 = i10 > i11;
        int i12 = z10 ? i10 : i11;
        if (z10) {
            i10 = i11;
        }
        float f10 = i10 / i12;
        for (int i13 : f75181p1) {
            int i14 = (int) (i13 * f10);
            if (i13 <= i12 || i14 <= i10) {
                break;
            }
            if (g0.f74881a >= 21) {
                int i15 = z10 ? i14 : i13;
                if (!z10) {
                    i13 = i14;
                }
                Point pointAlignVideoSizeV21 = jVar.alignVideoSizeV21(i15, i13);
                if (jVar.isVideoSizeAndRateSupportedV21(pointAlignVideoSizeV21.x, pointAlignVideoSizeV21.y, tVar.f71255s)) {
                    return pointAlignVideoSizeV21;
                }
            } else {
                try {
                    int iCeilDivide = g0.ceilDivide(i13, 16) * 16;
                    int iCeilDivide2 = g0.ceilDivide(i14, 16) * 16;
                    if (iCeilDivide * iCeilDivide2 <= io.odeeo.internal.t.m.maxH264DecodableFrameSize()) {
                        int i16 = z10 ? iCeilDivide2 : iCeilDivide;
                        if (!z10) {
                            iCeilDivide = iCeilDivide2;
                        }
                        return new Point(i16, iCeilDivide);
                    }
                } catch (m.c unused) {
                }
            }
        }
        return null;
    }

    @Override // io.odeeo.internal.t.k, io.odeeo.internal.d.e
    public void a(boolean z10, boolean z11) throws n {
        super.a(z10, z11);
        boolean z12 = a().f71235a;
        io.odeeo.internal.s0.a.checkState((z12 && this.f75196m1 == 0) ? false : true);
        if (this.f75195l1 != z12) {
            this.f75195l1 = z12;
            E();
        }
        this.I0.enabled(this.B0);
        this.H0.onEnabled();
        this.U0 = z11;
        this.V0 = false;
    }

    @Override // io.odeeo.internal.t.k, io.odeeo.internal.d.e
    public void a(long j10, boolean z10) throws n {
        super.a(j10, z10);
        M();
        this.H0.onPositionReset();
        this.f75186c1 = -9223372036854775807L;
        this.W0 = -9223372036854775807L;
        this.f75184a1 = 0;
        if (z10) {
            Y();
        } else {
            this.X0 = -9223372036854775807L;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [io.odeeo.internal.t0.k] */
    /* JADX WARN: Type inference failed for: r4v0, types: [io.odeeo.internal.d.e, io.odeeo.internal.t.k, io.odeeo.internal.t0.h] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [android.view.Surface] */
    /* JADX WARN: Type inference failed for: r5v6, types: [io.odeeo.internal.t0.d] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void a(@Nullable Object obj) throws n {
        ?? NewInstanceV17 = obj instanceof Surface ? (Surface) obj : 0;
        if (NewInstanceV17 == 0) {
            d dVar = this.Q0;
            if (dVar != null) {
                NewInstanceV17 = dVar;
            } else {
                io.odeeo.internal.t.j jVarT = t();
                if (jVarT != null && c(jVarT)) {
                    NewInstanceV17 = d.newInstanceV17(this.G0, jVarT.f75072g);
                    this.Q0 = NewInstanceV17;
                }
            }
        }
        if (this.P0 != NewInstanceV17) {
            this.P0 = NewInstanceV17;
            this.H0.onSurfaceChanged(NewInstanceV17);
            this.R0 = false;
            int state = getState();
            io.odeeo.internal.t.h hVarS = s();
            if (hVarS != null) {
                if (g0.f74881a >= 23 && NewInstanceV17 != 0 && !this.N0) {
                    a(hVarS, NewInstanceV17);
                } else {
                    E();
                    z();
                }
            }
            if (NewInstanceV17 != 0 && NewInstanceV17 != this.Q0) {
                V();
                M();
                if (state == 2) {
                    Y();
                    return;
                }
                return;
            }
            N();
            M();
            return;
        }
        if (NewInstanceV17 == 0 || NewInstanceV17 == this.Q0) {
            return;
        }
        V();
        U();
    }

    @Override // io.odeeo.internal.t.k
    @TargetApi(17)
    public h.a a(io.odeeo.internal.t.j jVar, t tVar, @Nullable MediaCrypto mediaCrypto, float f10) {
        d dVar = this.Q0;
        if (dVar != null && dVar.f75151a != jVar.f75072g) {
            X();
        }
        String str = jVar.f75068c;
        a aVarA = a(jVar, tVar, d());
        this.M0 = aVarA;
        MediaFormat mediaFormatA = a(tVar, str, aVarA, f10, this.L0, this.f75195l1 ? this.f75196m1 : 0);
        if (this.P0 == null) {
            if (c(jVar)) {
                if (this.Q0 == null) {
                    this.Q0 = d.newInstanceV17(this.G0, jVar.f75072g);
                }
                this.P0 = this.Q0;
            } else {
                throw new IllegalStateException();
            }
        }
        return h.a.createForVideoDecoding(jVar, mediaFormatA, tVar, this.P0, mediaCrypto);
    }

    @Override // io.odeeo.internal.t.k
    public io.odeeo.internal.g.i a(io.odeeo.internal.t.j jVar, t tVar, t tVar2) {
        io.odeeo.internal.g.i iVarCanReuseCodec = jVar.canReuseCodec(tVar, tVar2);
        int i10 = iVarCanReuseCodec.f72060e;
        int i11 = tVar2.f71253q;
        a aVar = this.M0;
        if (i11 > aVar.f75199a || tVar2.f71254r > aVar.f75200b) {
            i10 |= 256;
        }
        if (c(jVar, tVar2) > this.M0.f75201c) {
            i10 |= 64;
        }
        int i12 = i10;
        return new io.odeeo.internal.g.i(jVar.f75066a, tVar, tVar2, i12 != 0 ? 0 : iVarCanReuseCodec.f72059d, i12);
    }

    @Override // io.odeeo.internal.t.k
    public float a(float f10, t tVar, t[] tVarArr) {
        float fMax = -1.0f;
        for (t tVar2 : tVarArr) {
            float f11 = tVar2.f71255s;
            if (f11 != -1.0f) {
                fMax = Math.max(fMax, f11);
            }
        }
        if (fMax == -1.0f) {
            return -1.0f;
        }
        return fMax * f10;
    }

    @Override // io.odeeo.internal.t.k
    public void a(String str, long j10, long j11) {
        this.I0.decoderInitialized(str, j10, j11);
        this.N0 = h(str);
        this.O0 = ((io.odeeo.internal.t.j) io.odeeo.internal.s0.a.checkNotNull(t())).isHdr10PlusOutOfBandMetadataSupported();
        if (g0.f74881a < 23 || !this.f75195l1) {
            return;
        }
        this.f75197n1 = new b((io.odeeo.internal.t.h) io.odeeo.internal.s0.a.checkNotNull(s()));
    }

    @Override // io.odeeo.internal.t.k
    public void a(Exception exc) {
        p.e("MediaCodecVideoRenderer", "Video codec error", exc);
        this.I0.videoCodecError(exc);
    }

    @Override // io.odeeo.internal.t.k
    @Nullable
    public io.odeeo.internal.g.i a(u uVar) throws n {
        io.odeeo.internal.g.i iVarA = super.a(uVar);
        this.I0.inputFormatChanged(uVar.f71297b, iVarA);
        return iVarA;
    }

    @Override // io.odeeo.internal.t.k
    public void a(t tVar, @Nullable MediaFormat mediaFormat) {
        int integer;
        int integer2;
        io.odeeo.internal.t.h hVarS = s();
        if (hVarS != null) {
            hVarS.setVideoScalingMode(this.S0);
        }
        if (this.f75195l1) {
            this.f75190g1 = tVar.f71253q;
            this.f75191h1 = tVar.f71254r;
        } else {
            io.odeeo.internal.s0.a.checkNotNull(mediaFormat);
            boolean z10 = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
            if (z10) {
                integer = (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1;
            } else {
                integer = mediaFormat.getInteger("width");
            }
            this.f75190g1 = integer;
            if (z10) {
                integer2 = (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1;
            } else {
                integer2 = mediaFormat.getInteger("height");
            }
            this.f75191h1 = integer2;
        }
        float f10 = tVar.f71257u;
        this.f75193j1 = f10;
        if (g0.f74881a >= 21) {
            int i10 = tVar.f71256t;
            if (i10 == 90 || i10 == 270) {
                int i11 = this.f75190g1;
                this.f75190g1 = this.f75191h1;
                this.f75191h1 = i11;
                this.f75193j1 = 1.0f / f10;
            }
        } else {
            this.f75192i1 = tVar.f71256t;
        }
        this.H0.onFormatChanged(tVar.f71255s);
    }

    @Override // io.odeeo.internal.t.k
    @TargetApi(29)
    public void a(io.odeeo.internal.g.g gVar) throws n {
        if (this.O0) {
            ByteBuffer byteBuffer = (ByteBuffer) io.odeeo.internal.s0.a.checkNotNull(gVar.f72049f);
            if (byteBuffer.remaining() >= 7) {
                byte b10 = byteBuffer.get();
                short s10 = byteBuffer.getShort();
                short s11 = byteBuffer.getShort();
                byte b11 = byteBuffer.get();
                byte b12 = byteBuffer.get();
                byteBuffer.position(0);
                if (b10 == -75 && s10 == 60 && s11 == 1 && b11 == 4 && b12 == 0) {
                    byte[] bArr = new byte[byteBuffer.remaining()];
                    byteBuffer.get(bArr);
                    byteBuffer.position(0);
                    a(s(), bArr);
                }
            }
        }
    }

    @Override // io.odeeo.internal.t.k
    public boolean a(long j10, long j11, @Nullable io.odeeo.internal.t.h hVar, @Nullable ByteBuffer byteBuffer, int i10, int i11, int i12, long j12, boolean z10, boolean z11, t tVar) throws n {
        boolean z12;
        long j13;
        io.odeeo.internal.s0.a.checkNotNull(hVar);
        if (this.W0 == -9223372036854775807L) {
            this.W0 = j10;
        }
        if (j12 != this.f75186c1) {
            this.H0.onNextFrame(j12);
            this.f75186c1 = j12;
        }
        long jW = w();
        long j14 = j12 - jW;
        if (z10 && !z11) {
            c(hVar, i10, j14);
            return true;
        }
        double dX = x();
        boolean z13 = getState() == 2;
        long jElapsedRealtime = SystemClock.elapsedRealtime() * 1000;
        long j15 = (long) ((j12 - j10) / dX);
        if (z13) {
            j15 -= jElapsedRealtime - j11;
        }
        if (this.P0 == this.Q0) {
            if (!f(j15)) {
                return false;
            }
            c(hVar, i10, j14);
            i(j15);
            return true;
        }
        long j16 = jElapsedRealtime - this.f75187d1;
        if (this.V0 ? this.T0 : !(z13 || this.U0)) {
            j13 = j16;
            z12 = false;
        } else {
            z12 = true;
            j13 = j16;
        }
        if (this.X0 == -9223372036854775807L && j10 >= jW && (z12 || (z13 && c(j15, j13)))) {
            long jNanoTime = System.nanoTime();
            a(j14, jNanoTime, tVar);
            if (g0.f74881a >= 21) {
                a(hVar, i10, j14, jNanoTime);
            } else {
                b(hVar, i10, j14);
            }
            i(j15);
            return true;
        }
        if (z13 && j10 != this.W0) {
            long jNanoTime2 = System.nanoTime();
            long jAdjustReleaseTime = this.H0.adjustReleaseTime((j15 * 1000) + jNanoTime2);
            long j17 = (jAdjustReleaseTime - jNanoTime2) / 1000;
            boolean z14 = this.X0 != -9223372036854775807L;
            if (a(j17, j11, z11) && b(j10, z14)) {
                return false;
            }
            if (b(j17, j11, z11)) {
                if (z14) {
                    c(hVar, i10, j14);
                } else {
                    a(hVar, i10, j14);
                }
                i(j17);
                return true;
            }
            if (g0.f74881a >= 21) {
                if (j17 < ServiceProvider.SCAR_SIGNALS_FETCH_TIMEOUT) {
                    a(j14, jAdjustReleaseTime, tVar);
                    a(hVar, i10, j14, jAdjustReleaseTime);
                    i(j17);
                    return true;
                }
            } else if (j17 < WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS) {
                if (j17 > 11000) {
                    try {
                        Thread.sleep((j17 - WorkRequest.MIN_BACKOFF_MILLIS) / 1000);
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        return false;
                    }
                }
                a(j14, jAdjustReleaseTime, tVar);
                b(hVar, i10, j14);
                i(j17);
                return true;
            }
        }
        return false;
    }

    public final void a(long j10, long j11, t tVar) {
        j jVar = this.f75198o1;
        if (jVar != null) {
            jVar.onVideoFrameAboutToBeRendered(j10, j11, tVar, v());
        }
    }

    public boolean a(long j10, long j11, boolean z10) {
        return g(j10) && !z10;
    }

    public void a(io.odeeo.internal.t.h hVar, int i10, long j10) {
        f0.beginSection("dropVideoBuffer");
        hVar.releaseOutputBuffer(i10, false);
        f0.endSection();
        b(1);
    }

    @RequiresApi(21)
    public void a(io.odeeo.internal.t.h hVar, int i10, long j10, long j11) {
        T();
        f0.beginSection("releaseOutputBuffer");
        hVar.releaseOutputBuffer(i10, j11);
        f0.endSection();
        this.f75187d1 = SystemClock.elapsedRealtime() * 1000;
        this.B0.f72038e++;
        this.f75184a1 = 0;
        R();
    }

    @RequiresApi(29)
    public static void a(io.odeeo.internal.t.h hVar, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("hdr10-plus-info", bArr);
        hVar.setParameters(bundle);
    }

    @RequiresApi(23)
    public void a(io.odeeo.internal.t.h hVar, Surface surface) {
        hVar.setOutputSurface(surface);
    }

    @RequiresApi(21)
    public static void a(MediaFormat mediaFormat, int i10) {
        mediaFormat.setFeatureEnabled("tunneled-playback", true);
        mediaFormat.setInteger("audio-session-id", i10);
    }

    @SuppressLint({"InlinedApi"})
    @TargetApi(21)
    public MediaFormat a(t tVar, String str, a aVar, float f10, boolean z10, int i10) {
        Pair<Integer, Integer> codecProfileAndLevel;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("width", tVar.f71253q);
        mediaFormat.setInteger("height", tVar.f71254r);
        s.setCsdBuffers(mediaFormat, tVar.f71250n);
        s.maybeSetFloat(mediaFormat, "frame-rate", tVar.f71255s);
        s.maybeSetInteger(mediaFormat, "rotation-degrees", tVar.f71256t);
        s.maybeSetColorInfo(mediaFormat, tVar.f71260x);
        if (MimeTypes.VIDEO_DOLBY_VISION.equals(tVar.f71248l) && (codecProfileAndLevel = io.odeeo.internal.t.m.getCodecProfileAndLevel(tVar)) != null) {
            s.maybeSetInteger(mediaFormat, Scopes.PROFILE, ((Integer) codecProfileAndLevel.first).intValue());
        }
        mediaFormat.setInteger("max-width", aVar.f75199a);
        mediaFormat.setInteger("max-height", aVar.f75200b);
        s.maybeSetInteger(mediaFormat, "max-input-size", aVar.f75201c);
        if (g0.f74881a >= 23) {
            mediaFormat.setInteger(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, 0);
            if (f10 != -1.0f) {
                mediaFormat.setFloat("operating-rate", f10);
            }
        }
        if (z10) {
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        }
        if (i10 != 0) {
            a(mediaFormat, i10);
        }
        return mediaFormat;
    }

    public a a(io.odeeo.internal.t.j jVar, t tVar, t[] tVarArr) {
        int iA;
        int iMax = tVar.f71253q;
        int iMax2 = tVar.f71254r;
        int iC = c(jVar, tVar);
        if (tVarArr.length == 1) {
            if (iC != -1 && (iA = a(jVar, tVar)) != -1) {
                iC = Math.min((int) (iC * 1.5f), iA);
            }
            return new a(iMax, iMax2, iC);
        }
        int length = tVarArr.length;
        boolean z10 = false;
        for (int i10 = 0; i10 < length; i10++) {
            t tVarBuild = tVarArr[i10];
            if (tVar.f71260x != null && tVarBuild.f71260x == null) {
                tVarBuild = tVarBuild.buildUpon().setColorInfo(tVar.f71260x).build();
            }
            if (jVar.canReuseCodec(tVar, tVarBuild).f72059d != 0) {
                int i11 = tVarBuild.f71253q;
                z10 |= i11 == -1 || tVarBuild.f71254r == -1;
                iMax = Math.max(iMax, i11);
                iMax2 = Math.max(iMax2, tVarBuild.f71254r);
                iC = Math.max(iC, c(jVar, tVarBuild));
            }
        }
        if (z10) {
            p.w("MediaCodecVideoRenderer", "Resolutions unknown. Codec max resolution: " + iMax + "x" + iMax2);
            Point pointB = b(jVar, tVar);
            if (pointB != null) {
                iMax = Math.max(iMax, pointB.x);
                iMax2 = Math.max(iMax2, pointB.y);
                iC = Math.max(iC, a(jVar, tVar.buildUpon().setWidth(iMax).setHeight(iMax2).build()));
                p.w("MediaCodecVideoRenderer", "Codec max resolution adjusted to: " + iMax + "x" + iMax2);
            }
        }
        return new a(iMax, iMax2, iC);
    }

    @Override // io.odeeo.internal.t.k
    public io.odeeo.internal.t.i a(Throwable th, @Nullable io.odeeo.internal.t.j jVar) {
        return new g(th, jVar, this.P0);
    }

    public static int a(io.odeeo.internal.t.j jVar, t tVar) {
        int iCeilDivide;
        int iIntValue;
        int i10 = 4;
        int i11 = tVar.f71253q;
        int i12 = tVar.f71254r;
        if (i11 == -1 || i12 == -1) {
            return -1;
        }
        String str = tVar.f71248l;
        if (MimeTypes.VIDEO_DOLBY_VISION.equals(str)) {
            Pair<Integer, Integer> codecProfileAndLevel = io.odeeo.internal.t.m.getCodecProfileAndLevel(tVar);
            str = (codecProfileAndLevel == null || !((iIntValue = ((Integer) codecProfileAndLevel.first).intValue()) == 512 || iIntValue == 1 || iIntValue == 2)) ? "video/hevc" : "video/avc";
        }
        str.hashCode();
        switch (str) {
            case "video/3gpp":
            case "video/mp4v-es":
            case "video/x-vnd.on2.vp8":
                iCeilDivide = i11 * i12;
                i10 = 2;
                break;
            case "video/hevc":
            case "video/x-vnd.on2.vp9":
                iCeilDivide = i11 * i12;
                break;
            case "video/avc":
                String str2 = g0.f74884d;
                if (!"BRAVIA 4K 2015".equals(str2) && (!"Amazon".equals(g0.f74883c) || (!"KFSOWI".equals(str2) && (!"AFTS".equals(str2) || !jVar.f75072g)))) {
                    iCeilDivide = g0.ceilDivide(i11, 16) * g0.ceilDivide(i12, 16) * 256;
                    i10 = 2;
                    break;
                }
                break;
        }
        return -1;
    }
}
