package com.google.android.exoplayer2.analytics;

import android.os.Looper;
import android.util.SparseArray;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.a3;
import com.google.android.exoplayer2.analytics.a;
import com.google.android.exoplayer2.audio.AudioAttributes;
import com.google.android.exoplayer2.m;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.n2;
import com.google.android.exoplayer2.s3;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.source.t;
import com.google.android.exoplayer2.source.v;
import com.google.android.exoplayer2.source.w;
import com.google.android.exoplayer2.trackselection.TrackSelectionParameters;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.util.h;
import com.google.android.exoplayer2.util.i;
import com.google.android.exoplayer2.util.l;
import com.google.android.exoplayer2.video.r;
import com.google.android.exoplayer2.x3;
import com.google.android.exoplayer2.z2;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Iterables;
import java.io.IOException;
import java.util.Collection;
import java.util.List;
import k2.e;
import k2.g;
import z2.f;

/* JADX INFO: loaded from: classes5.dex */
public class b implements i2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.b f21371a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s3.b f21372b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final s3.d f21373c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a f21374e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final SparseArray f21375f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private l f21376g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private a3 f21377h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private i f21378i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f21379j;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final s3.b f21380a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ImmutableList f21381b = ImmutableList.of();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private ImmutableMap f21382c = ImmutableMap.of();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private w.b f21383d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private w.b f21384e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private w.b f21385f;

        public a(s3.b bVar) {
            this.f21380a = bVar;
        }

        private void b(ImmutableMap.b bVar, w.b bVar2, s3 s3Var) {
            if (bVar2 == null) {
                return;
            }
            if (s3Var.getIndexOfPeriod(bVar2.f23924a) != -1) {
                bVar.put(bVar2, s3Var);
                return;
            }
            s3 s3Var2 = (s3) this.f21382c.get(bVar2);
            if (s3Var2 != null) {
                bVar.put(bVar2, s3Var2);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        private static w.b c(a3 a3Var, ImmutableList immutableList, w.b bVar, s3.b bVar2) {
            s3 currentTimeline = a3Var.getCurrentTimeline();
            int currentPeriodIndex = a3Var.getCurrentPeriodIndex();
            Object uidOfPeriod = currentTimeline.isEmpty() ? null : currentTimeline.getUidOfPeriod(currentPeriodIndex);
            int adGroupIndexAfterPositionUs = (a3Var.isPlayingAd() || currentTimeline.isEmpty()) ? -1 : currentTimeline.getPeriod(currentPeriodIndex, bVar2).getAdGroupIndexAfterPositionUs(Util.msToUs(a3Var.getCurrentPosition()) - bVar2.getPositionInWindowUs());
            for (int i10 = 0; i10 < immutableList.size(); i10++) {
                w.b bVar3 = (w.b) immutableList.get(i10);
                if (d(bVar3, uidOfPeriod, a3Var.isPlayingAd(), a3Var.getCurrentAdGroupIndex(), a3Var.getCurrentAdIndexInAdGroup(), adGroupIndexAfterPositionUs)) {
                    return bVar3;
                }
            }
            if (immutableList.isEmpty() && bVar != null) {
                if (d(bVar, uidOfPeriod, a3Var.isPlayingAd(), a3Var.getCurrentAdGroupIndex(), a3Var.getCurrentAdIndexInAdGroup(), adGroupIndexAfterPositionUs)) {
                    return bVar;
                }
            }
            return null;
        }

        private static boolean d(w.b bVar, Object obj, boolean z10, int i10, int i11, int i12) {
            if (bVar.f23924a.equals(obj)) {
                return (z10 && bVar.f23925b == i10 && bVar.f23926c == i11) || (!z10 && bVar.f23925b == -1 && bVar.f23928e == i12);
            }
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        private void e(s3 s3Var) {
            ImmutableMap.b bVarBuilder = ImmutableMap.builder();
            if (this.f21381b.isEmpty()) {
                b(bVarBuilder, this.f21384e, s3Var);
                if (!Objects.equal(this.f21385f, this.f21384e)) {
                    b(bVarBuilder, this.f21385f, s3Var);
                }
                if (!Objects.equal(this.f21383d, this.f21384e) && !Objects.equal(this.f21383d, this.f21385f)) {
                    b(bVarBuilder, this.f21383d, s3Var);
                }
            } else {
                for (int i10 = 0; i10 < this.f21381b.size(); i10++) {
                    b(bVarBuilder, (w.b) this.f21381b.get(i10), s3Var);
                }
                if (!this.f21381b.contains(this.f21383d)) {
                    b(bVarBuilder, this.f21383d, s3Var);
                }
            }
            this.f21382c = bVarBuilder.buildOrThrow();
        }

        @Nullable
        public w.b getCurrentPlayerMediaPeriod() {
            return this.f21383d;
        }

        @Nullable
        public w.b getLoadingMediaPeriod() {
            if (this.f21381b.isEmpty()) {
                return null;
            }
            return (w.b) Iterables.getLast(this.f21381b);
        }

        @Nullable
        public s3 getMediaPeriodIdTimeline(w.b bVar) {
            return (s3) this.f21382c.get(bVar);
        }

        @Nullable
        public w.b getPlayingMediaPeriod() {
            return this.f21384e;
        }

        @Nullable
        public w.b getReadingMediaPeriod() {
            return this.f21385f;
        }

        public void onPositionDiscontinuity(a3 a3Var) {
            this.f21383d = c(a3Var, this.f21381b, this.f21384e, this.f21380a);
        }

        public void onQueueUpdated(List<w.b> list, @Nullable w.b bVar, a3 a3Var) {
            this.f21381b = ImmutableList.copyOf((Collection) list);
            if (!list.isEmpty()) {
                this.f21384e = list.get(0);
                this.f21385f = (w.b) Assertions.checkNotNull(bVar);
            }
            if (this.f21383d == null) {
                this.f21383d = c(a3Var, this.f21381b, this.f21384e, this.f21380a);
            }
            e(a3Var.getCurrentTimeline());
        }

        public void onTimelineChanged(a3 a3Var) {
            this.f21383d = c(a3Var, this.f21381b, this.f21384e, this.f21380a);
            e(a3Var.getCurrentTimeline());
        }
    }

    public b(com.google.android.exoplayer2.util.b bVar) {
        this.f21371a = (com.google.android.exoplayer2.util.b) Assertions.checkNotNull(bVar);
        this.f21376g = new l(Util.getCurrentOrMainLooper(), bVar, new l.b() { // from class: i2.l0
            @Override // com.google.android.exoplayer2.util.l.b
            public final void invoke(Object obj, com.google.android.exoplayer2.util.h hVar) {
                com.google.android.exoplayer2.analytics.b.A0((com.google.android.exoplayer2.analytics.a) obj, hVar);
            }
        });
        s3.b bVar2 = new s3.b();
        this.f21372b = bVar2;
        this.f21373c = new s3.d();
        this.f21374e = new a(bVar2);
        this.f21375f = new SparseArray();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void A0(com.google.android.exoplayer2.analytics.a aVar, h hVar) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void E0(a.C0302a c0302a, String str, long j10, long j11, com.google.android.exoplayer2.analytics.a aVar) {
        aVar.onAudioDecoderInitialized(c0302a, str, j10);
        aVar.onAudioDecoderInitialized(c0302a, str, j11, j10);
        aVar.onDecoderInitialized(c0302a, 1, str, j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void G0(a.C0302a c0302a, e eVar, com.google.android.exoplayer2.analytics.a aVar) {
        aVar.onAudioDisabled(c0302a, eVar);
        aVar.onDecoderDisabled(c0302a, 1, eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void H0(a.C0302a c0302a, e eVar, com.google.android.exoplayer2.analytics.a aVar) {
        aVar.onAudioEnabled(c0302a, eVar);
        aVar.onDecoderEnabled(c0302a, 1, eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void H1(a.C0302a c0302a, String str, long j10, long j11, com.google.android.exoplayer2.analytics.a aVar) {
        aVar.onVideoDecoderInitialized(c0302a, str, j10);
        aVar.onVideoDecoderInitialized(c0302a, str, j11, j10);
        aVar.onDecoderInitialized(c0302a, 2, str, j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void I0(a.C0302a c0302a, Format format, g gVar, com.google.android.exoplayer2.analytics.a aVar) {
        aVar.onAudioInputFormatChanged(c0302a, format);
        aVar.onAudioInputFormatChanged(c0302a, format, gVar);
        aVar.onDecoderInputFormatChanged(c0302a, 1, format);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void J1(a.C0302a c0302a, e eVar, com.google.android.exoplayer2.analytics.a aVar) {
        aVar.onVideoDisabled(c0302a, eVar);
        aVar.onDecoderDisabled(c0302a, 2, eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void K1(a.C0302a c0302a, e eVar, com.google.android.exoplayer2.analytics.a aVar) {
        aVar.onVideoEnabled(c0302a, eVar);
        aVar.onDecoderEnabled(c0302a, 2, eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void M1(a.C0302a c0302a, Format format, g gVar, com.google.android.exoplayer2.analytics.a aVar) {
        aVar.onVideoInputFormatChanged(c0302a, format);
        aVar.onVideoInputFormatChanged(c0302a, format, gVar);
        aVar.onDecoderInputFormatChanged(c0302a, 2, format);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void N1(a.C0302a c0302a, r rVar, com.google.android.exoplayer2.analytics.a aVar) {
        aVar.onVideoSizeChanged(c0302a, rVar);
        aVar.onVideoSizeChanged(c0302a, rVar.f25533a, rVar.f25534b, rVar.f25535c, rVar.f25536e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q1(a3 a3Var, com.google.android.exoplayer2.analytics.a aVar, h hVar) {
        aVar.onEvents(a3Var, new a.b(hVar, this.f21375f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R1() {
        final a.C0302a c0302aS0 = s0();
        S1(c0302aS0, 1028, new l.a() { // from class: i2.o1
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                ((com.google.android.exoplayer2.analytics.a) obj).onPlayerReleased(c0302aS0);
            }
        });
        this.f21376g.release();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void X0(a.C0302a c0302a, int i10, com.google.android.exoplayer2.analytics.a aVar) {
        aVar.onDrmSessionAcquired(c0302a);
        aVar.onDrmSessionAcquired(c0302a, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b1(a.C0302a c0302a, boolean z10, com.google.android.exoplayer2.analytics.a aVar) {
        aVar.onLoadingChanged(c0302a, z10);
        aVar.onIsLoadingChanged(c0302a, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void t1(a.C0302a c0302a, int i10, a3.e eVar, a3.e eVar2, com.google.android.exoplayer2.analytics.a aVar) {
        aVar.onPositionDiscontinuity(c0302a, i10);
        aVar.onPositionDiscontinuity(c0302a, eVar, eVar2, i10);
    }

    private a.C0302a u0(w.b bVar) {
        Assertions.checkNotNull(this.f21377h);
        s3 mediaPeriodIdTimeline = bVar == null ? null : this.f21374e.getMediaPeriodIdTimeline(bVar);
        if (bVar != null && mediaPeriodIdTimeline != null) {
            return t0(mediaPeriodIdTimeline, mediaPeriodIdTimeline.getPeriodByUid(bVar.f23924a, this.f21372b).f23549c, bVar);
        }
        int currentMediaItemIndex = this.f21377h.getCurrentMediaItemIndex();
        s3 currentTimeline = this.f21377h.getCurrentTimeline();
        if (currentMediaItemIndex >= currentTimeline.getWindowCount()) {
            currentTimeline = s3.f23544a;
        }
        return t0(currentTimeline, currentMediaItemIndex, null);
    }

    private a.C0302a v0() {
        return u0(this.f21374e.getLoadingMediaPeriod());
    }

    private a.C0302a w0(int i10, w.b bVar) {
        Assertions.checkNotNull(this.f21377h);
        if (bVar != null) {
            return this.f21374e.getMediaPeriodIdTimeline(bVar) != null ? u0(bVar) : t0(s3.f23544a, i10, bVar);
        }
        s3 currentTimeline = this.f21377h.getCurrentTimeline();
        if (i10 >= currentTimeline.getWindowCount()) {
            currentTimeline = s3.f23544a;
        }
        return t0(currentTimeline, i10, null);
    }

    private a.C0302a x0() {
        return u0(this.f21374e.getPlayingMediaPeriod());
    }

    private a.C0302a y0() {
        return u0(this.f21374e.getReadingMediaPeriod());
    }

    private a.C0302a z0(PlaybackException playbackException) {
        v vVar;
        return (!(playbackException instanceof ExoPlaybackException) || (vVar = ((ExoPlaybackException) playbackException).mediaPeriodId) == null) ? s0() : u0(new w.b(vVar));
    }

    protected final void S1(a.C0302a c0302a, int i10, l.a aVar) {
        this.f21375f.put(i10, c0302a);
        this.f21376g.sendEvent(i10, aVar);
    }

    @Override // i2.a
    @CallSuper
    public void addListener(com.google.android.exoplayer2.analytics.a aVar) {
        Assertions.checkNotNull(aVar);
        this.f21376g.add(aVar);
    }

    @Override // i2.a
    public final void notifySeekStarted() {
        if (this.f21379j) {
            return;
        }
        final a.C0302a c0302aS0 = s0();
        this.f21379j = true;
        S1(c0302aS0, -1, new l.a() { // from class: i2.s
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                ((com.google.android.exoplayer2.analytics.a) obj).onSeekStarted(c0302aS0);
            }
        });
    }

    @Override // i2.a, com.google.android.exoplayer2.a3.d
    public final void onAudioAttributesChanged(final AudioAttributes audioAttributes) {
        final a.C0302a c0302aY0 = y0();
        S1(c0302aY0, 20, new l.a() { // from class: i2.g
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                ((com.google.android.exoplayer2.analytics.a) obj).onAudioAttributesChanged(c0302aY0, audioAttributes);
            }
        });
    }

    @Override // i2.a
    public final void onAudioCodecError(final Exception exc) {
        final a.C0302a c0302aY0 = y0();
        S1(c0302aY0, 1029, new l.a() { // from class: i2.i
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                ((com.google.android.exoplayer2.analytics.a) obj).onAudioCodecError(c0302aY0, exc);
            }
        });
    }

    @Override // i2.a
    public final void onAudioDecoderInitialized(final String str, final long j10, final long j11) {
        final a.C0302a c0302aY0 = y0();
        S1(c0302aY0, 1008, new l.a() { // from class: i2.m
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                com.google.android.exoplayer2.analytics.b.E0(c0302aY0, str, j11, j10, (com.google.android.exoplayer2.analytics.a) obj);
            }
        });
    }

    @Override // i2.a
    public final void onAudioDecoderReleased(final String str) {
        final a.C0302a c0302aY0 = y0();
        S1(c0302aY0, 1012, new l.a() { // from class: i2.o0
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                ((com.google.android.exoplayer2.analytics.a) obj).onAudioDecoderReleased(c0302aY0, str);
            }
        });
    }

    @Override // i2.a
    public final void onAudioDisabled(final e eVar) {
        final a.C0302a c0302aX0 = x0();
        S1(c0302aX0, 1013, new l.a() { // from class: i2.n0
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                com.google.android.exoplayer2.analytics.b.G0(c0302aX0, eVar, (com.google.android.exoplayer2.analytics.a) obj);
            }
        });
    }

    @Override // i2.a
    public final void onAudioEnabled(final e eVar) {
        final a.C0302a c0302aY0 = y0();
        S1(c0302aY0, 1007, new l.a() { // from class: i2.d1
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                com.google.android.exoplayer2.analytics.b.H0(c0302aY0, eVar, (com.google.android.exoplayer2.analytics.a) obj);
            }
        });
    }

    @Override // i2.a
    public final void onAudioInputFormatChanged(final Format format, @Nullable final g gVar) {
        final a.C0302a c0302aY0 = y0();
        S1(c0302aY0, 1009, new l.a() { // from class: i2.k
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                com.google.android.exoplayer2.analytics.b.I0(c0302aY0, format, gVar, (com.google.android.exoplayer2.analytics.a) obj);
            }
        });
    }

    @Override // i2.a
    public final void onAudioPositionAdvancing(final long j10) {
        final a.C0302a c0302aY0 = y0();
        S1(c0302aY0, 1010, new l.a() { // from class: i2.q0
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                ((com.google.android.exoplayer2.analytics.a) obj).onAudioPositionAdvancing(c0302aY0, j10);
            }
        });
    }

    @Override // i2.a, com.google.android.exoplayer2.a3.d
    public final void onAudioSessionIdChanged(final int i10) {
        final a.C0302a c0302aY0 = y0();
        S1(c0302aY0, 21, new l.a() { // from class: i2.t
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                ((com.google.android.exoplayer2.analytics.a) obj).onAudioSessionIdChanged(c0302aY0, i10);
            }
        });
    }

    @Override // i2.a
    public final void onAudioSinkError(final Exception exc) {
        final a.C0302a c0302aY0 = y0();
        S1(c0302aY0, 1014, new l.a() { // from class: i2.y0
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                ((com.google.android.exoplayer2.analytics.a) obj).onAudioSinkError(c0302aY0, exc);
            }
        });
    }

    @Override // i2.a
    public final void onAudioUnderrun(final int i10, final long j10, final long j11) {
        final a.C0302a c0302aY0 = y0();
        S1(c0302aY0, 1011, new l.a() { // from class: i2.l
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                ((com.google.android.exoplayer2.analytics.a) obj).onAudioUnderrun(c0302aY0, i10, j10, j11);
            }
        });
    }

    @Override // i2.a, com.google.android.exoplayer2.a3.d
    public void onAvailableCommandsChanged(final a3.b bVar) {
        final a.C0302a c0302aS0 = s0();
        S1(c0302aS0, 13, new l.a() { // from class: i2.e0
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                ((com.google.android.exoplayer2.analytics.a) obj).onAvailableCommandsChanged(c0302aS0, bVar);
            }
        });
    }

    @Override // i2.a, com.google.android.exoplayer2.upstream.b.a
    public final void onBandwidthSample(final int i10, final long j10, final long j11) {
        final a.C0302a c0302aV0 = v0();
        S1(c0302aV0, 1006, new l.a() { // from class: i2.i0
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                ((com.google.android.exoplayer2.analytics.a) obj).onBandwidthEstimate(c0302aV0, i10, j10, j11);
            }
        });
    }

    @Override // i2.a, com.google.android.exoplayer2.a3.d
    public void onCues(final List<z2.b> list) {
        final a.C0302a c0302aS0 = s0();
        S1(c0302aS0, 27, new l.a() { // from class: i2.s0
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                ((com.google.android.exoplayer2.analytics.a) obj).onCues(c0302aS0, (List<z2.b>) list);
            }
        });
    }

    @Override // i2.a, com.google.android.exoplayer2.a3.d
    public void onDeviceInfoChanged(final m mVar) {
        final a.C0302a c0302aS0 = s0();
        S1(c0302aS0, 29, new l.a() { // from class: i2.j1
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                ((com.google.android.exoplayer2.analytics.a) obj).onDeviceInfoChanged(c0302aS0, mVar);
            }
        });
    }

    @Override // i2.a, com.google.android.exoplayer2.a3.d
    public void onDeviceVolumeChanged(final int i10, final boolean z10) {
        final a.C0302a c0302aS0 = s0();
        S1(c0302aS0, 30, new l.a() { // from class: i2.k1
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                ((com.google.android.exoplayer2.analytics.a) obj).onDeviceVolumeChanged(c0302aS0, i10, z10);
            }
        });
    }

    @Override // i2.a, com.google.android.exoplayer2.source.d0
    public final void onDownstreamFormatChanged(int i10, @Nullable w.b bVar, final t tVar) {
        final a.C0302a c0302aW0 = w0(i10, bVar);
        S1(c0302aW0, 1004, new l.a() { // from class: i2.w
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                ((com.google.android.exoplayer2.analytics.a) obj).onDownstreamFormatChanged(c0302aW0, tVar);
            }
        });
    }

    @Override // i2.a, com.google.android.exoplayer2.drm.p
    public final void onDrmKeysLoaded(int i10, @Nullable w.b bVar) {
        final a.C0302a c0302aW0 = w0(i10, bVar);
        S1(c0302aW0, 1023, new l.a() { // from class: i2.k0
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                ((com.google.android.exoplayer2.analytics.a) obj).onDrmKeysLoaded(c0302aW0);
            }
        });
    }

    @Override // i2.a, com.google.android.exoplayer2.drm.p
    public final void onDrmKeysRemoved(int i10, @Nullable w.b bVar) {
        final a.C0302a c0302aW0 = w0(i10, bVar);
        S1(c0302aW0, 1026, new l.a() { // from class: i2.p1
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                ((com.google.android.exoplayer2.analytics.a) obj).onDrmKeysRemoved(c0302aW0);
            }
        });
    }

    @Override // i2.a, com.google.android.exoplayer2.drm.p
    public final void onDrmKeysRestored(int i10, @Nullable w.b bVar) {
        final a.C0302a c0302aW0 = w0(i10, bVar);
        S1(c0302aW0, 1025, new l.a() { // from class: i2.i1
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                ((com.google.android.exoplayer2.analytics.a) obj).onDrmKeysRestored(c0302aW0);
            }
        });
    }

    @Override // i2.a, com.google.android.exoplayer2.drm.p
    @Deprecated
    public /* bridge */ /* synthetic */ void onDrmSessionAcquired(int i10, @Nullable w.b bVar) {
        super.onDrmSessionAcquired(i10, bVar);
    }

    @Override // i2.a, com.google.android.exoplayer2.drm.p
    public final void onDrmSessionManagerError(int i10, @Nullable w.b bVar, final Exception exc) {
        final a.C0302a c0302aW0 = w0(i10, bVar);
        S1(c0302aW0, 1024, new l.a() { // from class: i2.b1
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                ((com.google.android.exoplayer2.analytics.a) obj).onDrmSessionManagerError(c0302aW0, exc);
            }
        });
    }

    @Override // i2.a, com.google.android.exoplayer2.drm.p
    public final void onDrmSessionReleased(int i10, @Nullable w.b bVar) {
        final a.C0302a c0302aW0 = w0(i10, bVar);
        S1(c0302aW0, 1027, new l.a() { // from class: i2.r0
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                ((com.google.android.exoplayer2.analytics.a) obj).onDrmSessionReleased(c0302aW0);
            }
        });
    }

    @Override // i2.a
    public final void onDroppedFrames(final int i10, final long j10) {
        final a.C0302a c0302aX0 = x0();
        S1(c0302aX0, 1018, new l.a() { // from class: i2.v0
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                ((com.google.android.exoplayer2.analytics.a) obj).onDroppedVideoFrames(c0302aX0, i10, j10);
            }
        });
    }

    @Override // i2.a, com.google.android.exoplayer2.a3.d
    public void onEvents(a3 a3Var, a3.c cVar) {
    }

    @Override // i2.a, com.google.android.exoplayer2.a3.d
    public final void onIsLoadingChanged(final boolean z10) {
        final a.C0302a c0302aS0 = s0();
        S1(c0302aS0, 3, new l.a() { // from class: i2.q1
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                com.google.android.exoplayer2.analytics.b.b1(c0302aS0, z10, (com.google.android.exoplayer2.analytics.a) obj);
            }
        });
    }

    @Override // i2.a, com.google.android.exoplayer2.a3.d
    public void onIsPlayingChanged(final boolean z10) {
        final a.C0302a c0302aS0 = s0();
        S1(c0302aS0, 7, new l.a() { // from class: i2.f
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                ((com.google.android.exoplayer2.analytics.a) obj).onIsPlayingChanged(c0302aS0, z10);
            }
        });
    }

    @Override // i2.a, com.google.android.exoplayer2.source.d0
    public final void onLoadCanceled(int i10, @Nullable w.b bVar, final LoadEventInfo loadEventInfo, final t tVar) {
        final a.C0302a c0302aW0 = w0(i10, bVar);
        S1(c0302aW0, 1002, new l.a() { // from class: i2.s1
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                ((com.google.android.exoplayer2.analytics.a) obj).onLoadCanceled(c0302aW0, loadEventInfo, tVar);
            }
        });
    }

    @Override // i2.a, com.google.android.exoplayer2.source.d0
    public final void onLoadCompleted(int i10, @Nullable w.b bVar, final LoadEventInfo loadEventInfo, final t tVar) {
        final a.C0302a c0302aW0 = w0(i10, bVar);
        S1(c0302aW0, 1001, new l.a() { // from class: i2.q
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                ((com.google.android.exoplayer2.analytics.a) obj).onLoadCompleted(c0302aW0, loadEventInfo, tVar);
            }
        });
    }

    @Override // i2.a, com.google.android.exoplayer2.source.d0
    public final void onLoadError(int i10, @Nullable w.b bVar, final LoadEventInfo loadEventInfo, final t tVar, final IOException iOException, final boolean z10) {
        final a.C0302a c0302aW0 = w0(i10, bVar);
        S1(c0302aW0, 1003, new l.a() { // from class: i2.a0
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                ((com.google.android.exoplayer2.analytics.a) obj).onLoadError(c0302aW0, loadEventInfo, tVar, iOException, z10);
            }
        });
    }

    @Override // i2.a, com.google.android.exoplayer2.source.d0
    public final void onLoadStarted(int i10, @Nullable w.b bVar, final LoadEventInfo loadEventInfo, final t tVar) {
        final a.C0302a c0302aW0 = w0(i10, bVar);
        S1(c0302aW0, 1000, new l.a() { // from class: i2.e1
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                ((com.google.android.exoplayer2.analytics.a) obj).onLoadStarted(c0302aW0, loadEventInfo, tVar);
            }
        });
    }

    @Override // i2.a, com.google.android.exoplayer2.a3.d
    public void onLoadingChanged(boolean z10) {
    }

    @Override // i2.a, com.google.android.exoplayer2.a3.d
    public void onMaxSeekToPreviousPositionChanged(final long j10) {
        final a.C0302a c0302aS0 = s0();
        S1(c0302aS0, 18, new l.a() { // from class: i2.n1
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                ((com.google.android.exoplayer2.analytics.a) obj).onMaxSeekToPreviousPositionChanged(c0302aS0, j10);
            }
        });
    }

    @Override // i2.a, com.google.android.exoplayer2.a3.d
    public final void onMediaItemTransition(@Nullable final MediaItem mediaItem, final int i10) {
        final a.C0302a c0302aS0 = s0();
        S1(c0302aS0, 1, new l.a() { // from class: i2.c0
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                ((com.google.android.exoplayer2.analytics.a) obj).onMediaItemTransition(c0302aS0, mediaItem, i10);
            }
        });
    }

    @Override // i2.a, com.google.android.exoplayer2.a3.d
    public void onMediaMetadataChanged(final n2 n2Var) {
        final a.C0302a c0302aS0 = s0();
        S1(c0302aS0, 14, new l.a() { // from class: i2.n
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                ((com.google.android.exoplayer2.analytics.a) obj).onMediaMetadataChanged(c0302aS0, n2Var);
            }
        });
    }

    @Override // i2.a, com.google.android.exoplayer2.a3.d
    public final void onMetadata(final Metadata metadata) {
        final a.C0302a c0302aS0 = s0();
        S1(c0302aS0, 28, new l.a() { // from class: i2.l1
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                ((com.google.android.exoplayer2.analytics.a) obj).onMetadata(c0302aS0, metadata);
            }
        });
    }

    @Override // i2.a, com.google.android.exoplayer2.a3.d
    public final void onPlayWhenReadyChanged(final boolean z10, final int i10) {
        final a.C0302a c0302aS0 = s0();
        S1(c0302aS0, 5, new l.a() { // from class: i2.x
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                ((com.google.android.exoplayer2.analytics.a) obj).onPlayWhenReadyChanged(c0302aS0, z10, i10);
            }
        });
    }

    @Override // i2.a, com.google.android.exoplayer2.a3.d
    public final void onPlaybackParametersChanged(final z2 z2Var) {
        final a.C0302a c0302aS0 = s0();
        S1(c0302aS0, 12, new l.a() { // from class: i2.p
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                ((com.google.android.exoplayer2.analytics.a) obj).onPlaybackParametersChanged(c0302aS0, z2Var);
            }
        });
    }

    @Override // i2.a, com.google.android.exoplayer2.a3.d
    public final void onPlaybackStateChanged(final int i10) {
        final a.C0302a c0302aS0 = s0();
        S1(c0302aS0, 4, new l.a() { // from class: i2.h0
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                ((com.google.android.exoplayer2.analytics.a) obj).onPlaybackStateChanged(c0302aS0, i10);
            }
        });
    }

    @Override // i2.a, com.google.android.exoplayer2.a3.d
    public final void onPlaybackSuppressionReasonChanged(final int i10) {
        final a.C0302a c0302aS0 = s0();
        S1(c0302aS0, 6, new l.a() { // from class: i2.x0
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                ((com.google.android.exoplayer2.analytics.a) obj).onPlaybackSuppressionReasonChanged(c0302aS0, i10);
            }
        });
    }

    @Override // i2.a, com.google.android.exoplayer2.a3.d
    public final void onPlayerError(final PlaybackException playbackException) {
        final a.C0302a c0302aZ0 = z0(playbackException);
        S1(c0302aZ0, 10, new l.a() { // from class: i2.b0
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                ((com.google.android.exoplayer2.analytics.a) obj).onPlayerError(c0302aZ0, playbackException);
            }
        });
    }

    @Override // i2.a, com.google.android.exoplayer2.a3.d
    public void onPlayerErrorChanged(@Nullable final PlaybackException playbackException) {
        final a.C0302a c0302aZ0 = z0(playbackException);
        S1(c0302aZ0, 10, new l.a() { // from class: i2.w0
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                ((com.google.android.exoplayer2.analytics.a) obj).onPlayerErrorChanged(c0302aZ0, playbackException);
            }
        });
    }

    @Override // i2.a, com.google.android.exoplayer2.a3.d
    public final void onPlayerStateChanged(final boolean z10, final int i10) {
        final a.C0302a c0302aS0 = s0();
        S1(c0302aS0, -1, new l.a() { // from class: i2.r
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                ((com.google.android.exoplayer2.analytics.a) obj).onPlayerStateChanged(c0302aS0, z10, i10);
            }
        });
    }

    @Override // i2.a, com.google.android.exoplayer2.a3.d
    public void onPlaylistMetadataChanged(final n2 n2Var) {
        final a.C0302a c0302aS0 = s0();
        S1(c0302aS0, 15, new l.a() { // from class: i2.y
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                ((com.google.android.exoplayer2.analytics.a) obj).onPlaylistMetadataChanged(c0302aS0, n2Var);
            }
        });
    }

    @Override // i2.a, com.google.android.exoplayer2.a3.d
    public void onPositionDiscontinuity(int i10) {
    }

    @Override // i2.a, com.google.android.exoplayer2.a3.d
    public void onRenderedFirstFrame() {
    }

    @Override // i2.a, com.google.android.exoplayer2.a3.d
    public final void onRepeatModeChanged(final int i10) {
        final a.C0302a c0302aS0 = s0();
        S1(c0302aS0, 8, new l.a() { // from class: i2.p0
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                ((com.google.android.exoplayer2.analytics.a) obj).onRepeatModeChanged(c0302aS0, i10);
            }
        });
    }

    @Override // i2.a, com.google.android.exoplayer2.a3.d
    public void onSeekBackIncrementChanged(final long j10) {
        final a.C0302a c0302aS0 = s0();
        S1(c0302aS0, 16, new l.a() { // from class: i2.c
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                ((com.google.android.exoplayer2.analytics.a) obj).onSeekBackIncrementChanged(c0302aS0, j10);
            }
        });
    }

    @Override // i2.a, com.google.android.exoplayer2.a3.d
    public void onSeekForwardIncrementChanged(final long j10) {
        final a.C0302a c0302aS0 = s0();
        S1(c0302aS0, 17, new l.a() { // from class: i2.b
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                ((com.google.android.exoplayer2.analytics.a) obj).onSeekForwardIncrementChanged(c0302aS0, j10);
            }
        });
    }

    @Override // i2.a, com.google.android.exoplayer2.a3.d
    public final void onSeekProcessed() {
        final a.C0302a c0302aS0 = s0();
        S1(c0302aS0, -1, new l.a() { // from class: i2.v
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                ((com.google.android.exoplayer2.analytics.a) obj).onSeekProcessed(c0302aS0);
            }
        });
    }

    @Override // i2.a, com.google.android.exoplayer2.a3.d
    public final void onShuffleModeEnabledChanged(final boolean z10) {
        final a.C0302a c0302aS0 = s0();
        S1(c0302aS0, 9, new l.a() { // from class: i2.j
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                ((com.google.android.exoplayer2.analytics.a) obj).onShuffleModeChanged(c0302aS0, z10);
            }
        });
    }

    @Override // i2.a, com.google.android.exoplayer2.a3.d
    public final void onSkipSilenceEnabledChanged(final boolean z10) {
        final a.C0302a c0302aY0 = y0();
        S1(c0302aY0, 23, new l.a() { // from class: i2.e
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                ((com.google.android.exoplayer2.analytics.a) obj).onSkipSilenceEnabledChanged(c0302aY0, z10);
            }
        });
    }

    @Override // i2.a, com.google.android.exoplayer2.a3.d
    public final void onSurfaceSizeChanged(final int i10, final int i11) {
        final a.C0302a c0302aY0 = y0();
        S1(c0302aY0, 24, new l.a() { // from class: i2.z
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                ((com.google.android.exoplayer2.analytics.a) obj).onSurfaceSizeChanged(c0302aY0, i10, i11);
            }
        });
    }

    @Override // i2.a, com.google.android.exoplayer2.a3.d
    public final void onTimelineChanged(s3 s3Var, final int i10) {
        this.f21374e.onTimelineChanged((a3) Assertions.checkNotNull(this.f21377h));
        final a.C0302a c0302aS0 = s0();
        S1(c0302aS0, 0, new l.a() { // from class: i2.f1
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                ((com.google.android.exoplayer2.analytics.a) obj).onTimelineChanged(c0302aS0, i10);
            }
        });
    }

    @Override // i2.a, com.google.android.exoplayer2.a3.d
    public void onTrackSelectionParametersChanged(final TrackSelectionParameters trackSelectionParameters) {
        final a.C0302a c0302aS0 = s0();
        S1(c0302aS0, 19, new l.a() { // from class: i2.m0
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                ((com.google.android.exoplayer2.analytics.a) obj).onTrackSelectionParametersChanged(c0302aS0, trackSelectionParameters);
            }
        });
    }

    @Override // i2.a, com.google.android.exoplayer2.a3.d
    public void onTracksChanged(final x3 x3Var) {
        final a.C0302a c0302aS0 = s0();
        S1(c0302aS0, 2, new l.a() { // from class: i2.u0
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                ((com.google.android.exoplayer2.analytics.a) obj).onTracksChanged(c0302aS0, x3Var);
            }
        });
    }

    @Override // i2.a, com.google.android.exoplayer2.source.d0
    public final void onUpstreamDiscarded(int i10, @Nullable w.b bVar, final t tVar) {
        final a.C0302a c0302aW0 = w0(i10, bVar);
        S1(c0302aW0, 1005, new l.a() { // from class: i2.a1
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                ((com.google.android.exoplayer2.analytics.a) obj).onUpstreamDiscarded(c0302aW0, tVar);
            }
        });
    }

    @Override // i2.a
    public final void onVideoCodecError(final Exception exc) {
        final a.C0302a c0302aY0 = y0();
        S1(c0302aY0, 1030, new l.a() { // from class: i2.h
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                ((com.google.android.exoplayer2.analytics.a) obj).onVideoCodecError(c0302aY0, exc);
            }
        });
    }

    @Override // i2.a
    public final void onVideoDecoderInitialized(final String str, final long j10, final long j11) {
        final a.C0302a c0302aY0 = y0();
        S1(c0302aY0, 1016, new l.a() { // from class: i2.j0
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                com.google.android.exoplayer2.analytics.b.H1(c0302aY0, str, j11, j10, (com.google.android.exoplayer2.analytics.a) obj);
            }
        });
    }

    @Override // i2.a
    public final void onVideoDecoderReleased(final String str) {
        final a.C0302a c0302aY0 = y0();
        S1(c0302aY0, 1019, new l.a() { // from class: i2.m1
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                ((com.google.android.exoplayer2.analytics.a) obj).onVideoDecoderReleased(c0302aY0, str);
            }
        });
    }

    @Override // i2.a
    public final void onVideoDisabled(final e eVar) {
        final a.C0302a c0302aX0 = x0();
        S1(c0302aX0, 1020, new l.a() { // from class: i2.t0
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                com.google.android.exoplayer2.analytics.b.J1(c0302aX0, eVar, (com.google.android.exoplayer2.analytics.a) obj);
            }
        });
    }

    @Override // i2.a
    public final void onVideoEnabled(final e eVar) {
        final a.C0302a c0302aY0 = y0();
        S1(c0302aY0, 1015, new l.a() { // from class: i2.g0
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                com.google.android.exoplayer2.analytics.b.K1(c0302aY0, eVar, (com.google.android.exoplayer2.analytics.a) obj);
            }
        });
    }

    @Override // i2.a
    public final void onVideoFrameProcessingOffset(final long j10, final int i10) {
        final a.C0302a c0302aX0 = x0();
        S1(c0302aX0, 1021, new l.a() { // from class: i2.z0
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                ((com.google.android.exoplayer2.analytics.a) obj).onVideoFrameProcessingOffset(c0302aX0, j10, i10);
            }
        });
    }

    @Override // i2.a
    public final void onVideoInputFormatChanged(final Format format, @Nullable final g gVar) {
        final a.C0302a c0302aY0 = y0();
        S1(c0302aY0, 1017, new l.a() { // from class: i2.f0
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                com.google.android.exoplayer2.analytics.b.M1(c0302aY0, format, gVar, (com.google.android.exoplayer2.analytics.a) obj);
            }
        });
    }

    @Override // i2.a, com.google.android.exoplayer2.a3.d
    public final void onVideoSizeChanged(final r rVar) {
        final a.C0302a c0302aY0 = y0();
        S1(c0302aY0, 25, new l.a() { // from class: i2.r1
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                com.google.android.exoplayer2.analytics.b.N1(c0302aY0, rVar, (com.google.android.exoplayer2.analytics.a) obj);
            }
        });
    }

    @Override // i2.a, com.google.android.exoplayer2.a3.d
    public final void onVolumeChanged(final float f10) {
        final a.C0302a c0302aY0 = y0();
        S1(c0302aY0, 22, new l.a() { // from class: i2.h1
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                ((com.google.android.exoplayer2.analytics.a) obj).onVolumeChanged(c0302aY0, f10);
            }
        });
    }

    @Override // i2.a
    @CallSuper
    public void release() {
        ((i) Assertions.checkStateNotNull(this.f21378i)).post(new Runnable() { // from class: i2.o
            @Override // java.lang.Runnable
            public final void run() {
                this.f55166a.R1();
            }
        });
    }

    @Override // i2.a
    @CallSuper
    public void removeListener(com.google.android.exoplayer2.analytics.a aVar) {
        this.f21376g.remove(aVar);
    }

    protected final a.C0302a s0() {
        return u0(this.f21374e.getCurrentPlayerMediaPeriod());
    }

    @Override // i2.a
    @CallSuper
    public void setPlayer(final a3 a3Var, Looper looper) {
        Assertions.checkState(this.f21377h == null || this.f21374e.f21381b.isEmpty());
        this.f21377h = (a3) Assertions.checkNotNull(a3Var);
        this.f21378i = this.f21371a.createHandler(looper, null);
        this.f21376g = this.f21376g.copy(looper, new l.b() { // from class: i2.u
            @Override // com.google.android.exoplayer2.util.l.b
            public final void invoke(Object obj, com.google.android.exoplayer2.util.h hVar) {
                this.f55198a.Q1(a3Var, (com.google.android.exoplayer2.analytics.a) obj, hVar);
            }
        });
    }

    protected final a.C0302a t0(s3 s3Var, int i10, w.b bVar) {
        w.b bVar2 = s3Var.isEmpty() ? null : bVar;
        long jElapsedRealtime = this.f21371a.elapsedRealtime();
        boolean z10 = s3Var.equals(this.f21377h.getCurrentTimeline()) && i10 == this.f21377h.getCurrentMediaItemIndex();
        long defaultPositionMs = 0;
        if (bVar2 == null || !bVar2.isAd()) {
            if (z10) {
                defaultPositionMs = this.f21377h.getContentPosition();
            } else if (!s3Var.isEmpty()) {
                defaultPositionMs = s3Var.getWindow(i10, this.f21373c).getDefaultPositionMs();
            }
        } else if (z10 && this.f21377h.getCurrentAdGroupIndex() == bVar2.f23925b && this.f21377h.getCurrentAdIndexInAdGroup() == bVar2.f23926c) {
            defaultPositionMs = this.f21377h.getCurrentPosition();
        }
        return new a.C0302a(jElapsedRealtime, s3Var, i10, bVar2, defaultPositionMs, this.f21377h.getCurrentTimeline(), this.f21377h.getCurrentMediaItemIndex(), this.f21374e.getCurrentPlayerMediaPeriod(), this.f21377h.getCurrentPosition(), this.f21377h.getTotalBufferedDuration());
    }

    @Override // i2.a
    public final void updateMediaPeriodQueueInfo(List<w.b> list, @Nullable w.b bVar) {
        this.f21374e.onQueueUpdated(list, bVar, (a3) Assertions.checkNotNull(this.f21377h));
    }

    @Override // i2.a, com.google.android.exoplayer2.drm.p
    public final void onDrmSessionAcquired(int i10, @Nullable w.b bVar, final int i11) {
        final a.C0302a c0302aW0 = w0(i10, bVar);
        S1(c0302aW0, 1022, new l.a() { // from class: i2.g1
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                com.google.android.exoplayer2.analytics.b.X0(c0302aW0, i11, (com.google.android.exoplayer2.analytics.a) obj);
            }
        });
    }

    @Override // i2.a, com.google.android.exoplayer2.a3.d
    public final void onPositionDiscontinuity(final a3.e eVar, final a3.e eVar2, final int i10) {
        if (i10 == 1) {
            this.f21379j = false;
        }
        this.f21374e.onPositionDiscontinuity((a3) Assertions.checkNotNull(this.f21377h));
        final a.C0302a c0302aS0 = s0();
        S1(c0302aS0, 11, new l.a() { // from class: i2.c1
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                com.google.android.exoplayer2.analytics.b.t1(c0302aS0, i10, eVar, eVar2, (com.google.android.exoplayer2.analytics.a) obj);
            }
        });
    }

    @Override // i2.a
    public final void onRenderedFirstFrame(final Object obj, final long j10) {
        final a.C0302a c0302aY0 = y0();
        S1(c0302aY0, 26, new l.a() { // from class: i2.d
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj2) {
                ((com.google.android.exoplayer2.analytics.a) obj2).onRenderedFirstFrame(c0302aY0, obj, j10);
            }
        });
    }

    @Override // i2.a, com.google.android.exoplayer2.a3.d
    public void onCues(final f fVar) {
        final a.C0302a c0302aS0 = s0();
        S1(c0302aS0, 27, new l.a() { // from class: i2.d0
            @Override // com.google.android.exoplayer2.util.l.a
            public final void invoke(Object obj) {
                ((com.google.android.exoplayer2.analytics.a) obj).onCues(c0302aS0, fVar);
            }
        });
    }
}
