package io.odeeo.internal.e;

import android.os.Looper;
import android.util.SparseArray;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import com.ironsource.mediationsdk.logger.IronSourceError;
import io.odeeo.internal.c0.q;
import io.odeeo.internal.c0.s;
import io.odeeo.internal.c0.t;
import io.odeeo.internal.c0.u;
import io.odeeo.internal.d.a0;
import io.odeeo.internal.d.i0;
import io.odeeo.internal.d.k0;
import io.odeeo.internal.d.l0;
import io.odeeo.internal.d.m;
import io.odeeo.internal.d.y0;
import io.odeeo.internal.d.z;
import io.odeeo.internal.d.z0;
import io.odeeo.internal.e.b;
import io.odeeo.internal.f.g;
import io.odeeo.internal.g.e;
import io.odeeo.internal.g.i;
import io.odeeo.internal.p0.h;
import io.odeeo.internal.r0.d;
import io.odeeo.internal.s0.g0;
import io.odeeo.internal.s0.n;
import io.odeeo.internal.s0.o;
import io.odeeo.internal.t0.l;
import io.odeeo.internal.v0.p;
import io.odeeo.internal.w0.h1;
import io.odeeo.internal.w0.j1;
import io.odeeo.internal.w0.v1;
import java.io.IOException;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public class a implements l0.e, g, l, u, d.a, io.odeeo.internal.h.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.odeeo.internal.s0.d f71558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y0.b f71559b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y0.d f71560c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0953a f71561d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SparseArray<b.a> f71562e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public o<b> f71563f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public l0 f71564g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public n f71565h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f71566i;

    /* JADX INFO: renamed from: io.odeeo.internal.e.a$a, reason: collision with other inner class name */
    public static final class C0953a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final y0.b f71567a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public h1<t.a> f71568b = h1.of();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public j1<t.a, y0> f71569c = j1.of();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        public t.a f71570d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public t.a f71571e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public t.a f71572f;

        public C0953a(y0.b bVar) {
            this.f71567a = bVar;
        }

        @Nullable
        public t.a getCurrentPlayerMediaPeriod() {
            return this.f71570d;
        }

        @Nullable
        public t.a getLoadingMediaPeriod() {
            if (this.f71568b.isEmpty()) {
                return null;
            }
            return (t.a) v1.getLast(this.f71568b);
        }

        @Nullable
        public y0 getMediaPeriodIdTimeline(t.a aVar) {
            return this.f71569c.get(aVar);
        }

        @Nullable
        public t.a getPlayingMediaPeriod() {
            return this.f71571e;
        }

        @Nullable
        public t.a getReadingMediaPeriod() {
            return this.f71572f;
        }

        public void onPositionDiscontinuity(l0 l0Var) {
            this.f71570d = a(l0Var, this.f71568b, this.f71571e, this.f71567a);
        }

        public void onQueueUpdated(List<t.a> list, @Nullable t.a aVar, l0 l0Var) {
            this.f71568b = h1.copyOf((Collection) list);
            if (!list.isEmpty()) {
                this.f71571e = list.get(0);
                this.f71572f = (t.a) io.odeeo.internal.s0.a.checkNotNull(aVar);
            }
            if (this.f71570d == null) {
                this.f71570d = a(l0Var, this.f71568b, this.f71571e, this.f71567a);
            }
            a(l0Var.getCurrentTimeline());
        }

        public void onTimelineChanged(l0 l0Var) {
            this.f71570d = a(l0Var, this.f71568b, this.f71571e, this.f71567a);
            a(l0Var.getCurrentTimeline());
        }

        public final void a(y0 y0Var) {
            j1.b<t.a, y0> bVarBuilder = j1.builder();
            if (this.f71568b.isEmpty()) {
                a(bVarBuilder, this.f71571e, y0Var);
                if (!p.equal(this.f71572f, this.f71571e)) {
                    a(bVarBuilder, this.f71572f, y0Var);
                }
                if (!p.equal(this.f71570d, this.f71571e) && !p.equal(this.f71570d, this.f71572f)) {
                    a(bVarBuilder, this.f71570d, y0Var);
                }
            } else {
                for (int i10 = 0; i10 < this.f71568b.size(); i10++) {
                    a(bVarBuilder, this.f71568b.get(i10), y0Var);
                }
                if (!this.f71568b.contains(this.f71570d)) {
                    a(bVarBuilder, this.f71570d, y0Var);
                }
            }
            this.f71569c = bVarBuilder.build();
        }

        public final void a(j1.b<t.a, y0> bVar, @Nullable t.a aVar, y0 y0Var) {
            if (aVar == null) {
                return;
            }
            if (y0Var.getIndexOfPeriod(aVar.f70664a) != -1) {
                bVar.put(aVar, y0Var);
                return;
            }
            y0 y0Var2 = this.f71569c.get(aVar);
            if (y0Var2 != null) {
                bVar.put(aVar, y0Var2);
            }
        }

        @Nullable
        public static t.a a(l0 l0Var, h1<t.a> h1Var, @Nullable t.a aVar, y0.b bVar) {
            y0 currentTimeline = l0Var.getCurrentTimeline();
            int currentPeriodIndex = l0Var.getCurrentPeriodIndex();
            Object uidOfPeriod = currentTimeline.isEmpty() ? null : currentTimeline.getUidOfPeriod(currentPeriodIndex);
            int adGroupIndexAfterPositionUs = (l0Var.isPlayingAd() || currentTimeline.isEmpty()) ? -1 : currentTimeline.getPeriod(currentPeriodIndex, bVar).getAdGroupIndexAfterPositionUs(g0.msToUs(l0Var.getCurrentPosition()) - bVar.getPositionInWindowUs());
            for (int i10 = 0; i10 < h1Var.size(); i10++) {
                t.a aVar2 = h1Var.get(i10);
                if (a(aVar2, uidOfPeriod, l0Var.isPlayingAd(), l0Var.getCurrentAdGroupIndex(), l0Var.getCurrentAdIndexInAdGroup(), adGroupIndexAfterPositionUs)) {
                    return aVar2;
                }
            }
            if (h1Var.isEmpty() && aVar != null) {
                if (a(aVar, uidOfPeriod, l0Var.isPlayingAd(), l0Var.getCurrentAdGroupIndex(), l0Var.getCurrentAdIndexInAdGroup(), adGroupIndexAfterPositionUs)) {
                    return aVar;
                }
            }
            return null;
        }

        public static boolean a(t.a aVar, @Nullable Object obj, boolean z10, int i10, int i11, int i12) {
            if (aVar.f70664a.equals(obj)) {
                return (z10 && aVar.f70665b == i10 && aVar.f70666c == i11) || (!z10 && aVar.f70665b == -1 && aVar.f70668e == i12);
            }
            return false;
        }
    }

    public a(io.odeeo.internal.s0.d dVar) {
        this.f71558a = (io.odeeo.internal.s0.d) io.odeeo.internal.s0.a.checkNotNull(dVar);
        this.f71563f = new o<>(g0.getCurrentOrMainLooper(), dVar, new o.b() { // from class: cb.w0
            @Override // io.odeeo.internal.s0.o.b
            public final void invoke(Object obj, io.odeeo.internal.s0.l lVar) {
                io.odeeo.internal.e.a.a((io.odeeo.internal.e.b) obj, lVar);
            }
        });
        y0.b bVar = new y0.b();
        this.f71559b = bVar;
        this.f71560c = new y0.d();
        this.f71561d = new C0953a(bVar);
        this.f71562e = new SparseArray<>();
    }

    public static /* synthetic */ void b(b.a aVar, e eVar, b bVar) {
        bVar.onAudioEnabled(aVar, eVar);
        bVar.onDecoderEnabled(aVar, 1, eVar);
    }

    public static /* synthetic */ void c(b.a aVar, e eVar, b bVar) {
        bVar.onVideoDisabled(aVar, eVar);
        bVar.onDecoderDisabled(aVar, 2, eVar);
    }

    @CallSuper
    public void addListener(b bVar) {
        io.odeeo.internal.s0.a.checkNotNull(bVar);
        this.f71563f.add(bVar);
    }

    public final void notifySeekStarted() {
        if (this.f71566i) {
            return;
        }
        final b.a aVarA = a();
        this.f71566i = true;
        a(aVarA, -1, new o.a() { // from class: cb.a
            @Override // io.odeeo.internal.s0.o.a
            public final void invoke(Object obj) {
                ((io.odeeo.internal.e.b) obj).onSeekStarted(aVarA);
            }
        });
    }

    @Override // io.odeeo.internal.d.l0.e
    public final void onAudioAttributesChanged(final io.odeeo.internal.f.d dVar) {
        final b.a aVarD = d();
        a(aVarD, 1016, new o.a() { // from class: cb.g1
            @Override // io.odeeo.internal.s0.o.a
            public final void invoke(Object obj) {
                ((io.odeeo.internal.e.b) obj).onAudioAttributesChanged(aVarD, dVar);
            }
        });
    }

    @Override // io.odeeo.internal.f.g
    public final void onAudioCodecError(final Exception exc) {
        final b.a aVarD = d();
        a(aVarD, IronSourceError.ERROR_IS_LOAD_DURING_SHOW, new o.a() { // from class: cb.j1
            @Override // io.odeeo.internal.s0.o.a
            public final void invoke(Object obj) {
                ((io.odeeo.internal.e.b) obj).onAudioCodecError(aVarD, exc);
            }
        });
    }

    @Override // io.odeeo.internal.f.g
    public final void onAudioDecoderInitialized(final String str, final long j10, final long j11) {
        final b.a aVarD = d();
        a(aVarD, 1009, new o.a() { // from class: cb.f0
            @Override // io.odeeo.internal.s0.o.a
            public final void invoke(Object obj) {
                io.odeeo.internal.e.a.a(aVarD, str, j11, j10, (io.odeeo.internal.e.b) obj);
            }
        });
    }

    @Override // io.odeeo.internal.f.g
    public final void onAudioDecoderReleased(final String str) {
        final b.a aVarD = d();
        a(aVarD, 1013, new o.a() { // from class: cb.y0
            @Override // io.odeeo.internal.s0.o.a
            public final void invoke(Object obj) {
                ((io.odeeo.internal.e.b) obj).onAudioDecoderReleased(aVarD, str);
            }
        });
    }

    @Override // io.odeeo.internal.f.g
    public final void onAudioDisabled(final e eVar) {
        final b.a aVarC = c();
        a(aVarC, 1014, new o.a() { // from class: cb.q0
            @Override // io.odeeo.internal.s0.o.a
            public final void invoke(Object obj) {
                io.odeeo.internal.e.a.a(aVarC, eVar, (io.odeeo.internal.e.b) obj);
            }
        });
    }

    @Override // io.odeeo.internal.f.g
    public final void onAudioEnabled(final e eVar) {
        final b.a aVarD = d();
        a(aVarD, 1008, new o.a() { // from class: cb.l
            @Override // io.odeeo.internal.s0.o.a
            public final void invoke(Object obj) {
                io.odeeo.internal.e.a.b(aVarD, eVar, (io.odeeo.internal.e.b) obj);
            }
        });
    }

    @Override // io.odeeo.internal.f.g
    @Deprecated
    public /* bridge */ /* synthetic */ void onAudioInputFormatChanged(io.odeeo.internal.d.t tVar) {
        super.onAudioInputFormatChanged(tVar);
    }

    @Override // io.odeeo.internal.f.g
    public final void onAudioPositionAdvancing(final long j10) {
        final b.a aVarD = d();
        a(aVarD, 1011, new o.a() { // from class: cb.i1
            @Override // io.odeeo.internal.s0.o.a
            public final void invoke(Object obj) {
                ((io.odeeo.internal.e.b) obj).onAudioPositionAdvancing(aVarD, j10);
            }
        });
    }

    @Override // io.odeeo.internal.d.l0.e
    public final void onAudioSessionIdChanged(final int i10) {
        final b.a aVarD = d();
        a(aVarD, 1015, new o.a() { // from class: cb.b0
            @Override // io.odeeo.internal.s0.o.a
            public final void invoke(Object obj) {
                ((io.odeeo.internal.e.b) obj).onAudioSessionIdChanged(aVarD, i10);
            }
        });
    }

    @Override // io.odeeo.internal.f.g
    public final void onAudioSinkError(final Exception exc) {
        final b.a aVarD = d();
        a(aVarD, 1018, new o.a() { // from class: cb.u
            @Override // io.odeeo.internal.s0.o.a
            public final void invoke(Object obj) {
                ((io.odeeo.internal.e.b) obj).onAudioSinkError(aVarD, exc);
            }
        });
    }

    @Override // io.odeeo.internal.f.g
    public final void onAudioUnderrun(final int i10, final long j10, final long j11) {
        final b.a aVarD = d();
        a(aVarD, 1012, new o.a() { // from class: cb.p
            @Override // io.odeeo.internal.s0.o.a
            public final void invoke(Object obj) {
                ((io.odeeo.internal.e.b) obj).onAudioUnderrun(aVarD, i10, j10, j11);
            }
        });
    }

    @Override // io.odeeo.internal.d.l0.e, io.odeeo.internal.d.l0.c
    public void onAvailableCommandsChanged(final l0.b bVar) {
        final b.a aVarA = a();
        a(aVarA, 13, new o.a() { // from class: cb.i0
            @Override // io.odeeo.internal.s0.o.a
            public final void invoke(Object obj) {
                ((io.odeeo.internal.e.b) obj).onAvailableCommandsChanged(aVarA, bVar);
            }
        });
    }

    @Override // io.odeeo.internal.r0.d.a
    public final void onBandwidthSample(final int i10, final long j10, final long j11) {
        final b.a aVarB = b();
        a(aVarB, 1006, new o.a() { // from class: cb.x0
            @Override // io.odeeo.internal.s0.o.a
            public final void invoke(Object obj) {
                ((io.odeeo.internal.e.b) obj).onBandwidthEstimate(aVarB, i10, j10, j11);
            }
        });
    }

    @Override // io.odeeo.internal.d.l0.e
    public /* bridge */ /* synthetic */ void onCues(List list) {
        super.onCues(list);
    }

    @Override // io.odeeo.internal.d.l0.e
    public /* bridge */ /* synthetic */ void onDeviceInfoChanged(m mVar) {
        super.onDeviceInfoChanged(mVar);
    }

    @Override // io.odeeo.internal.d.l0.e
    public /* bridge */ /* synthetic */ void onDeviceVolumeChanged(int i10, boolean z10) {
        super.onDeviceVolumeChanged(i10, z10);
    }

    @Override // io.odeeo.internal.c0.u
    public final void onDownstreamFormatChanged(int i10, @Nullable t.a aVar, final q qVar) {
        final b.a aVarA = a(i10, aVar);
        a(aVarA, 1004, new o.a() { // from class: cb.k1
            @Override // io.odeeo.internal.s0.o.a
            public final void invoke(Object obj) {
                ((io.odeeo.internal.e.b) obj).onDownstreamFormatChanged(aVarA, qVar);
            }
        });
    }

    @Override // io.odeeo.internal.h.g
    public final void onDrmKeysLoaded(int i10, @Nullable t.a aVar) {
        final b.a aVarA = a(i10, aVar);
        a(aVarA, IronSourceError.ERROR_RV_LOAD_FAIL_WRONG_AUCTION_ID, new o.a() { // from class: cb.x
            @Override // io.odeeo.internal.s0.o.a
            public final void invoke(Object obj) {
                ((io.odeeo.internal.e.b) obj).onDrmKeysLoaded(aVarA);
            }
        });
    }

    @Override // io.odeeo.internal.h.g
    public final void onDrmKeysRemoved(int i10, @Nullable t.a aVar) {
        final b.a aVarA = a(i10, aVar);
        a(aVarA, IronSourceError.ERROR_RV_LOAD_UNEXPECTED_CALLBACK, new o.a() { // from class: cb.s
            @Override // io.odeeo.internal.s0.o.a
            public final void invoke(Object obj) {
                ((io.odeeo.internal.e.b) obj).onDrmKeysRemoved(aVarA);
            }
        });
    }

    @Override // io.odeeo.internal.h.g
    public final void onDrmKeysRestored(int i10, @Nullable t.a aVar) {
        final b.a aVarA = a(i10, aVar);
        a(aVarA, IronSourceError.ERROR_RV_LOAD_FAIL_DUE_TO_INIT, new o.a() { // from class: cb.k
            @Override // io.odeeo.internal.s0.o.a
            public final void invoke(Object obj) {
                ((io.odeeo.internal.e.b) obj).onDrmKeysRestored(aVarA);
            }
        });
    }

    @Override // io.odeeo.internal.h.g
    @Deprecated
    public /* bridge */ /* synthetic */ void onDrmSessionAcquired(int i10, @Nullable t.a aVar) {
        super.onDrmSessionAcquired(i10, aVar);
    }

    @Override // io.odeeo.internal.h.g
    public final void onDrmSessionManagerError(int i10, @Nullable t.a aVar, final Exception exc) {
        final b.a aVarA = a(i10, aVar);
        a(aVarA, IronSourceError.ERROR_RV_INIT_FAILED_TIMEOUT, new o.a() { // from class: cb.a0
            @Override // io.odeeo.internal.s0.o.a
            public final void invoke(Object obj) {
                ((io.odeeo.internal.e.b) obj).onDrmSessionManagerError(aVarA, exc);
            }
        });
    }

    @Override // io.odeeo.internal.h.g
    public final void onDrmSessionReleased(int i10, @Nullable t.a aVar) {
        final b.a aVarA = a(i10, aVar);
        a(aVarA, IronSourceError.ERROR_IS_LOAD_FAILED_NO_CANDIDATES, new o.a() { // from class: cb.m0
            @Override // io.odeeo.internal.s0.o.a
            public final void invoke(Object obj) {
                ((io.odeeo.internal.e.b) obj).onDrmSessionReleased(aVarA);
            }
        });
    }

    @Override // io.odeeo.internal.t0.l
    public final void onDroppedFrames(final int i10, final long j10) {
        final b.a aVarC = c();
        a(aVarC, 1023, new o.a() { // from class: cb.i
            @Override // io.odeeo.internal.s0.o.a
            public final void invoke(Object obj) {
                ((io.odeeo.internal.e.b) obj).onDroppedVideoFrames(aVarC, i10, j10);
            }
        });
    }

    @Override // io.odeeo.internal.d.l0.e, io.odeeo.internal.d.l0.c
    public /* bridge */ /* synthetic */ void onEvents(l0 l0Var, l0.d dVar) {
        super.onEvents(l0Var, dVar);
    }

    @Override // io.odeeo.internal.d.l0.e, io.odeeo.internal.d.l0.c
    public final void onIsLoadingChanged(final boolean z10) {
        final b.a aVarA = a();
        a(aVarA, 3, new o.a() { // from class: cb.s0
            @Override // io.odeeo.internal.s0.o.a
            public final void invoke(Object obj) {
                io.odeeo.internal.e.a.a(aVarA, z10, (io.odeeo.internal.e.b) obj);
            }
        });
    }

    @Override // io.odeeo.internal.d.l0.e, io.odeeo.internal.d.l0.c
    public void onIsPlayingChanged(final boolean z10) {
        final b.a aVarA = a();
        a(aVarA, 7, new o.a() { // from class: cb.c0
            @Override // io.odeeo.internal.s0.o.a
            public final void invoke(Object obj) {
                ((io.odeeo.internal.e.b) obj).onIsPlayingChanged(aVarA, z10);
            }
        });
    }

    @Override // io.odeeo.internal.c0.u
    public final void onLoadCanceled(int i10, @Nullable t.a aVar, final io.odeeo.internal.c0.n nVar, final q qVar) {
        final b.a aVarA = a(i10, aVar);
        a(aVarA, 1002, new o.a() { // from class: cb.e0
            @Override // io.odeeo.internal.s0.o.a
            public final void invoke(Object obj) {
                ((io.odeeo.internal.e.b) obj).onLoadCanceled(aVarA, nVar, qVar);
            }
        });
    }

    @Override // io.odeeo.internal.c0.u
    public final void onLoadCompleted(int i10, @Nullable t.a aVar, final io.odeeo.internal.c0.n nVar, final q qVar) {
        final b.a aVarA = a(i10, aVar);
        a(aVarA, 1001, new o.a() { // from class: cb.w
            @Override // io.odeeo.internal.s0.o.a
            public final void invoke(Object obj) {
                ((io.odeeo.internal.e.b) obj).onLoadCompleted(aVarA, nVar, qVar);
            }
        });
    }

    @Override // io.odeeo.internal.c0.u
    public final void onLoadError(int i10, @Nullable t.a aVar, final io.odeeo.internal.c0.n nVar, final q qVar, final IOException iOException, final boolean z10) {
        final b.a aVarA = a(i10, aVar);
        a(aVarA, 1003, new o.a() { // from class: cb.p0
            @Override // io.odeeo.internal.s0.o.a
            public final void invoke(Object obj) {
                ((io.odeeo.internal.e.b) obj).onLoadError(aVarA, nVar, qVar, iOException, z10);
            }
        });
    }

    @Override // io.odeeo.internal.c0.u
    public final void onLoadStarted(int i10, @Nullable t.a aVar, final io.odeeo.internal.c0.n nVar, final q qVar) {
        final b.a aVarA = a(i10, aVar);
        a(aVarA, 1000, new o.a() { // from class: cb.v0
            @Override // io.odeeo.internal.s0.o.a
            public final void invoke(Object obj) {
                ((io.odeeo.internal.e.b) obj).onLoadStarted(aVarA, nVar, qVar);
            }
        });
    }

    @Override // io.odeeo.internal.d.l0.e, io.odeeo.internal.d.l0.c
    public void onMaxSeekToPreviousPositionChanged(final long j10) {
        final b.a aVarA = a();
        a(aVarA, 18, new o.a() { // from class: cb.g0
            @Override // io.odeeo.internal.s0.o.a
            public final void invoke(Object obj) {
                ((io.odeeo.internal.e.b) obj).onMaxSeekToPreviousPositionChanged(aVarA, j10);
            }
        });
    }

    @Override // io.odeeo.internal.d.l0.e, io.odeeo.internal.d.l0.c
    public final void onMediaItemTransition(@Nullable final z zVar, final int i10) {
        final b.a aVarA = a();
        a(aVarA, 1, new o.a() { // from class: cb.f1
            @Override // io.odeeo.internal.s0.o.a
            public final void invoke(Object obj) {
                ((io.odeeo.internal.e.b) obj).onMediaItemTransition(aVarA, zVar, i10);
            }
        });
    }

    @Override // io.odeeo.internal.d.l0.e, io.odeeo.internal.d.l0.c
    public void onMediaMetadataChanged(final a0 a0Var) {
        final b.a aVarA = a();
        a(aVarA, 14, new o.a() { // from class: cb.n
            @Override // io.odeeo.internal.s0.o.a
            public final void invoke(Object obj) {
                ((io.odeeo.internal.e.b) obj).onMediaMetadataChanged(aVarA, a0Var);
            }
        });
    }

    @Override // io.odeeo.internal.d.l0.e
    public final void onMetadata(final io.odeeo.internal.u.a aVar) {
        final b.a aVarA = a();
        a(aVarA, 1007, new o.a() { // from class: cb.n0
            @Override // io.odeeo.internal.s0.o.a
            public final void invoke(Object obj) {
                ((io.odeeo.internal.e.b) obj).onMetadata(aVarA, aVar);
            }
        });
    }

    @Override // io.odeeo.internal.d.l0.e, io.odeeo.internal.d.l0.c
    public final void onPlayWhenReadyChanged(final boolean z10, final int i10) {
        final b.a aVarA = a();
        a(aVarA, 5, new o.a() { // from class: cb.r
            @Override // io.odeeo.internal.s0.o.a
            public final void invoke(Object obj) {
                ((io.odeeo.internal.e.b) obj).onPlayWhenReadyChanged(aVarA, z10, i10);
            }
        });
    }

    @Override // io.odeeo.internal.d.l0.e, io.odeeo.internal.d.l0.c
    public final void onPlaybackParametersChanged(final k0 k0Var) {
        final b.a aVarA = a();
        a(aVarA, 12, new o.a() { // from class: cb.h
            @Override // io.odeeo.internal.s0.o.a
            public final void invoke(Object obj) {
                ((io.odeeo.internal.e.b) obj).onPlaybackParametersChanged(aVarA, k0Var);
            }
        });
    }

    @Override // io.odeeo.internal.d.l0.e, io.odeeo.internal.d.l0.c
    public final void onPlaybackStateChanged(final int i10) {
        final b.a aVarA = a();
        a(aVarA, 4, new o.a() { // from class: cb.t0
            @Override // io.odeeo.internal.s0.o.a
            public final void invoke(Object obj) {
                ((io.odeeo.internal.e.b) obj).onPlaybackStateChanged(aVarA, i10);
            }
        });
    }

    @Override // io.odeeo.internal.d.l0.e, io.odeeo.internal.d.l0.c
    public final void onPlaybackSuppressionReasonChanged(final int i10) {
        final b.a aVarA = a();
        a(aVarA, 6, new o.a() { // from class: cb.o0
            @Override // io.odeeo.internal.s0.o.a
            public final void invoke(Object obj) {
                ((io.odeeo.internal.e.b) obj).onPlaybackSuppressionReasonChanged(aVarA, i10);
            }
        });
    }

    @Override // io.odeeo.internal.d.l0.e, io.odeeo.internal.d.l0.c
    public final void onPlayerError(final i0 i0Var) {
        s sVar;
        final b.a aVarA = (!(i0Var instanceof io.odeeo.internal.d.n) || (sVar = ((io.odeeo.internal.d.n) i0Var).f71115i) == null) ? null : a(new t.a(sVar));
        if (aVarA == null) {
            aVarA = a();
        }
        a(aVarA, 10, new o.a() { // from class: cb.l0
            @Override // io.odeeo.internal.s0.o.a
            public final void invoke(Object obj) {
                ((io.odeeo.internal.e.b) obj).onPlayerError(aVarA, i0Var);
            }
        });
    }

    @Override // io.odeeo.internal.d.l0.e, io.odeeo.internal.d.l0.c
    public /* bridge */ /* synthetic */ void onPlayerErrorChanged(@Nullable i0 i0Var) {
        super.onPlayerErrorChanged(i0Var);
    }

    @Override // io.odeeo.internal.d.l0.e, io.odeeo.internal.d.l0.c
    public final void onPlayerStateChanged(final boolean z10, final int i10) {
        final b.a aVarA = a();
        a(aVarA, -1, new o.a() { // from class: cb.j0
            @Override // io.odeeo.internal.s0.o.a
            public final void invoke(Object obj) {
                ((io.odeeo.internal.e.b) obj).onPlayerStateChanged(aVarA, z10, i10);
            }
        });
    }

    @Override // io.odeeo.internal.d.l0.e, io.odeeo.internal.d.l0.c
    public void onPlaylistMetadataChanged(final a0 a0Var) {
        final b.a aVarA = a();
        a(aVarA, 15, new o.a() { // from class: cb.z0
            @Override // io.odeeo.internal.s0.o.a
            public final void invoke(Object obj) {
                ((io.odeeo.internal.e.b) obj).onPlaylistMetadataChanged(aVarA, a0Var);
            }
        });
    }

    @Override // io.odeeo.internal.d.l0.e, io.odeeo.internal.d.l0.c
    public final void onPositionDiscontinuity(final l0.f fVar, final l0.f fVar2, final int i10) {
        if (i10 == 1) {
            this.f71566i = false;
        }
        this.f71561d.onPositionDiscontinuity((l0) io.odeeo.internal.s0.a.checkNotNull(this.f71564g));
        final b.a aVarA = a();
        a(aVarA, 11, new o.a() { // from class: cb.l1
            @Override // io.odeeo.internal.s0.o.a
            public final void invoke(Object obj) {
                io.odeeo.internal.e.a.a(aVarA, i10, fVar, fVar2, (io.odeeo.internal.e.b) obj);
            }
        });
    }

    @Override // io.odeeo.internal.d.l0.e
    public /* bridge */ /* synthetic */ void onRenderedFirstFrame() {
        super.onRenderedFirstFrame();
    }

    @Override // io.odeeo.internal.d.l0.e, io.odeeo.internal.d.l0.c
    public final void onRepeatModeChanged(final int i10) {
        final b.a aVarA = a();
        a(aVarA, 8, new o.a() { // from class: cb.d0
            @Override // io.odeeo.internal.s0.o.a
            public final void invoke(Object obj) {
                ((io.odeeo.internal.e.b) obj).onRepeatModeChanged(aVarA, i10);
            }
        });
    }

    @Override // io.odeeo.internal.d.l0.e, io.odeeo.internal.d.l0.c
    public void onSeekBackIncrementChanged(final long j10) {
        final b.a aVarA = a();
        a(aVarA, 16, new o.a() { // from class: cb.v
            @Override // io.odeeo.internal.s0.o.a
            public final void invoke(Object obj) {
                ((io.odeeo.internal.e.b) obj).onSeekBackIncrementChanged(aVarA, j10);
            }
        });
    }

    @Override // io.odeeo.internal.d.l0.e, io.odeeo.internal.d.l0.c
    public void onSeekForwardIncrementChanged(final long j10) {
        final b.a aVarA = a();
        a(aVarA, 17, new o.a() { // from class: cb.f
            @Override // io.odeeo.internal.s0.o.a
            public final void invoke(Object obj) {
                ((io.odeeo.internal.e.b) obj).onSeekForwardIncrementChanged(aVarA, j10);
            }
        });
    }

    @Override // io.odeeo.internal.d.l0.e, io.odeeo.internal.d.l0.c
    public final void onSeekProcessed() {
        final b.a aVarA = a();
        a(aVarA, -1, new o.a() { // from class: cb.y
            @Override // io.odeeo.internal.s0.o.a
            public final void invoke(Object obj) {
                ((io.odeeo.internal.e.b) obj).onSeekProcessed(aVarA);
            }
        });
    }

    @Override // io.odeeo.internal.d.l0.e, io.odeeo.internal.d.l0.c
    public final void onShuffleModeEnabledChanged(final boolean z10) {
        final b.a aVarA = a();
        a(aVarA, 9, new o.a() { // from class: cb.z
            @Override // io.odeeo.internal.s0.o.a
            public final void invoke(Object obj) {
                ((io.odeeo.internal.e.b) obj).onShuffleModeChanged(aVarA, z10);
            }
        });
    }

    @Override // io.odeeo.internal.d.l0.e, io.odeeo.internal.f.g
    public final void onSkipSilenceEnabledChanged(final boolean z10) {
        final b.a aVarD = d();
        a(aVarD, 1017, new o.a() { // from class: cb.c
            @Override // io.odeeo.internal.s0.o.a
            public final void invoke(Object obj) {
                ((io.odeeo.internal.e.b) obj).onSkipSilenceEnabledChanged(aVarD, z10);
            }
        });
    }

    @Override // io.odeeo.internal.d.l0.e
    public void onSurfaceSizeChanged(final int i10, final int i11) {
        final b.a aVarD = d();
        a(aVarD, 1029, new o.a() { // from class: cb.r0
            @Override // io.odeeo.internal.s0.o.a
            public final void invoke(Object obj) {
                ((io.odeeo.internal.e.b) obj).onSurfaceSizeChanged(aVarD, i10, i11);
            }
        });
    }

    @Override // io.odeeo.internal.d.l0.e, io.odeeo.internal.d.l0.c
    public final void onTimelineChanged(y0 y0Var, final int i10) {
        this.f71561d.onTimelineChanged((l0) io.odeeo.internal.s0.a.checkNotNull(this.f71564g));
        final b.a aVarA = a();
        a(aVarA, 0, new o.a() { // from class: cb.e
            @Override // io.odeeo.internal.s0.o.a
            public final void invoke(Object obj) {
                ((io.odeeo.internal.e.b) obj).onTimelineChanged(aVarA, i10);
            }
        });
    }

    @Override // io.odeeo.internal.d.l0.e, io.odeeo.internal.d.l0.c
    public final void onTracksChanged(final io.odeeo.internal.c0.l0 l0Var, final h hVar) {
        final b.a aVarA = a();
        a(aVarA, 2, new o.a() { // from class: cb.k0
            @Override // io.odeeo.internal.s0.o.a
            public final void invoke(Object obj) {
                ((io.odeeo.internal.e.b) obj).onTracksChanged(aVarA, l0Var, hVar);
            }
        });
    }

    @Override // io.odeeo.internal.d.l0.e, io.odeeo.internal.d.l0.c
    public void onTracksInfoChanged(final z0 z0Var) {
        final b.a aVarA = a();
        a(aVarA, 2, new o.a() { // from class: cb.m1
            @Override // io.odeeo.internal.s0.o.a
            public final void invoke(Object obj) {
                ((io.odeeo.internal.e.b) obj).onTracksInfoChanged(aVarA, z0Var);
            }
        });
    }

    @Override // io.odeeo.internal.c0.u
    public final void onUpstreamDiscarded(int i10, @Nullable t.a aVar, final q qVar) {
        final b.a aVarA = a(i10, aVar);
        a(aVarA, 1005, new o.a() { // from class: cb.a1
            @Override // io.odeeo.internal.s0.o.a
            public final void invoke(Object obj) {
                ((io.odeeo.internal.e.b) obj).onUpstreamDiscarded(aVarA, qVar);
            }
        });
    }

    @Override // io.odeeo.internal.t0.l
    public final void onVideoCodecError(final Exception exc) {
        final b.a aVarD = d();
        a(aVarD, IronSourceError.ERROR_RV_SHOW_EXCEPTION, new o.a() { // from class: cb.g
            @Override // io.odeeo.internal.s0.o.a
            public final void invoke(Object obj) {
                ((io.odeeo.internal.e.b) obj).onVideoCodecError(aVarD, exc);
            }
        });
    }

    @Override // io.odeeo.internal.t0.l
    public final void onVideoDecoderInitialized(final String str, final long j10, final long j11) {
        final b.a aVarD = d();
        a(aVarD, 1021, new o.a() { // from class: cb.d1
            @Override // io.odeeo.internal.s0.o.a
            public final void invoke(Object obj) {
                io.odeeo.internal.e.a.b(aVarD, str, j11, j10, (io.odeeo.internal.e.b) obj);
            }
        });
    }

    @Override // io.odeeo.internal.t0.l
    public final void onVideoDecoderReleased(final String str) {
        final b.a aVarD = d();
        a(aVarD, 1024, new o.a() { // from class: cb.q
            @Override // io.odeeo.internal.s0.o.a
            public final void invoke(Object obj) {
                ((io.odeeo.internal.e.b) obj).onVideoDecoderReleased(aVarD, str);
            }
        });
    }

    @Override // io.odeeo.internal.t0.l
    public final void onVideoDisabled(final e eVar) {
        final b.a aVarC = c();
        a(aVarC, 1025, new o.a() { // from class: cb.e1
            @Override // io.odeeo.internal.s0.o.a
            public final void invoke(Object obj) {
                io.odeeo.internal.e.a.c(aVarC, eVar, (io.odeeo.internal.e.b) obj);
            }
        });
    }

    @Override // io.odeeo.internal.t0.l
    public final void onVideoEnabled(final e eVar) {
        final b.a aVarD = d();
        a(aVarD, 1020, new o.a() { // from class: cb.h0
            @Override // io.odeeo.internal.s0.o.a
            public final void invoke(Object obj) {
                io.odeeo.internal.e.a.d(aVarD, eVar, (io.odeeo.internal.e.b) obj);
            }
        });
    }

    @Override // io.odeeo.internal.t0.l
    public final void onVideoFrameProcessingOffset(final long j10, final int i10) {
        final b.a aVarC = c();
        a(aVarC, 1026, new o.a() { // from class: cb.o
            @Override // io.odeeo.internal.s0.o.a
            public final void invoke(Object obj) {
                ((io.odeeo.internal.e.b) obj).onVideoFrameProcessingOffset(aVarC, j10, i10);
            }
        });
    }

    @Override // io.odeeo.internal.t0.l
    @Deprecated
    public /* bridge */ /* synthetic */ void onVideoInputFormatChanged(io.odeeo.internal.d.t tVar) {
        super.onVideoInputFormatChanged(tVar);
    }

    @Override // io.odeeo.internal.d.l0.e, io.odeeo.internal.t0.l
    public final void onVideoSizeChanged(final io.odeeo.internal.t0.m mVar) {
        final b.a aVarD = d();
        a(aVarD, 1028, new o.a() { // from class: cb.h1
            @Override // io.odeeo.internal.s0.o.a
            public final void invoke(Object obj) {
                io.odeeo.internal.e.a.a(aVarD, mVar, (io.odeeo.internal.e.b) obj);
            }
        });
    }

    @Override // io.odeeo.internal.d.l0.e
    public final void onVolumeChanged(final float f10) {
        final b.a aVarD = d();
        a(aVarD, 1019, new o.a() { // from class: cb.u0
            @Override // io.odeeo.internal.s0.o.a
            public final void invoke(Object obj) {
                ((io.odeeo.internal.e.b) obj).onVolumeChanged(aVarD, f10);
            }
        });
    }

    @CallSuper
    public void release() {
        ((n) io.odeeo.internal.s0.a.checkStateNotNull(this.f71565h)).post(new Runnable() { // from class: cb.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f5124a.e();
            }
        });
    }

    @CallSuper
    public void removeListener(b bVar) {
        this.f71563f.remove(bVar);
    }

    @CallSuper
    public void setPlayer(final l0 l0Var, Looper looper) {
        io.odeeo.internal.s0.a.checkState(this.f71564g == null || this.f71561d.f71568b.isEmpty());
        this.f71564g = (l0) io.odeeo.internal.s0.a.checkNotNull(l0Var);
        this.f71565h = this.f71558a.createHandler(looper, null);
        this.f71563f = this.f71563f.copy(looper, new o.b() { // from class: cb.m
            @Override // io.odeeo.internal.s0.o.b
            public final void invoke(Object obj, io.odeeo.internal.s0.l lVar) {
                this.f5202a.a(l0Var, (io.odeeo.internal.e.b) obj, lVar);
            }
        });
    }

    public final void updateMediaPeriodQueueInfo(List<t.a> list, @Nullable t.a aVar) {
        this.f71561d.onQueueUpdated(list, aVar, (l0) io.odeeo.internal.s0.a.checkNotNull(this.f71564g));
    }

    public static /* synthetic */ void a(b bVar, io.odeeo.internal.s0.l lVar) {
    }

    public static /* synthetic */ void d(b.a aVar, e eVar, b bVar) {
        bVar.onVideoEnabled(aVar, eVar);
        bVar.onDecoderEnabled(aVar, 2, eVar);
    }

    @Override // io.odeeo.internal.f.g
    public final void onAudioInputFormatChanged(final io.odeeo.internal.d.t tVar, @Nullable final i iVar) {
        final b.a aVarD = d();
        a(aVarD, 1010, new o.a() { // from class: cb.j
            @Override // io.odeeo.internal.s0.o.a
            public final void invoke(Object obj) {
                io.odeeo.internal.e.a.a(aVarD, tVar, iVar, (io.odeeo.internal.e.b) obj);
            }
        });
    }

    @Override // io.odeeo.internal.h.g
    public final void onDrmSessionAcquired(int i10, @Nullable t.a aVar, final int i11) {
        final b.a aVarA = a(i10, aVar);
        a(aVarA, 1030, new o.a() { // from class: cb.b1
            @Override // io.odeeo.internal.s0.o.a
            public final void invoke(Object obj) {
                io.odeeo.internal.e.a.b(aVarA, i11, (io.odeeo.internal.e.b) obj);
            }
        });
    }

    @Override // io.odeeo.internal.t0.l
    public final void onRenderedFirstFrame(final Object obj, final long j10) {
        final b.a aVarD = d();
        a(aVarD, 1027, new o.a() { // from class: cb.d
            @Override // io.odeeo.internal.s0.o.a
            public final void invoke(Object obj2) {
                ((io.odeeo.internal.e.b) obj2).onRenderedFirstFrame(aVarD, obj, j10);
            }
        });
    }

    @Override // io.odeeo.internal.t0.l
    public final void onVideoInputFormatChanged(final io.odeeo.internal.d.t tVar, @Nullable final i iVar) {
        final b.a aVarD = d();
        a(aVarD, 1022, new o.a() { // from class: cb.c1
            @Override // io.odeeo.internal.s0.o.a
            public final void invoke(Object obj) {
                io.odeeo.internal.e.a.b(aVarD, tVar, iVar, (io.odeeo.internal.e.b) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(l0 l0Var, b bVar, io.odeeo.internal.s0.l lVar) {
        bVar.onEvents(l0Var, new b.C0954b(lVar, this.f71562e));
    }

    public final void e() {
        final b.a aVarA = a();
        a(aVarA, IronSourceError.ERROR_IS_SHOW_CALLED_DURING_SHOW, new o.a() { // from class: cb.t
            @Override // io.odeeo.internal.s0.o.a
            public final void invoke(Object obj) {
                ((io.odeeo.internal.e.b) obj).onPlayerReleased(aVarA);
            }
        });
        this.f71563f.release();
    }

    public static /* synthetic */ void b(b.a aVar, String str, long j10, long j11, b bVar) {
        bVar.onVideoDecoderInitialized(aVar, str, j10);
        bVar.onVideoDecoderInitialized(aVar, str, j11, j10);
        bVar.onDecoderInitialized(aVar, 2, str, j10);
    }

    public static /* synthetic */ void a(b.a aVar, String str, long j10, long j11, b bVar) {
        bVar.onAudioDecoderInitialized(aVar, str, j10);
        bVar.onAudioDecoderInitialized(aVar, str, j11, j10);
        bVar.onDecoderInitialized(aVar, 1, str, j10);
    }

    public static /* synthetic */ void b(b.a aVar, io.odeeo.internal.d.t tVar, i iVar, b bVar) {
        bVar.onVideoInputFormatChanged(aVar, tVar);
        bVar.onVideoInputFormatChanged(aVar, tVar, iVar);
        bVar.onDecoderInputFormatChanged(aVar, 2, tVar);
    }

    public static /* synthetic */ void a(b.a aVar, io.odeeo.internal.d.t tVar, i iVar, b bVar) {
        bVar.onAudioInputFormatChanged(aVar, tVar);
        bVar.onAudioInputFormatChanged(aVar, tVar, iVar);
        bVar.onDecoderInputFormatChanged(aVar, 1, tVar);
    }

    public final b.a d() {
        return a(this.f71561d.getReadingMediaPeriod());
    }

    public final b.a c() {
        return a(this.f71561d.getPlayingMediaPeriod());
    }

    public static /* synthetic */ void a(b.a aVar, e eVar, b bVar) {
        bVar.onAudioDisabled(aVar, eVar);
        bVar.onDecoderDisabled(aVar, 1, eVar);
    }

    public static /* synthetic */ void b(b.a aVar, int i10, b bVar) {
        bVar.onDrmSessionAcquired(aVar);
        bVar.onDrmSessionAcquired(aVar, i10);
    }

    public static /* synthetic */ void a(b.a aVar, io.odeeo.internal.t0.m mVar, b bVar) {
        bVar.onVideoSizeChanged(aVar, mVar);
        bVar.onVideoSizeChanged(aVar, mVar.f75234a, mVar.f75235b, mVar.f75236c, mVar.f75237d);
    }

    public final b.a b() {
        return a(this.f71561d.getLoadingMediaPeriod());
    }

    public static /* synthetic */ void a(b.a aVar, boolean z10, b bVar) {
        bVar.onLoadingChanged(aVar, z10);
        bVar.onIsLoadingChanged(aVar, z10);
    }

    public static /* synthetic */ void a(b.a aVar, int i10, l0.f fVar, l0.f fVar2, b bVar) {
        bVar.onPositionDiscontinuity(aVar, i10);
        bVar.onPositionDiscontinuity(aVar, fVar, fVar2, i10);
    }

    public final void a(b.a aVar, int i10, o.a<b> aVar2) {
        this.f71562e.put(i10, aVar);
        this.f71563f.sendEvent(i10, aVar2);
    }

    public final b.a a() {
        return a(this.f71561d.getCurrentPlayerMediaPeriod());
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.odeeo.internal.e.b.a a(io.odeeo.internal.d.y0 r18, int r19, @androidx.annotation.Nullable io.odeeo.internal.c0.t.a r20) {
        /*
            r17 = this;
            r0 = r17
            r4 = r18
            r5 = r19
            boolean r1 = r18.isEmpty()
            if (r1 == 0) goto Lf
            r1 = 0
            r6 = r1
            goto L11
        Lf:
            r6 = r20
        L11:
            io.odeeo.internal.s0.d r1 = r0.f71558a
            long r2 = r1.elapsedRealtime()
            io.odeeo.internal.d.l0 r1 = r0.f71564g
            io.odeeo.internal.d.y0 r1 = r1.getCurrentTimeline()
            boolean r1 = r4.equals(r1)
            if (r1 == 0) goto L2d
            io.odeeo.internal.d.l0 r1 = r0.f71564g
            int r1 = r1.getCurrentMediaItemIndex()
            if (r5 != r1) goto L2d
            r1 = 1
            goto L2e
        L2d:
            r1 = 0
        L2e:
            if (r6 == 0) goto L53
            boolean r7 = r6.isAd()
            if (r7 == 0) goto L53
            if (r1 == 0) goto L62
            io.odeeo.internal.d.l0 r1 = r0.f71564g
            int r1 = r1.getCurrentAdGroupIndex()
            int r7 = r6.f70665b
            if (r1 != r7) goto L62
            io.odeeo.internal.d.l0 r1 = r0.f71564g
            int r1 = r1.getCurrentAdIndexInAdGroup()
            int r7 = r6.f70666c
            if (r1 != r7) goto L62
            io.odeeo.internal.d.l0 r1 = r0.f71564g
            long r7 = r1.getCurrentPosition()
            goto L6f
        L53:
            if (r1 == 0) goto L5c
            io.odeeo.internal.d.l0 r1 = r0.f71564g
            long r7 = r1.getContentPosition()
            goto L6f
        L5c:
            boolean r1 = r18.isEmpty()
            if (r1 == 0) goto L65
        L62:
            r7 = 0
            goto L6f
        L65:
            io.odeeo.internal.d.y0$d r1 = r0.f71560c
            io.odeeo.internal.d.y0$d r1 = r4.getWindow(r5, r1)
            long r7 = r1.getDefaultPositionMs()
        L6f:
            io.odeeo.internal.e.a$a r1 = r0.f71561d
            io.odeeo.internal.c0.t$a r11 = r1.getCurrentPlayerMediaPeriod()
            io.odeeo.internal.e.b$a r16 = new io.odeeo.internal.e.b$a
            io.odeeo.internal.d.l0 r1 = r0.f71564g
            io.odeeo.internal.d.y0 r9 = r1.getCurrentTimeline()
            io.odeeo.internal.d.l0 r1 = r0.f71564g
            int r10 = r1.getCurrentMediaItemIndex()
            io.odeeo.internal.d.l0 r1 = r0.f71564g
            long r12 = r1.getCurrentPosition()
            io.odeeo.internal.d.l0 r1 = r0.f71564g
            long r14 = r1.getTotalBufferedDuration()
            r1 = r16
            r4 = r18
            r5 = r19
            r1.<init>(r2, r4, r5, r6, r7, r9, r10, r11, r12, r14)
            return r16
        */
        throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.e.a.a(io.odeeo.internal.d.y0, int, io.odeeo.internal.c0.t$a):io.odeeo.internal.e.b$a");
    }

    public final b.a a(@Nullable t.a aVar) {
        io.odeeo.internal.s0.a.checkNotNull(this.f71564g);
        y0 mediaPeriodIdTimeline = aVar == null ? null : this.f71561d.getMediaPeriodIdTimeline(aVar);
        if (aVar != null && mediaPeriodIdTimeline != null) {
            return a(mediaPeriodIdTimeline, mediaPeriodIdTimeline.getPeriodByUid(aVar.f70664a, this.f71559b).f71354c, aVar);
        }
        int currentMediaItemIndex = this.f71564g.getCurrentMediaItemIndex();
        y0 currentTimeline = this.f71564g.getCurrentTimeline();
        if (currentMediaItemIndex >= currentTimeline.getWindowCount()) {
            currentTimeline = y0.f71349a;
        }
        return a(currentTimeline, currentMediaItemIndex, (t.a) null);
    }

    public final b.a a(int i10, @Nullable t.a aVar) {
        io.odeeo.internal.s0.a.checkNotNull(this.f71564g);
        if (aVar != null) {
            if (this.f71561d.getMediaPeriodIdTimeline(aVar) != null) {
                return a(aVar);
            }
            return a(y0.f71349a, i10, aVar);
        }
        y0 currentTimeline = this.f71564g.getCurrentTimeline();
        if (i10 >= currentTimeline.getWindowCount()) {
            currentTimeline = y0.f71349a;
        }
        return a(currentTimeline, i10, (t.a) null);
    }
}
