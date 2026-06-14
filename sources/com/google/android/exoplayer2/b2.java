package com.google.android.exoplayer2;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.Pair;
import androidx.media3.exoplayer.MediaPeriodQueue;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.d3;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.h3;
import com.google.android.exoplayer2.j;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.s3;
import com.google.android.exoplayer2.source.BehindLiveWindowException;
import com.google.android.exoplayer2.source.u;
import com.google.android.exoplayer2.source.w;
import com.google.android.exoplayer2.trackselection.y;
import com.google.android.exoplayer2.u2;
import com.google.android.exoplayer2.upstream.DataSourceException;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Sets;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
final class b2 implements Handler.Callback, u.a, y.a, u2.d, j.a, d3.a {
    private boolean A;
    private boolean B;
    private boolean C;
    private boolean D;
    private boolean E;
    private int F;
    private boolean G;
    private boolean H;
    private boolean I;
    private boolean J;
    private int K;
    private h L;
    private long M;
    private int N;
    private boolean O;
    private ExoPlaybackException P;
    private long Q;
    private long R = -9223372036854775807L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h3[] f21687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f21688b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final RendererCapabilities[] f21689c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.exoplayer2.trackselection.y f21690e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.exoplayer2.trackselection.z f21691f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final h2 f21692g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.exoplayer2.upstream.b f21693h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.i f21694i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final HandlerThread f21695j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Looper f21696k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final s3.d f21697l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final s3.b f21698m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final long f21699n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f21700o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final j f21701p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ArrayList f21702q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.b f21703r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final f f21704s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final r2 f21705t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final u2 f21706u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final g2 f21707v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final long f21708w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private k3 f21709x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private PlaybackInfo f21710y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private e f21711z;

    class a implements h3.a {
        a() {
        }

        @Override // com.google.android.exoplayer2.h3.a
        public void onSleep() {
            b2.this.I = true;
        }

        @Override // com.google.android.exoplayer2.h3.a
        public void onWakeup() {
            b2.this.f21694i.sendEmptyMessage(2);
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f21713a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.google.android.exoplayer2.source.s0 f21714b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f21715c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long f21716d;

        /* synthetic */ b(List list, com.google.android.exoplayer2.source.s0 s0Var, int i10, long j10, a aVar) {
            this(list, s0Var, i10, j10);
        }

        private b(List list, com.google.android.exoplayer2.source.s0 s0Var, int i10, long j10) {
            this.f21713a = list;
            this.f21714b = s0Var;
            this.f21715c = i10;
            this.f21716d = j10;
        }
    }

    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f21717a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f21718b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f21719c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final com.google.android.exoplayer2.source.s0 f21720d;

        public c(int i10, int i11, int i12, com.google.android.exoplayer2.source.s0 s0Var) {
            this.f21717a = i10;
            this.f21718b = i11;
            this.f21719c = i12;
            this.f21720d = s0Var;
        }
    }

    private static final class d implements Comparable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final d3 f21721a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f21722b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f21723c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Object f21724e;

        public d(d3 d3Var) {
            this.f21721a = d3Var;
        }

        public void setResolvedPosition(int i10, long j10, Object obj) {
            this.f21722b = i10;
            this.f21723c = j10;
            this.f21724e = obj;
        }

        @Override // java.lang.Comparable
        public int compareTo(d dVar) {
            Object obj = this.f21724e;
            if ((obj == null) != (dVar.f21724e == null)) {
                return obj != null ? -1 : 1;
            }
            if (obj == null) {
                return 0;
            }
            int i10 = this.f21722b - dVar.f21722b;
            return i10 != 0 ? i10 : Util.compareLong(this.f21723c, dVar.f21723c);
        }
    }

    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f21725a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public PlaybackInfo f21726b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f21727c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f21728d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f21729e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f21730f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f21731g;

        public e(PlaybackInfo playbackInfo) {
            this.f21726b = playbackInfo;
        }

        public void incrementPendingOperationAcks(int i10) {
            this.f21725a |= i10 > 0;
            this.f21727c += i10;
        }

        public void setPlayWhenReadyChangeReason(int i10) {
            this.f21725a = true;
            this.f21730f = true;
            this.f21731g = i10;
        }

        public void setPlaybackInfo(PlaybackInfo playbackInfo) {
            this.f21725a |= this.f21726b != playbackInfo;
            this.f21726b = playbackInfo;
        }

        public void setPositionDiscontinuity(int i10) {
            if (this.f21728d && this.f21729e != 5) {
                Assertions.checkArgument(i10 == 5);
                return;
            }
            this.f21725a = true;
            this.f21728d = true;
            this.f21729e = i10;
        }
    }

    public interface f {
        void onPlaybackInfoUpdate(e eVar);
    }

    private static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final w.b f21732a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f21733b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f21734c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f21735d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f21736e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f21737f;

        public g(w.b bVar, long j10, long j11, boolean z10, boolean z11, boolean z12) {
            this.f21732a = bVar;
            this.f21733b = j10;
            this.f21734c = j11;
            this.f21735d = z10;
            this.f21736e = z11;
            this.f21737f = z12;
        }
    }

    private static final class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final s3 f21738a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f21739b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f21740c;

        public h(s3 s3Var, int i10, long j10) {
            this.f21738a = s3Var;
            this.f21739b = i10;
            this.f21740c = j10;
        }
    }

    public b2(h3[] h3VarArr, com.google.android.exoplayer2.trackselection.y yVar, com.google.android.exoplayer2.trackselection.z zVar, h2 h2Var, com.google.android.exoplayer2.upstream.b bVar, int i10, boolean z10, i2.a aVar, k3 k3Var, g2 g2Var, long j10, boolean z11, Looper looper, com.google.android.exoplayer2.util.b bVar2, f fVar, i2.u1 u1Var) {
        this.f21704s = fVar;
        this.f21687a = h3VarArr;
        this.f21690e = yVar;
        this.f21691f = zVar;
        this.f21692g = h2Var;
        this.f21693h = bVar;
        this.F = i10;
        this.G = z10;
        this.f21709x = k3Var;
        this.f21707v = g2Var;
        this.f21708w = j10;
        this.Q = j10;
        this.B = z11;
        this.f21703r = bVar2;
        this.f21699n = h2Var.getBackBufferDurationUs();
        this.f21700o = h2Var.retainBackBufferFromKeyframe();
        PlaybackInfo playbackInfoCreateDummy = PlaybackInfo.createDummy(zVar);
        this.f21710y = playbackInfoCreateDummy;
        this.f21711z = new e(playbackInfoCreateDummy);
        this.f21689c = new RendererCapabilities[h3VarArr.length];
        for (int i11 = 0; i11 < h3VarArr.length; i11++) {
            h3VarArr[i11].init(i11, u1Var);
            this.f21689c[i11] = h3VarArr[i11].getCapabilities();
        }
        this.f21701p = new j(this, bVar2);
        this.f21702q = new ArrayList();
        this.f21688b = Sets.newIdentityHashSet();
        this.f21697l = new s3.d();
        this.f21698m = new s3.b();
        yVar.init(this, bVar);
        this.O = true;
        Handler handler = new Handler(looper);
        this.f21705t = new r2(aVar, handler);
        this.f21706u = new u2(this, aVar, handler, u1Var);
        HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
        this.f21695j = handlerThread;
        handlerThread.start();
        Looper looper2 = handlerThread.getLooper();
        this.f21696k = looper2;
        this.f21694i = bVar2.createHandler(looper2, this);
    }

    private void A(z2 z2Var, float f10, boolean z10, boolean z11) throws ExoPlaybackException {
        if (z10) {
            if (z11) {
                this.f21711z.incrementPendingOperationAcks(1);
            }
            this.f21710y = this.f21710y.copyWithPlaybackParameters(z2Var);
        }
        U0(z2Var.f25656a);
        for (h3 h3Var : this.f21687a) {
            if (h3Var != null) {
                h3Var.setPlaybackSpeed(f10, z2Var.f25656a);
            }
        }
    }

    private void A0(boolean z10, int i10, boolean z11, int i11) throws ExoPlaybackException {
        this.f21711z.incrementPendingOperationAcks(z11 ? 1 : 0);
        this.f21711z.setPlayWhenReadyChangeReason(i11);
        this.f21710y = this.f21710y.copyWithPlayWhenReady(z10, i10);
        this.D = false;
        W(z10);
        if (!J0()) {
            O0();
            S0();
            return;
        }
        int i12 = this.f21710y.f21259e;
        if (i12 == 3) {
            M0();
            this.f21694i.sendEmptyMessage(2);
        } else if (i12 == 2) {
            this.f21694i.sendEmptyMessage(2);
        }
    }

    private void B(z2 z2Var, boolean z10) throws ExoPlaybackException {
        A(z2Var, z2Var.f25656a, true, z10);
    }

    private void B0(z2 z2Var) throws ExoPlaybackException {
        this.f21701p.setPlaybackParameters(z2Var);
        B(this.f21701p.getPlaybackParameters(), true);
    }

    private PlaybackInfo C(w.b bVar, long j10, long j11, long j12, boolean z10, int i10) {
        List<Metadata> listOf;
        com.google.android.exoplayer2.source.b1 b1Var;
        com.google.android.exoplayer2.trackselection.z zVar;
        this.O = (!this.O && j10 == this.f21710y.f21272r && bVar.equals(this.f21710y.f21256b)) ? false : true;
        e0();
        PlaybackInfo playbackInfo = this.f21710y;
        com.google.android.exoplayer2.source.b1 b1Var2 = playbackInfo.f21262h;
        com.google.android.exoplayer2.trackselection.z zVar2 = playbackInfo.f21263i;
        List<Metadata> list = playbackInfo.f21264j;
        if (this.f21706u.isPrepared()) {
            o2 playingPeriod = this.f21705t.getPlayingPeriod();
            com.google.android.exoplayer2.source.b1 trackGroups = playingPeriod == null ? com.google.android.exoplayer2.source.b1.f23696e : playingPeriod.getTrackGroups();
            com.google.android.exoplayer2.trackselection.z trackSelectorResult = playingPeriod == null ? this.f21691f : playingPeriod.getTrackSelectorResult();
            ImmutableList immutableListN = n(trackSelectorResult.f24403c);
            if (playingPeriod != null) {
                p2 p2Var = playingPeriod.f23355f;
                if (p2Var.f23508c != j11) {
                    playingPeriod.f23355f = p2Var.copyWithRequestedContentPositionUs(j11);
                }
            }
            b1Var = trackGroups;
            zVar = trackSelectorResult;
            listOf = immutableListN;
        } else if (bVar.equals(this.f21710y.f21256b)) {
            listOf = list;
            b1Var = b1Var2;
            zVar = zVar2;
        } else {
            b1Var = com.google.android.exoplayer2.source.b1.f23696e;
            zVar = this.f21691f;
            listOf = ImmutableList.of();
        }
        if (z10) {
            this.f21711z.setPositionDiscontinuity(i10);
        }
        return this.f21710y.copyWithNewPosition(bVar, j10, j11, j12, t(), b1Var, zVar, listOf);
    }

    private void C0(int i10) throws ExoPlaybackException {
        this.F = i10;
        if (!this.f21705t.updateRepeatMode(this.f21710y.f21255a, i10)) {
            n0(true);
        }
        x(false);
    }

    private boolean D(h3 h3Var, o2 o2Var) {
        o2 next = o2Var.getNext();
        return o2Var.f23355f.f23511f && next.f23353d && ((h3Var instanceof z2.p) || (h3Var instanceof com.google.android.exoplayer2.metadata.a) || h3Var.getReadingPositionUs() >= next.getStartPositionRendererTime());
    }

    private void D0(k3 k3Var) {
        this.f21709x = k3Var;
    }

    private boolean E() {
        o2 readingPeriod = this.f21705t.getReadingPeriod();
        if (!readingPeriod.f23353d) {
            return false;
        }
        int i10 = 0;
        while (true) {
            h3[] h3VarArr = this.f21687a;
            if (i10 >= h3VarArr.length) {
                return true;
            }
            h3 h3Var = h3VarArr[i10];
            com.google.android.exoplayer2.source.q0 q0Var = readingPeriod.f23352c[i10];
            if (h3Var.getStream() != q0Var || (q0Var != null && !h3Var.hasReadStreamToEnd() && !D(h3Var, readingPeriod))) {
                break;
            }
            i10++;
        }
        return false;
    }

    private void E0(boolean z10) throws ExoPlaybackException {
        this.G = z10;
        if (!this.f21705t.updateShuffleModeEnabled(this.f21710y.f21255a, z10)) {
            n0(true);
        }
        x(false);
    }

    private static boolean F(boolean z10, w.b bVar, long j10, w.b bVar2, s3.b bVar3, long j11) {
        if (!z10 && j10 == j11 && bVar.f23924a.equals(bVar2.f23924a)) {
            return (bVar.isAd() && bVar3.isServerSideInsertedAdGroup(bVar.f23925b)) ? (bVar3.getAdState(bVar.f23925b, bVar.f23926c) == 4 || bVar3.getAdState(bVar.f23925b, bVar.f23926c) == 2) ? false : true : bVar2.isAd() && bVar3.isServerSideInsertedAdGroup(bVar2.f23925b);
        }
        return false;
    }

    private void F0(com.google.android.exoplayer2.source.s0 s0Var) throws Throwable {
        this.f21711z.incrementPendingOperationAcks(1);
        y(this.f21706u.setShuffleOrder(s0Var), false);
    }

    private boolean G() {
        o2 loadingPeriod = this.f21705t.getLoadingPeriod();
        return (loadingPeriod == null || loadingPeriod.getNextLoadPositionUs() == Long.MIN_VALUE) ? false : true;
    }

    private void G0(int i10) {
        PlaybackInfo playbackInfo = this.f21710y;
        if (playbackInfo.f21259e != i10) {
            if (i10 != 2) {
                this.R = -9223372036854775807L;
            }
            this.f21710y = playbackInfo.copyWithPlaybackState(i10);
        }
    }

    private static boolean H(h3 h3Var) {
        return h3Var.getState() != 0;
    }

    private boolean H0() {
        o2 playingPeriod;
        o2 next;
        return J0() && !this.C && (playingPeriod = this.f21705t.getPlayingPeriod()) != null && (next = playingPeriod.getNext()) != null && this.M >= next.getStartPositionRendererTime() && next.f23356g;
    }

    private boolean I() {
        o2 playingPeriod = this.f21705t.getPlayingPeriod();
        long j10 = playingPeriod.f23355f.f23510e;
        return playingPeriod.f23353d && (j10 == -9223372036854775807L || this.f21710y.f21272r < j10 || !J0());
    }

    private boolean I0() {
        if (!G()) {
            return false;
        }
        o2 loadingPeriod = this.f21705t.getLoadingPeriod();
        long jU = u(loadingPeriod.getNextLoadPositionUs());
        long periodTime = loadingPeriod == this.f21705t.getPlayingPeriod() ? loadingPeriod.toPeriodTime(this.M) : loadingPeriod.toPeriodTime(this.M) - loadingPeriod.f23355f.f23507b;
        boolean zShouldContinueLoading = this.f21692g.shouldContinueLoading(periodTime, jU, this.f21701p.getPlaybackParameters().f25656a);
        if (zShouldContinueLoading || jU >= 500000) {
            return zShouldContinueLoading;
        }
        if (this.f21699n <= 0 && !this.f21700o) {
            return zShouldContinueLoading;
        }
        this.f21705t.getPlayingPeriod().f23350a.discardBuffer(this.f21710y.f21272r, false);
        return this.f21692g.shouldContinueLoading(periodTime, jU, this.f21701p.getPlaybackParameters().f25656a);
    }

    private static boolean J(PlaybackInfo playbackInfo, s3.b bVar) {
        w.b bVar2 = playbackInfo.f21256b;
        s3 s3Var = playbackInfo.f21255a;
        return s3Var.isEmpty() || s3Var.getPeriodByUid(bVar2.f23924a, bVar).f23552g;
    }

    private boolean J0() {
        PlaybackInfo playbackInfo = this.f21710y;
        return playbackInfo.f21266l && playbackInfo.f21267m == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean K() {
        return Boolean.valueOf(this.A);
    }

    private boolean K0(boolean z10) {
        if (this.K == 0) {
            return I();
        }
        if (!z10) {
            return false;
        }
        PlaybackInfo playbackInfo = this.f21710y;
        if (!playbackInfo.f21261g) {
            return true;
        }
        long targetLiveOffsetUs = L0(playbackInfo.f21255a, this.f21705t.getPlayingPeriod().f23355f.f23506a) ? this.f21707v.getTargetLiveOffsetUs() : -9223372036854775807L;
        o2 loadingPeriod = this.f21705t.getLoadingPeriod();
        return (loadingPeriod.isFullyBuffered() && loadingPeriod.f23355f.f23514i) || (loadingPeriod.f23355f.f23506a.isAd() && !loadingPeriod.f23353d) || this.f21692g.shouldStartPlayback(t(), this.f21701p.getPlaybackParameters().f25656a, this.D, targetLiveOffsetUs);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L(d3 d3Var) {
        try {
            g(d3Var);
        } catch (ExoPlaybackException e10) {
            Log.e("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e10);
            throw new RuntimeException(e10);
        }
    }

    private boolean L0(s3 s3Var, w.b bVar) {
        if (bVar.isAd() || s3Var.isEmpty()) {
            return false;
        }
        s3Var.getWindow(s3Var.getPeriodByUid(bVar.f23924a, this.f21698m).f23549c, this.f21697l);
        if (!this.f21697l.isLive()) {
            return false;
        }
        s3.d dVar = this.f21697l;
        return dVar.f23570j && dVar.f23567g != -9223372036854775807L;
    }

    private void M() {
        boolean zI0 = I0();
        this.E = zI0;
        if (zI0) {
            this.f21705t.getLoadingPeriod().continueLoading(this.M);
        }
        P0();
    }

    private void M0() throws ExoPlaybackException {
        this.D = false;
        this.f21701p.start();
        for (h3 h3Var : this.f21687a) {
            if (H(h3Var)) {
                h3Var.start();
            }
        }
    }

    private void N() {
        this.f21711z.setPlaybackInfo(this.f21710y);
        if (this.f21711z.f21725a) {
            this.f21704s.onPlaybackInfoUpdate(this.f21711z);
            this.f21711z = new e(this.f21710y);
        }
    }

    private void N0(boolean z10, boolean z11) {
        d0(z10 || !this.H, false, true, false);
        this.f21711z.incrementPendingOperationAcks(z11 ? 1 : 0);
        this.f21692g.onStopped();
        G0(1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x0079, code lost:
    
        r3 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void O(long r9, long r11) {
        /*
            Method dump skipped, instruction units count: 253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.b2.O(long, long):void");
    }

    private void O0() {
        this.f21701p.stop();
        for (h3 h3Var : this.f21687a) {
            if (H(h3Var)) {
                m(h3Var);
            }
        }
    }

    private void P() throws ExoPlaybackException {
        p2 nextMediaPeriodInfo;
        this.f21705t.reevaluateBuffer(this.M);
        if (this.f21705t.shouldLoadNextMediaPeriod() && (nextMediaPeriodInfo = this.f21705t.getNextMediaPeriodInfo(this.M, this.f21710y)) != null) {
            o2 o2VarEnqueueNextMediaPeriodHolder = this.f21705t.enqueueNextMediaPeriodHolder(this.f21689c, this.f21690e, this.f21692g.getAllocator(), this.f21706u, nextMediaPeriodInfo, this.f21691f);
            o2VarEnqueueNextMediaPeriodHolder.f23350a.prepare(this, nextMediaPeriodInfo.f23507b);
            if (this.f21705t.getPlayingPeriod() == o2VarEnqueueNextMediaPeriodHolder) {
                f0(nextMediaPeriodInfo.f23507b);
            }
            x(false);
        }
        if (!this.E) {
            M();
        } else {
            this.E = G();
            P0();
        }
    }

    private void P0() {
        o2 loadingPeriod = this.f21705t.getLoadingPeriod();
        boolean z10 = this.E || (loadingPeriod != null && loadingPeriod.f23350a.isLoading());
        PlaybackInfo playbackInfo = this.f21710y;
        if (z10 != playbackInfo.f21261g) {
            this.f21710y = playbackInfo.copyWithIsLoading(z10);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void Q() throws com.google.android.exoplayer2.ExoPlaybackException {
        /*
            r14 = this;
            r0 = 0
            r1 = r0
        L2:
            boolean r2 = r14.H0()
            if (r2 == 0) goto L61
            if (r1 == 0) goto Ld
            r14.N()
        Ld:
            com.google.android.exoplayer2.r2 r1 = r14.f21705t
            com.google.android.exoplayer2.o2 r1 = r1.advancePlayingPeriod()
            java.lang.Object r1 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r1)
            com.google.android.exoplayer2.o2 r1 = (com.google.android.exoplayer2.o2) r1
            com.google.android.exoplayer2.PlaybackInfo r2 = r14.f21710y
            com.google.android.exoplayer2.source.w$b r2 = r2.f21256b
            java.lang.Object r2 = r2.f23924a
            com.google.android.exoplayer2.p2 r3 = r1.f23355f
            com.google.android.exoplayer2.source.w$b r3 = r3.f23506a
            java.lang.Object r3 = r3.f23924a
            boolean r2 = r2.equals(r3)
            r3 = 1
            if (r2 == 0) goto L45
            com.google.android.exoplayer2.PlaybackInfo r2 = r14.f21710y
            com.google.android.exoplayer2.source.w$b r2 = r2.f21256b
            int r4 = r2.f23925b
            r5 = -1
            if (r4 != r5) goto L45
            com.google.android.exoplayer2.p2 r4 = r1.f23355f
            com.google.android.exoplayer2.source.w$b r4 = r4.f23506a
            int r6 = r4.f23925b
            if (r6 != r5) goto L45
            int r2 = r2.f23928e
            int r4 = r4.f23928e
            if (r2 == r4) goto L45
            r2 = r3
            goto L46
        L45:
            r2 = r0
        L46:
            com.google.android.exoplayer2.p2 r1 = r1.f23355f
            com.google.android.exoplayer2.source.w$b r5 = r1.f23506a
            long r10 = r1.f23507b
            long r8 = r1.f23508c
            r12 = r2 ^ 1
            r13 = 0
            r4 = r14
            r6 = r10
            com.google.android.exoplayer2.PlaybackInfo r1 = r4.C(r5, r6, r8, r10, r12, r13)
            r14.f21710y = r1
            r14.e0()
            r14.S0()
            r1 = r3
            goto L2
        L61:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.b2.Q():void");
    }

    private void Q0(com.google.android.exoplayer2.source.b1 b1Var, com.google.android.exoplayer2.trackselection.z zVar) {
        this.f21692g.onTracksSelected(this.f21687a, b1Var, zVar.f24403c);
    }

    private void R() {
        o2 readingPeriod = this.f21705t.getReadingPeriod();
        if (readingPeriod == null) {
            return;
        }
        int i10 = 0;
        if (readingPeriod.getNext() != null && !this.C) {
            if (E()) {
                if (readingPeriod.getNext().f23353d || this.M >= readingPeriod.getNext().getStartPositionRendererTime()) {
                    com.google.android.exoplayer2.trackselection.z trackSelectorResult = readingPeriod.getTrackSelectorResult();
                    o2 o2VarAdvanceReadingPeriod = this.f21705t.advanceReadingPeriod();
                    com.google.android.exoplayer2.trackselection.z trackSelectorResult2 = o2VarAdvanceReadingPeriod.getTrackSelectorResult();
                    s3 s3Var = this.f21710y.f21255a;
                    T0(s3Var, o2VarAdvanceReadingPeriod.f23355f.f23506a, s3Var, readingPeriod.f23355f.f23506a, -9223372036854775807L);
                    if (o2VarAdvanceReadingPeriod.f23353d && o2VarAdvanceReadingPeriod.f23350a.readDiscontinuity() != -9223372036854775807L) {
                        u0(o2VarAdvanceReadingPeriod.getStartPositionRendererTime());
                        return;
                    }
                    for (int i11 = 0; i11 < this.f21687a.length; i11++) {
                        boolean zIsRendererEnabled = trackSelectorResult.isRendererEnabled(i11);
                        boolean zIsRendererEnabled2 = trackSelectorResult2.isRendererEnabled(i11);
                        if (zIsRendererEnabled && !this.f21687a[i11].isCurrentStreamFinal()) {
                            boolean z10 = this.f21689c[i11].getTrackType() == -2;
                            i3 i3Var = trackSelectorResult.f24402b[i11];
                            i3 i3Var2 = trackSelectorResult2.f24402b[i11];
                            if (!zIsRendererEnabled2 || !i3Var2.equals(i3Var) || z10) {
                                v0(this.f21687a[i11], o2VarAdvanceReadingPeriod.getStartPositionRendererTime());
                            }
                        }
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (!readingPeriod.f23355f.f23514i && !this.C) {
            return;
        }
        while (true) {
            h3[] h3VarArr = this.f21687a;
            if (i10 >= h3VarArr.length) {
                return;
            }
            h3 h3Var = h3VarArr[i10];
            com.google.android.exoplayer2.source.q0 q0Var = readingPeriod.f23352c[i10];
            if (q0Var != null && h3Var.getStream() == q0Var && h3Var.hasReadStreamToEnd()) {
                long j10 = readingPeriod.f23355f.f23510e;
                v0(h3Var, (j10 == -9223372036854775807L || j10 == Long.MIN_VALUE) ? -9223372036854775807L : readingPeriod.getRendererOffset() + readingPeriod.f23355f.f23510e);
            }
            i10++;
        }
    }

    private void R0() throws ExoPlaybackException {
        if (this.f21710y.f21255a.isEmpty() || !this.f21706u.isPrepared()) {
            return;
        }
        P();
        R();
        S();
        Q();
    }

    private void S() throws ExoPlaybackException {
        o2 readingPeriod = this.f21705t.getReadingPeriod();
        if (readingPeriod == null || this.f21705t.getPlayingPeriod() == readingPeriod || readingPeriod.f23356g || !b0()) {
            return;
        }
        k();
    }

    private void S0() throws ExoPlaybackException {
        o2 playingPeriod = this.f21705t.getPlayingPeriod();
        if (playingPeriod == null) {
            return;
        }
        long discontinuity = playingPeriod.f23353d ? playingPeriod.f23350a.readDiscontinuity() : -9223372036854775807L;
        if (discontinuity != -9223372036854775807L) {
            f0(discontinuity);
            if (discontinuity != this.f21710y.f21272r) {
                PlaybackInfo playbackInfo = this.f21710y;
                this.f21710y = C(playbackInfo.f21256b, discontinuity, playbackInfo.f21257c, discontinuity, true, 5);
            }
        } else {
            long jSyncAndGetPositionUs = this.f21701p.syncAndGetPositionUs(playingPeriod != this.f21705t.getReadingPeriod());
            this.M = jSyncAndGetPositionUs;
            long periodTime = playingPeriod.toPeriodTime(jSyncAndGetPositionUs);
            O(this.f21710y.f21272r, periodTime);
            this.f21710y.f21272r = periodTime;
        }
        this.f21710y.f21270p = this.f21705t.getLoadingPeriod().getBufferedPositionUs();
        this.f21710y.f21271q = t();
        PlaybackInfo playbackInfo2 = this.f21710y;
        if (playbackInfo2.f21266l && playbackInfo2.f21259e == 3 && L0(playbackInfo2.f21255a, playbackInfo2.f21256b) && this.f21710y.f21268n.f25656a == 1.0f) {
            float adjustedPlaybackSpeed = this.f21707v.getAdjustedPlaybackSpeed(o(), t());
            if (this.f21701p.getPlaybackParameters().f25656a != adjustedPlaybackSpeed) {
                this.f21701p.setPlaybackParameters(this.f21710y.f21268n.withSpeed(adjustedPlaybackSpeed));
                A(this.f21710y.f21268n, this.f21701p.getPlaybackParameters().f25656a, false, false);
            }
        }
    }

    private void T() throws Throwable {
        y(this.f21706u.createTimeline(), true);
    }

    private void T0(s3 s3Var, w.b bVar, s3 s3Var2, w.b bVar2, long j10) {
        if (!L0(s3Var, bVar)) {
            z2 z2Var = bVar.isAd() ? z2.f25654e : this.f21710y.f21268n;
            if (this.f21701p.getPlaybackParameters().equals(z2Var)) {
                return;
            }
            this.f21701p.setPlaybackParameters(z2Var);
            return;
        }
        s3Var.getWindow(s3Var.getPeriodByUid(bVar.f23924a, this.f21698m).f23549c, this.f21697l);
        this.f21707v.setLiveConfiguration((MediaItem.g) Util.castNonNull(this.f21697l.f23572l));
        if (j10 != -9223372036854775807L) {
            this.f21707v.setTargetLiveOffsetOverrideUs(q(s3Var, bVar.f23924a, j10));
            return;
        }
        if (Util.areEqual(!s3Var2.isEmpty() ? s3Var2.getWindow(s3Var2.getPeriodByUid(bVar2.f23924a, this.f21698m).f23549c, this.f21697l).f23562a : null, this.f21697l.f23562a)) {
            return;
        }
        this.f21707v.setTargetLiveOffsetOverrideUs(-9223372036854775807L);
    }

    private void U(c cVar) throws Throwable {
        this.f21711z.incrementPendingOperationAcks(1);
        y(this.f21706u.moveMediaSourceRange(cVar.f21717a, cVar.f21718b, cVar.f21719c, cVar.f21720d), false);
    }

    private void U0(float f10) {
        for (o2 playingPeriod = this.f21705t.getPlayingPeriod(); playingPeriod != null; playingPeriod = playingPeriod.getNext()) {
            for (com.google.android.exoplayer2.trackselection.q qVar : playingPeriod.getTrackSelectorResult().f24403c) {
                if (qVar != null) {
                    qVar.onPlaybackSpeed(f10);
                }
            }
        }
    }

    private void V() {
        for (o2 playingPeriod = this.f21705t.getPlayingPeriod(); playingPeriod != null; playingPeriod = playingPeriod.getNext()) {
            for (com.google.android.exoplayer2.trackselection.q qVar : playingPeriod.getTrackSelectorResult().f24403c) {
                if (qVar != null) {
                    qVar.onDiscontinuity();
                }
            }
        }
    }

    private synchronized void V0(com.google.common.base.k kVar, long j10) {
        long jElapsedRealtime = this.f21703r.elapsedRealtime() + j10;
        boolean z10 = false;
        while (!((Boolean) kVar.get()).booleanValue() && j10 > 0) {
            try {
                this.f21703r.onThreadBlocked();
                wait(j10);
            } catch (InterruptedException unused) {
                z10 = true;
            }
            j10 = jElapsedRealtime - this.f21703r.elapsedRealtime();
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
    }

    private void W(boolean z10) {
        for (o2 playingPeriod = this.f21705t.getPlayingPeriod(); playingPeriod != null; playingPeriod = playingPeriod.getNext()) {
            for (com.google.android.exoplayer2.trackselection.q qVar : playingPeriod.getTrackSelectorResult().f24403c) {
                if (qVar != null) {
                    qVar.onPlayWhenReadyChanged(z10);
                }
            }
        }
    }

    private void X() {
        for (o2 playingPeriod = this.f21705t.getPlayingPeriod(); playingPeriod != null; playingPeriod = playingPeriod.getNext()) {
            for (com.google.android.exoplayer2.trackselection.q qVar : playingPeriod.getTrackSelectorResult().f24403c) {
                if (qVar != null) {
                    qVar.onRebuffer();
                }
            }
        }
    }

    private void Y() {
        this.f21711z.incrementPendingOperationAcks(1);
        d0(false, false, false, true);
        this.f21692g.onPrepared();
        G0(this.f21710y.f21255a.isEmpty() ? 4 : 2);
        this.f21706u.prepare(this.f21693h.getTransferListener());
        this.f21694i.sendEmptyMessage(2);
    }

    private void Z() {
        d0(true, false, true, false);
        this.f21692g.onReleased();
        G0(1);
        this.f21695j.quit();
        synchronized (this) {
            this.A = true;
            notifyAll();
        }
    }

    private void a0(int i10, int i11, com.google.android.exoplayer2.source.s0 s0Var) throws Throwable {
        this.f21711z.incrementPendingOperationAcks(1);
        y(this.f21706u.removeMediaSourceRange(i10, i11, s0Var), false);
    }

    private boolean b0() throws ExoPlaybackException {
        o2 readingPeriod = this.f21705t.getReadingPeriod();
        com.google.android.exoplayer2.trackselection.z trackSelectorResult = readingPeriod.getTrackSelectorResult();
        int i10 = 0;
        boolean z10 = false;
        while (true) {
            h3[] h3VarArr = this.f21687a;
            if (i10 >= h3VarArr.length) {
                return !z10;
            }
            h3 h3Var = h3VarArr[i10];
            if (H(h3Var)) {
                boolean z11 = h3Var.getStream() != readingPeriod.f23352c[i10];
                if (!trackSelectorResult.isRendererEnabled(i10) || z11) {
                    if (!h3Var.isCurrentStreamFinal()) {
                        h3Var.replaceStream(p(trackSelectorResult.f24403c[i10]), readingPeriod.f23352c[i10], readingPeriod.getStartPositionRendererTime(), readingPeriod.getRendererOffset());
                    } else if (h3Var.isEnded()) {
                        h(h3Var);
                    } else {
                        z10 = true;
                    }
                }
            }
            i10++;
        }
    }

    private void c0() throws ExoPlaybackException {
        float f10 = this.f21701p.getPlaybackParameters().f25656a;
        o2 readingPeriod = this.f21705t.getReadingPeriod();
        boolean z10 = true;
        for (o2 playingPeriod = this.f21705t.getPlayingPeriod(); playingPeriod != null && playingPeriod.f23353d; playingPeriod = playingPeriod.getNext()) {
            com.google.android.exoplayer2.trackselection.z zVarSelectTracks = playingPeriod.selectTracks(f10, this.f21710y.f21255a);
            if (!zVarSelectTracks.isEquivalent(playingPeriod.getTrackSelectorResult())) {
                if (z10) {
                    o2 playingPeriod2 = this.f21705t.getPlayingPeriod();
                    boolean zRemoveAfter = this.f21705t.removeAfter(playingPeriod2);
                    boolean[] zArr = new boolean[this.f21687a.length];
                    long jApplyTrackSelection = playingPeriod2.applyTrackSelection(zVarSelectTracks, this.f21710y.f21272r, zRemoveAfter, zArr);
                    PlaybackInfo playbackInfo = this.f21710y;
                    boolean z11 = (playbackInfo.f21259e == 4 || jApplyTrackSelection == playbackInfo.f21272r) ? false : true;
                    PlaybackInfo playbackInfo2 = this.f21710y;
                    this.f21710y = C(playbackInfo2.f21256b, jApplyTrackSelection, playbackInfo2.f21257c, playbackInfo2.f21258d, z11, 5);
                    if (z11) {
                        f0(jApplyTrackSelection);
                    }
                    boolean[] zArr2 = new boolean[this.f21687a.length];
                    int i10 = 0;
                    while (true) {
                        h3[] h3VarArr = this.f21687a;
                        if (i10 >= h3VarArr.length) {
                            break;
                        }
                        h3 h3Var = h3VarArr[i10];
                        boolean zH = H(h3Var);
                        zArr2[i10] = zH;
                        com.google.android.exoplayer2.source.q0 q0Var = playingPeriod2.f23352c[i10];
                        if (zH) {
                            if (q0Var != h3Var.getStream()) {
                                h(h3Var);
                            } else if (zArr[i10]) {
                                h3Var.resetPosition(this.M);
                            }
                        }
                        i10++;
                    }
                    l(zArr2);
                } else {
                    this.f21705t.removeAfter(playingPeriod);
                    if (playingPeriod.f23353d) {
                        playingPeriod.applyTrackSelection(zVarSelectTracks, Math.max(playingPeriod.f23355f.f23507b, playingPeriod.toPeriodTime(this.M)), false);
                    }
                }
                x(true);
                if (this.f21710y.f21259e != 4) {
                    M();
                    S0();
                    this.f21694i.sendEmptyMessage(2);
                    return;
                }
                return;
            }
            if (playingPeriod == readingPeriod) {
                z10 = false;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00a6 A[PHI: r4 r5 r7
      0x00a6: PHI (r4v3 com.google.android.exoplayer2.source.w$b) = (r4v2 com.google.android.exoplayer2.source.w$b), (r4v9 com.google.android.exoplayer2.source.w$b) binds: [B:30:0x0079, B:32:0x009e] A[DONT_GENERATE, DONT_INLINE]
      0x00a6: PHI (r5v2 long) = (r5v1 long), (r5v5 long) binds: [B:30:0x0079, B:32:0x009e] A[DONT_GENERATE, DONT_INLINE]
      0x00a6: PHI (r7v3 long) = (r7v2 long), (r7v5 long) binds: [B:30:0x0079, B:32:0x009e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void d0(boolean r29, boolean r30, boolean r31, boolean r32) {
        /*
            Method dump skipped, instruction units count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.b2.d0(boolean, boolean, boolean, boolean):void");
    }

    private void e(b bVar, int i10) throws Throwable {
        this.f21711z.incrementPendingOperationAcks(1);
        u2 u2Var = this.f21706u;
        if (i10 == -1) {
            i10 = u2Var.getSize();
        }
        y(u2Var.addMediaSources(i10, bVar.f21713a, bVar.f21714b), false);
    }

    private void e0() {
        o2 playingPeriod = this.f21705t.getPlayingPeriod();
        this.C = playingPeriod != null && playingPeriod.f23355f.f23513h && this.B;
    }

    private void f() throws ExoPlaybackException {
        n0(true);
    }

    private void f0(long j10) throws ExoPlaybackException {
        o2 playingPeriod = this.f21705t.getPlayingPeriod();
        long rendererTime = playingPeriod == null ? j10 + MediaPeriodQueue.INITIAL_RENDERER_POSITION_OFFSET_US : playingPeriod.toRendererTime(j10);
        this.M = rendererTime;
        this.f21701p.resetPosition(rendererTime);
        for (h3 h3Var : this.f21687a) {
            if (H(h3Var)) {
                h3Var.resetPosition(this.M);
            }
        }
        V();
    }

    private void g(d3 d3Var) {
        if (d3Var.isCanceled()) {
            return;
        }
        try {
            d3Var.getTarget().handleMessage(d3Var.getType(), d3Var.getPayload());
        } finally {
            d3Var.markAsProcessed(true);
        }
    }

    private static void g0(s3 s3Var, d dVar, s3.d dVar2, s3.b bVar) {
        int i10 = s3Var.getWindow(s3Var.getPeriodByUid(dVar.f21724e, bVar).f23549c, dVar2).f23577q;
        Object obj = s3Var.getPeriod(i10, bVar, true).f23548b;
        long j10 = bVar.f23550e;
        dVar.setResolvedPosition(i10, j10 != -9223372036854775807L ? j10 - 1 : Long.MAX_VALUE, obj);
    }

    private void h(h3 h3Var) {
        if (H(h3Var)) {
            this.f21701p.onRendererDisabled(h3Var);
            m(h3Var);
            h3Var.disable();
            this.K--;
        }
    }

    private static boolean h0(d dVar, s3 s3Var, s3 s3Var2, int i10, boolean z10, s3.d dVar2, s3.b bVar) {
        Object obj = dVar.f21724e;
        if (obj == null) {
            Pair pairK0 = k0(s3Var, new h(dVar.f21721a.getTimeline(), dVar.f21721a.getMediaItemIndex(), dVar.f21721a.getPositionMs() == Long.MIN_VALUE ? -9223372036854775807L : Util.msToUs(dVar.f21721a.getPositionMs())), false, i10, z10, dVar2, bVar);
            if (pairK0 == null) {
                return false;
            }
            dVar.setResolvedPosition(s3Var.getIndexOfPeriod(pairK0.first), ((Long) pairK0.second).longValue(), pairK0.first);
            if (dVar.f21721a.getPositionMs() == Long.MIN_VALUE) {
                g0(s3Var, dVar, dVar2, bVar);
            }
            return true;
        }
        int indexOfPeriod = s3Var.getIndexOfPeriod(obj);
        if (indexOfPeriod == -1) {
            return false;
        }
        if (dVar.f21721a.getPositionMs() == Long.MIN_VALUE) {
            g0(s3Var, dVar, dVar2, bVar);
            return true;
        }
        dVar.f21722b = indexOfPeriod;
        s3Var2.getPeriodByUid(dVar.f21724e, bVar);
        if (bVar.f23552g && s3Var2.getWindow(bVar.f23549c, dVar2).f23576p == s3Var2.getIndexOfPeriod(dVar.f21724e)) {
            Pair<Object, Long> periodPositionUs = s3Var.getPeriodPositionUs(dVar2, bVar, s3Var.getPeriodByUid(dVar.f21724e, bVar).f23549c, dVar.f21723c + bVar.getPositionInWindowUs());
            dVar.setResolvedPosition(s3Var.getIndexOfPeriod(periodPositionUs.first), ((Long) periodPositionUs.second).longValue(), periodPositionUs.first);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x01a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void i() throws com.google.android.exoplayer2.ExoPlaybackException, java.io.IOException {
        /*
            Method dump skipped, instruction units count: 498
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.b2.i():void");
    }

    private void i0(s3 s3Var, s3 s3Var2) {
        if (s3Var.isEmpty() && s3Var2.isEmpty()) {
            return;
        }
        for (int size = this.f21702q.size() - 1; size >= 0; size--) {
            if (!h0((d) this.f21702q.get(size), s3Var, s3Var2, this.F, this.G, this.f21697l, this.f21698m)) {
                ((d) this.f21702q.get(size)).f21721a.markAsProcessed(false);
                this.f21702q.remove(size);
            }
        }
        Collections.sort(this.f21702q);
    }

    private void j(int i10, boolean z10) throws ExoPlaybackException {
        h3 h3Var = this.f21687a[i10];
        if (H(h3Var)) {
            return;
        }
        o2 readingPeriod = this.f21705t.getReadingPeriod();
        boolean z11 = readingPeriod == this.f21705t.getPlayingPeriod();
        com.google.android.exoplayer2.trackselection.z trackSelectorResult = readingPeriod.getTrackSelectorResult();
        i3 i3Var = trackSelectorResult.f24402b[i10];
        Format[] formatArrP = p(trackSelectorResult.f24403c[i10]);
        boolean z12 = J0() && this.f21710y.f21259e == 3;
        boolean z13 = !z10 && z12;
        this.K++;
        this.f21688b.add(h3Var);
        h3Var.enable(i3Var, formatArrP, readingPeriod.f23352c[i10], this.M, z13, z11, readingPeriod.getStartPositionRendererTime(), readingPeriod.getRendererOffset());
        h3Var.handleMessage(11, new a());
        this.f21701p.onRendererEnabled(h3Var);
        if (z12) {
            h3Var.start();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static com.google.android.exoplayer2.b2.g j0(com.google.android.exoplayer2.s3 r30, com.google.android.exoplayer2.PlaybackInfo r31, com.google.android.exoplayer2.b2.h r32, com.google.android.exoplayer2.r2 r33, int r34, boolean r35, com.google.android.exoplayer2.s3.d r36, com.google.android.exoplayer2.s3.b r37) {
        /*
            Method dump skipped, instruction units count: 492
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.b2.j0(com.google.android.exoplayer2.s3, com.google.android.exoplayer2.PlaybackInfo, com.google.android.exoplayer2.b2$h, com.google.android.exoplayer2.r2, int, boolean, com.google.android.exoplayer2.s3$d, com.google.android.exoplayer2.s3$b):com.google.android.exoplayer2.b2$g");
    }

    private void k() throws ExoPlaybackException {
        l(new boolean[this.f21687a.length]);
    }

    private static Pair k0(s3 s3Var, h hVar, boolean z10, int i10, boolean z11, s3.d dVar, s3.b bVar) {
        Pair<Object, Long> periodPositionUs;
        Object objL0;
        s3 s3Var2 = hVar.f21738a;
        if (s3Var.isEmpty()) {
            return null;
        }
        s3 s3Var3 = s3Var2.isEmpty() ? s3Var : s3Var2;
        try {
            periodPositionUs = s3Var3.getPeriodPositionUs(dVar, bVar, hVar.f21739b, hVar.f21740c);
        } catch (IndexOutOfBoundsException unused) {
        }
        if (s3Var.equals(s3Var3)) {
            return periodPositionUs;
        }
        if (s3Var.getIndexOfPeriod(periodPositionUs.first) != -1) {
            return (s3Var3.getPeriodByUid(periodPositionUs.first, bVar).f23552g && s3Var3.getWindow(bVar.f23549c, dVar).f23576p == s3Var3.getIndexOfPeriod(periodPositionUs.first)) ? s3Var.getPeriodPositionUs(dVar, bVar, s3Var.getPeriodByUid(periodPositionUs.first, bVar).f23549c, hVar.f21740c) : periodPositionUs;
        }
        if (z10 && (objL0 = l0(dVar, bVar, i10, z11, periodPositionUs.first, s3Var3, s3Var)) != null) {
            return s3Var.getPeriodPositionUs(dVar, bVar, s3Var.getPeriodByUid(objL0, bVar).f23549c, -9223372036854775807L);
        }
        return null;
    }

    private void l(boolean[] zArr) throws ExoPlaybackException {
        o2 readingPeriod = this.f21705t.getReadingPeriod();
        com.google.android.exoplayer2.trackselection.z trackSelectorResult = readingPeriod.getTrackSelectorResult();
        for (int i10 = 0; i10 < this.f21687a.length; i10++) {
            if (!trackSelectorResult.isRendererEnabled(i10) && this.f21688b.remove(this.f21687a[i10])) {
                this.f21687a[i10].reset();
            }
        }
        for (int i11 = 0; i11 < this.f21687a.length; i11++) {
            if (trackSelectorResult.isRendererEnabled(i11)) {
                j(i11, zArr[i11]);
            }
        }
        readingPeriod.f23356g = true;
    }

    static Object l0(s3.d dVar, s3.b bVar, int i10, boolean z10, Object obj, s3 s3Var, s3 s3Var2) {
        int indexOfPeriod = s3Var.getIndexOfPeriod(obj);
        int periodCount = s3Var.getPeriodCount();
        int nextPeriodIndex = indexOfPeriod;
        int indexOfPeriod2 = -1;
        for (int i11 = 0; i11 < periodCount && indexOfPeriod2 == -1; i11++) {
            nextPeriodIndex = s3Var.getNextPeriodIndex(nextPeriodIndex, bVar, dVar, i10, z10);
            if (nextPeriodIndex == -1) {
                break;
            }
            indexOfPeriod2 = s3Var2.getIndexOfPeriod(s3Var.getUidOfPeriod(nextPeriodIndex));
        }
        if (indexOfPeriod2 == -1) {
            return null;
        }
        return s3Var2.getUidOfPeriod(indexOfPeriod2);
    }

    private void m(h3 h3Var) {
        if (h3Var.getState() == 2) {
            h3Var.stop();
        }
    }

    private void m0(long j10, long j11) {
        this.f21694i.sendEmptyMessageAtTime(2, j10 + j11);
    }

    private ImmutableList n(com.google.android.exoplayer2.trackselection.q[] qVarArr) {
        ImmutableList.a aVar = new ImmutableList.a();
        boolean z10 = false;
        for (com.google.android.exoplayer2.trackselection.q qVar : qVarArr) {
            if (qVar != null) {
                Metadata metadata = qVar.getFormat(0).f21096k;
                if (metadata == null) {
                    aVar.add((Object) new Metadata(new Metadata.Entry[0]));
                } else {
                    aVar.add((Object) metadata);
                    z10 = true;
                }
            }
        }
        return z10 ? aVar.build() : ImmutableList.of();
    }

    private void n0(boolean z10) throws ExoPlaybackException {
        w.b bVar = this.f21705t.getPlayingPeriod().f23355f.f23506a;
        long jQ0 = q0(bVar, this.f21710y.f21272r, true, false);
        if (jQ0 != this.f21710y.f21272r) {
            PlaybackInfo playbackInfo = this.f21710y;
            this.f21710y = C(bVar, jQ0, playbackInfo.f21257c, playbackInfo.f21258d, z10, 5);
        }
    }

    private long o() {
        PlaybackInfo playbackInfo = this.f21710y;
        return q(playbackInfo.f21255a, playbackInfo.f21256b.f23924a, playbackInfo.f21272r);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00ac A[Catch: all -> 0x00af, TryCatch #1 {all -> 0x00af, blocks: (B:22:0x00a2, B:24:0x00ac, B:29:0x00b6, B:31:0x00bc, B:32:0x00bf, B:34:0x00c5, B:36:0x00cf, B:38:0x00d7, B:42:0x00df, B:44:0x00e9, B:46:0x00f9, B:50:0x0103, B:54:0x0115, B:58:0x011e), top: B:74:0x00a2 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void o0(com.google.android.exoplayer2.b2.h r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.b2.o0(com.google.android.exoplayer2.b2$h):void");
    }

    private static Format[] p(com.google.android.exoplayer2.trackselection.q qVar) {
        int length = qVar != null ? qVar.length() : 0;
        Format[] formatArr = new Format[length];
        for (int i10 = 0; i10 < length; i10++) {
            formatArr[i10] = qVar.getFormat(i10);
        }
        return formatArr;
    }

    private long p0(w.b bVar, long j10, boolean z10) {
        return q0(bVar, j10, this.f21705t.getPlayingPeriod() != this.f21705t.getReadingPeriod(), z10);
    }

    private long q(s3 s3Var, Object obj, long j10) {
        s3Var.getWindow(s3Var.getPeriodByUid(obj, this.f21698m).f23549c, this.f21697l);
        s3.d dVar = this.f21697l;
        if (dVar.f23567g != -9223372036854775807L && dVar.isLive()) {
            s3.d dVar2 = this.f21697l;
            if (dVar2.f23570j) {
                return Util.msToUs(dVar2.getCurrentUnixTimeMs() - this.f21697l.f23567g) - (j10 + this.f21698m.getPositionInWindowUs());
            }
        }
        return -9223372036854775807L;
    }

    private long q0(w.b bVar, long j10, boolean z10, boolean z11) throws ExoPlaybackException {
        O0();
        this.D = false;
        if (z11 || this.f21710y.f21259e == 3) {
            G0(2);
        }
        o2 playingPeriod = this.f21705t.getPlayingPeriod();
        o2 next = playingPeriod;
        while (next != null && !bVar.equals(next.f23355f.f23506a)) {
            next = next.getNext();
        }
        if (z10 || playingPeriod != next || (next != null && next.toRendererTime(j10) < 0)) {
            for (h3 h3Var : this.f21687a) {
                h(h3Var);
            }
            if (next != null) {
                while (this.f21705t.getPlayingPeriod() != next) {
                    this.f21705t.advancePlayingPeriod();
                }
                this.f21705t.removeAfter(next);
                next.setRendererOffset(MediaPeriodQueue.INITIAL_RENDERER_POSITION_OFFSET_US);
                k();
            }
        }
        if (next != null) {
            this.f21705t.removeAfter(next);
            if (!next.f23353d) {
                next.f23355f = next.f23355f.copyWithStartPositionUs(j10);
            } else if (next.f23354e) {
                j10 = next.f23350a.seekToUs(j10);
                next.f23350a.discardBuffer(j10 - this.f21699n, this.f21700o);
            }
            f0(j10);
            M();
        } else {
            this.f21705t.clear();
            f0(j10);
        }
        x(false);
        this.f21694i.sendEmptyMessage(2);
        return j10;
    }

    private long r() {
        o2 readingPeriod = this.f21705t.getReadingPeriod();
        if (readingPeriod == null) {
            return 0L;
        }
        long rendererOffset = readingPeriod.getRendererOffset();
        if (!readingPeriod.f23353d) {
            return rendererOffset;
        }
        int i10 = 0;
        while (true) {
            h3[] h3VarArr = this.f21687a;
            if (i10 >= h3VarArr.length) {
                return rendererOffset;
            }
            if (H(h3VarArr[i10]) && this.f21687a[i10].getStream() == readingPeriod.f23352c[i10]) {
                long readingPositionUs = this.f21687a[i10].getReadingPositionUs();
                if (readingPositionUs == Long.MIN_VALUE) {
                    return Long.MIN_VALUE;
                }
                rendererOffset = Math.max(readingPositionUs, rendererOffset);
            }
            i10++;
        }
    }

    private void r0(d3 d3Var) {
        if (d3Var.getPositionMs() == -9223372036854775807L) {
            s0(d3Var);
            return;
        }
        if (this.f21710y.f21255a.isEmpty()) {
            this.f21702q.add(new d(d3Var));
            return;
        }
        d dVar = new d(d3Var);
        s3 s3Var = this.f21710y.f21255a;
        if (!h0(dVar, s3Var, s3Var, this.F, this.G, this.f21697l, this.f21698m)) {
            d3Var.markAsProcessed(false);
        } else {
            this.f21702q.add(dVar);
            Collections.sort(this.f21702q);
        }
    }

    private Pair s(s3 s3Var) {
        if (s3Var.isEmpty()) {
            return Pair.create(PlaybackInfo.getDummyPeriodForEmptyTimeline(), 0L);
        }
        Pair<Object, Long> periodPositionUs = s3Var.getPeriodPositionUs(this.f21697l, this.f21698m, s3Var.getFirstWindowIndex(this.G), -9223372036854775807L);
        w.b bVarResolveMediaPeriodIdForAdsAfterPeriodPositionChange = this.f21705t.resolveMediaPeriodIdForAdsAfterPeriodPositionChange(s3Var, periodPositionUs.first, 0L);
        long jLongValue = ((Long) periodPositionUs.second).longValue();
        if (bVarResolveMediaPeriodIdForAdsAfterPeriodPositionChange.isAd()) {
            s3Var.getPeriodByUid(bVarResolveMediaPeriodIdForAdsAfterPeriodPositionChange.f23924a, this.f21698m);
            jLongValue = bVarResolveMediaPeriodIdForAdsAfterPeriodPositionChange.f23926c == this.f21698m.getFirstAdIndexToPlay(bVarResolveMediaPeriodIdForAdsAfterPeriodPositionChange.f23925b) ? this.f21698m.getAdResumePositionUs() : 0L;
        }
        return Pair.create(bVarResolveMediaPeriodIdForAdsAfterPeriodPositionChange, Long.valueOf(jLongValue));
    }

    private void s0(d3 d3Var) {
        if (d3Var.getLooper() != this.f21696k) {
            this.f21694i.obtainMessage(15, d3Var).sendToTarget();
            return;
        }
        g(d3Var);
        int i10 = this.f21710y.f21259e;
        if (i10 == 3 || i10 == 2) {
            this.f21694i.sendEmptyMessage(2);
        }
    }

    private long t() {
        return u(this.f21710y.f21270p);
    }

    private void t0(final d3 d3Var) {
        Looper looper = d3Var.getLooper();
        if (looper.getThread().isAlive()) {
            this.f21703r.createHandler(looper, null).post(new Runnable() { // from class: com.google.android.exoplayer2.a2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f21281a.L(d3Var);
                }
            });
        } else {
            Log.w("TAG", "Trying to send message on a dead thread.");
            d3Var.markAsProcessed(false);
        }
    }

    private long u(long j10) {
        o2 loadingPeriod = this.f21705t.getLoadingPeriod();
        if (loadingPeriod == null) {
            return 0L;
        }
        return Math.max(0L, j10 - loadingPeriod.toPeriodTime(this.M));
    }

    private void u0(long j10) {
        for (h3 h3Var : this.f21687a) {
            if (h3Var.getStream() != null) {
                v0(h3Var, j10);
            }
        }
    }

    private void v(com.google.android.exoplayer2.source.u uVar) {
        if (this.f21705t.isLoading(uVar)) {
            this.f21705t.reevaluateBuffer(this.M);
            M();
        }
    }

    private void v0(h3 h3Var, long j10) {
        h3Var.setCurrentStreamFinal();
        if (h3Var instanceof z2.p) {
            ((z2.p) h3Var).setFinalStreamEndPositionUs(j10);
        }
    }

    private void w(IOException iOException, int i10) {
        ExoPlaybackException exoPlaybackExceptionCreateForSource = ExoPlaybackException.createForSource(iOException, i10);
        o2 playingPeriod = this.f21705t.getPlayingPeriod();
        if (playingPeriod != null) {
            exoPlaybackExceptionCreateForSource = exoPlaybackExceptionCreateForSource.f(playingPeriod.f23355f.f23506a);
        }
        Log.e("ExoPlayerImplInternal", "Playback error", exoPlaybackExceptionCreateForSource);
        N0(false, false);
        this.f21710y = this.f21710y.copyWithPlaybackError(exoPlaybackExceptionCreateForSource);
    }

    private void w0(boolean z10, AtomicBoolean atomicBoolean) {
        if (this.H != z10) {
            this.H = z10;
            if (!z10) {
                for (h3 h3Var : this.f21687a) {
                    if (!H(h3Var) && this.f21688b.remove(h3Var)) {
                        h3Var.reset();
                    }
                }
            }
        }
        if (atomicBoolean != null) {
            synchronized (this) {
                atomicBoolean.set(true);
                notifyAll();
            }
        }
    }

    private void x(boolean z10) {
        o2 loadingPeriod = this.f21705t.getLoadingPeriod();
        w.b bVar = loadingPeriod == null ? this.f21710y.f21256b : loadingPeriod.f23355f.f23506a;
        boolean zEquals = this.f21710y.f21265k.equals(bVar);
        if (!zEquals) {
            this.f21710y = this.f21710y.copyWithLoadingMediaPeriodId(bVar);
        }
        PlaybackInfo playbackInfo = this.f21710y;
        playbackInfo.f21270p = loadingPeriod == null ? playbackInfo.f21272r : loadingPeriod.getBufferedPositionUs();
        this.f21710y.f21271q = t();
        if ((!zEquals || z10) && loadingPeriod != null && loadingPeriod.f23353d) {
            Q0(loadingPeriod.getTrackGroups(), loadingPeriod.getTrackSelectorResult());
        }
    }

    private void x0(b bVar) throws Throwable {
        this.f21711z.incrementPendingOperationAcks(1);
        if (bVar.f21715c != -1) {
            this.L = new h(new e3(bVar.f21713a, bVar.f21714b), bVar.f21715c, bVar.f21716d);
        }
        y(this.f21706u.setMediaSources(bVar.f21713a, bVar.f21714b), false);
    }

    private void y(s3 s3Var, boolean z10) throws Throwable {
        int i10;
        int i11;
        boolean z11;
        g gVarJ0 = j0(s3Var, this.f21710y, this.L, this.f21705t, this.F, this.G, this.f21697l, this.f21698m);
        w.b bVar = gVarJ0.f21732a;
        long j10 = gVarJ0.f21734c;
        boolean z12 = gVarJ0.f21735d;
        long jP0 = gVarJ0.f21733b;
        boolean z13 = (this.f21710y.f21256b.equals(bVar) && jP0 == this.f21710y.f21272r) ? false : true;
        h hVar = null;
        try {
            if (gVarJ0.f21736e) {
                if (this.f21710y.f21259e != 1) {
                    G0(4);
                }
                d0(false, false, false, true);
            }
            try {
                if (z13) {
                    i11 = 4;
                    z11 = false;
                    if (!s3Var.isEmpty()) {
                        for (o2 playingPeriod = this.f21705t.getPlayingPeriod(); playingPeriod != null; playingPeriod = playingPeriod.getNext()) {
                            if (playingPeriod.f23355f.f23506a.equals(bVar)) {
                                playingPeriod.f23355f = this.f21705t.getUpdatedMediaPeriodInfo(s3Var, playingPeriod.f23355f);
                                playingPeriod.updateClipping();
                            }
                        }
                        jP0 = p0(bVar, jP0, z12);
                    }
                } else {
                    try {
                        try {
                            i11 = 4;
                            z11 = false;
                            if (!this.f21705t.updateQueuedPeriods(s3Var, this.M, r())) {
                                n0(false);
                            }
                        } catch (Throwable th) {
                            th = th;
                            i10 = 4;
                            hVar = null;
                            PlaybackInfo playbackInfo = this.f21710y;
                            h hVar2 = hVar;
                            T0(s3Var, bVar, playbackInfo.f21255a, playbackInfo.f21256b, gVarJ0.f21737f ? jP0 : -9223372036854775807L);
                            if (z13 || j10 != this.f21710y.f21257c) {
                                PlaybackInfo playbackInfo2 = this.f21710y;
                                Object obj = playbackInfo2.f21256b.f23924a;
                                s3 s3Var2 = playbackInfo2.f21255a;
                                this.f21710y = C(bVar, jP0, j10, this.f21710y.f21258d, z13 && z10 && !s3Var2.isEmpty() && !s3Var2.getPeriodByUid(obj, this.f21698m).f23552g, s3Var.getIndexOfPeriod(obj) == -1 ? i10 : 3);
                            }
                            e0();
                            i0(s3Var, this.f21710y.f21255a);
                            this.f21710y = this.f21710y.copyWithTimeline(s3Var);
                            if (!s3Var.isEmpty()) {
                                this.L = hVar2;
                            }
                            x(false);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        i10 = 4;
                    }
                }
                PlaybackInfo playbackInfo3 = this.f21710y;
                T0(s3Var, bVar, playbackInfo3.f21255a, playbackInfo3.f21256b, gVarJ0.f21737f ? jP0 : -9223372036854775807L);
                if (z13 || j10 != this.f21710y.f21257c) {
                    PlaybackInfo playbackInfo4 = this.f21710y;
                    Object obj2 = playbackInfo4.f21256b.f23924a;
                    s3 s3Var3 = playbackInfo4.f21255a;
                    this.f21710y = C(bVar, jP0, j10, this.f21710y.f21258d, (!z13 || !z10 || s3Var3.isEmpty() || s3Var3.getPeriodByUid(obj2, this.f21698m).f23552g) ? z11 : true, s3Var.getIndexOfPeriod(obj2) == -1 ? i11 : 3);
                }
                e0();
                i0(s3Var, this.f21710y.f21255a);
                this.f21710y = this.f21710y.copyWithTimeline(s3Var);
                if (!s3Var.isEmpty()) {
                    this.L = null;
                }
                x(z11);
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
            i10 = 4;
        }
    }

    private void y0(boolean z10) {
        if (z10 == this.J) {
            return;
        }
        this.J = z10;
        if (z10 || !this.f21710y.f21269o) {
            return;
        }
        this.f21694i.sendEmptyMessage(2);
    }

    private void z(com.google.android.exoplayer2.source.u uVar) throws ExoPlaybackException {
        if (this.f21705t.isLoading(uVar)) {
            o2 loadingPeriod = this.f21705t.getLoadingPeriod();
            loadingPeriod.handlePrepared(this.f21701p.getPlaybackParameters().f25656a, this.f21710y.f21255a);
            Q0(loadingPeriod.getTrackGroups(), loadingPeriod.getTrackSelectorResult());
            if (loadingPeriod == this.f21705t.getPlayingPeriod()) {
                f0(loadingPeriod.f23355f.f23507b);
                k();
                PlaybackInfo playbackInfo = this.f21710y;
                w.b bVar = playbackInfo.f21256b;
                long j10 = loadingPeriod.f23355f.f23507b;
                this.f21710y = C(bVar, j10, playbackInfo.f21257c, j10, false, 5);
            }
            M();
        }
    }

    private void z0(boolean z10) throws ExoPlaybackException {
        this.B = z10;
        e0();
        if (!this.C || this.f21705t.getReadingPeriod() == this.f21705t.getPlayingPeriod()) {
            return;
        }
        n0(true);
        x(false);
    }

    public void addMediaSources(int i10, List<u2.c> list, com.google.android.exoplayer2.source.s0 s0Var) {
        this.f21694i.obtainMessage(18, i10, 0, new b(list, s0Var, -1, -9223372036854775807L, null)).sendToTarget();
    }

    public void experimentalSetForegroundModeTimeoutMs(long j10) {
        this.Q = j10;
    }

    public void experimentalSetOffloadSchedulingEnabled(boolean z10) {
        this.f21694i.obtainMessage(24, z10 ? 1 : 0, 0).sendToTarget();
    }

    public Looper getPlaybackLooper() {
        return this.f21696k;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) throws Throwable {
        int i10;
        o2 readingPeriod;
        try {
            switch (message.what) {
                case 0:
                    Y();
                    break;
                case 1:
                    A0(message.arg1 != 0, message.arg2, true, 1);
                    break;
                case 2:
                    i();
                    break;
                case 3:
                    o0((h) message.obj);
                    break;
                case 4:
                    B0((z2) message.obj);
                    break;
                case 5:
                    D0((k3) message.obj);
                    break;
                case 6:
                    N0(false, true);
                    break;
                case 7:
                    Z();
                    return true;
                case 8:
                    z((com.google.android.exoplayer2.source.u) message.obj);
                    break;
                case 9:
                    v((com.google.android.exoplayer2.source.u) message.obj);
                    break;
                case 10:
                    c0();
                    break;
                case 11:
                    C0(message.arg1);
                    break;
                case 12:
                    E0(message.arg1 != 0);
                    break;
                case 13:
                    w0(message.arg1 != 0, (AtomicBoolean) message.obj);
                    break;
                case 14:
                    r0((d3) message.obj);
                    break;
                case 15:
                    t0((d3) message.obj);
                    break;
                case 16:
                    B((z2) message.obj, false);
                    break;
                case 17:
                    x0((b) message.obj);
                    break;
                case 18:
                    e((b) message.obj, message.arg1);
                    break;
                case 19:
                    U((c) message.obj);
                    break;
                case 20:
                    a0(message.arg1, message.arg2, (com.google.android.exoplayer2.source.s0) message.obj);
                    break;
                case 21:
                    F0((com.google.android.exoplayer2.source.s0) message.obj);
                    break;
                case 22:
                    T();
                    break;
                case 23:
                    z0(message.arg1 != 0);
                    break;
                case 24:
                    y0(message.arg1 == 1);
                    break;
                case 25:
                    f();
                    break;
                default:
                    return false;
            }
        } catch (ExoPlaybackException e10) {
            e = e10;
            if (e.type == 1 && (readingPeriod = this.f21705t.getReadingPeriod()) != null) {
                e = e.f(readingPeriod.f23355f.f23506a);
            }
            if (e.isRecoverable && this.P == null) {
                Log.w("ExoPlayerImplInternal", "Recoverable renderer error", e);
                this.P = e;
                com.google.android.exoplayer2.util.i iVar = this.f21694i;
                iVar.sendMessageAtFrontOfQueue(iVar.obtainMessage(25, e));
            } else {
                ExoPlaybackException exoPlaybackException = this.P;
                if (exoPlaybackException != null) {
                    exoPlaybackException.addSuppressed(e);
                    e = this.P;
                }
                Log.e("ExoPlayerImplInternal", "Playback error", e);
                N0(true, false);
                this.f21710y = this.f21710y.copyWithPlaybackError(e);
            }
        } catch (ParserException e11) {
            int i11 = e11.dataType;
            if (i11 == 1) {
                i10 = e11.contentIsMalformed ? 3001 : 3003;
            } else {
                if (i11 == 4) {
                    i10 = e11.contentIsMalformed ? 3002 : 3004;
                }
                w(e11, i);
            }
            i = i10;
            w(e11, i);
        } catch (DrmSession.DrmSessionException e12) {
            w(e12, e12.errorCode);
        } catch (BehindLiveWindowException e13) {
            w(e13, 1002);
        } catch (DataSourceException e14) {
            w(e14, e14.reason);
        } catch (IOException e15) {
            w(e15, 2000);
        } catch (RuntimeException e16) {
            ExoPlaybackException exoPlaybackExceptionCreateForUnexpected = ExoPlaybackException.createForUnexpected(e16, ((e16 instanceof IllegalStateException) || (e16 instanceof IllegalArgumentException)) ? 1004 : 1000);
            Log.e("ExoPlayerImplInternal", "Playback error", exoPlaybackExceptionCreateForUnexpected);
            N0(true, false);
            this.f21710y = this.f21710y.copyWithPlaybackError(exoPlaybackExceptionCreateForUnexpected);
        }
        N();
        return true;
    }

    public void moveMediaSources(int i10, int i11, int i12, com.google.android.exoplayer2.source.s0 s0Var) {
        this.f21694i.obtainMessage(19, new c(i10, i11, i12, s0Var)).sendToTarget();
    }

    @Override // com.google.android.exoplayer2.j.a
    public void onPlaybackParametersChanged(z2 z2Var) {
        this.f21694i.obtainMessage(16, z2Var).sendToTarget();
    }

    @Override // com.google.android.exoplayer2.u2.d
    public void onPlaylistUpdateRequested() {
        this.f21694i.sendEmptyMessage(22);
    }

    @Override // com.google.android.exoplayer2.source.u.a
    public void onPrepared(com.google.android.exoplayer2.source.u uVar) {
        this.f21694i.obtainMessage(8, uVar).sendToTarget();
    }

    @Override // com.google.android.exoplayer2.trackselection.y.a
    public void onTrackSelectionsInvalidated() {
        this.f21694i.sendEmptyMessage(10);
    }

    public void prepare() {
        this.f21694i.obtainMessage(0).sendToTarget();
    }

    public synchronized boolean release() {
        if (!this.A && this.f21695j.isAlive()) {
            this.f21694i.sendEmptyMessage(7);
            V0(new com.google.common.base.k() { // from class: com.google.android.exoplayer2.z1
                @Override // com.google.common.base.k
                public final Object get() {
                    return this.f25653a.K();
                }
            }, this.f21708w);
            return this.A;
        }
        return true;
    }

    public void removeMediaSources(int i10, int i11, com.google.android.exoplayer2.source.s0 s0Var) {
        this.f21694i.obtainMessage(20, i10, i11, s0Var).sendToTarget();
    }

    public void seekTo(s3 s3Var, int i10, long j10) {
        this.f21694i.obtainMessage(3, new h(s3Var, i10, j10)).sendToTarget();
    }

    @Override // com.google.android.exoplayer2.d3.a
    public synchronized void sendMessage(d3 d3Var) {
        if (!this.A && this.f21695j.isAlive()) {
            this.f21694i.obtainMessage(14, d3Var).sendToTarget();
            return;
        }
        Log.w("ExoPlayerImplInternal", "Ignoring messages sent after release.");
        d3Var.markAsProcessed(false);
    }

    public synchronized boolean setForegroundMode(boolean z10) {
        if (!this.A && this.f21695j.isAlive()) {
            if (z10) {
                this.f21694i.obtainMessage(13, 1, 0).sendToTarget();
                return true;
            }
            AtomicBoolean atomicBoolean = new AtomicBoolean();
            this.f21694i.obtainMessage(13, 0, 0, atomicBoolean).sendToTarget();
            V0(new androidx.media3.exoplayer.x1(atomicBoolean), this.Q);
            return atomicBoolean.get();
        }
        return true;
    }

    public void setMediaSources(List<u2.c> list, int i10, long j10, com.google.android.exoplayer2.source.s0 s0Var) {
        this.f21694i.obtainMessage(17, new b(list, s0Var, i10, j10, null)).sendToTarget();
    }

    public void setPauseAtEndOfWindow(boolean z10) {
        this.f21694i.obtainMessage(23, z10 ? 1 : 0, 0).sendToTarget();
    }

    public void setPlayWhenReady(boolean z10, int i10) {
        this.f21694i.obtainMessage(1, z10 ? 1 : 0, i10).sendToTarget();
    }

    public void setPlaybackParameters(z2 z2Var) {
        this.f21694i.obtainMessage(4, z2Var).sendToTarget();
    }

    public void setRepeatMode(int i10) {
        this.f21694i.obtainMessage(11, i10, 0).sendToTarget();
    }

    public void setSeekParameters(k3 k3Var) {
        this.f21694i.obtainMessage(5, k3Var).sendToTarget();
    }

    public void setShuffleModeEnabled(boolean z10) {
        this.f21694i.obtainMessage(12, z10 ? 1 : 0, 0).sendToTarget();
    }

    public void setShuffleOrder(com.google.android.exoplayer2.source.s0 s0Var) {
        this.f21694i.obtainMessage(21, s0Var).sendToTarget();
    }

    public void stop() {
        this.f21694i.obtainMessage(6).sendToTarget();
    }

    @Override // com.google.android.exoplayer2.source.u.a, com.google.android.exoplayer2.source.r0.a
    public void onContinueLoadingRequested(com.google.android.exoplayer2.source.u uVar) {
        this.f21694i.obtainMessage(9, uVar).sendToTarget();
    }
}
