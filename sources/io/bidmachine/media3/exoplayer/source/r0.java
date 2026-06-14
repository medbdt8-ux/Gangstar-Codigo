package io.bidmachine.media3.exoplayer.source;

import android.net.Uri;
import android.os.Looper;
import androidx.annotation.Nullable;
import c8.c;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.MediaItem;
import io.bidmachine.media3.common.Timeline;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.datasource.a;
import io.bidmachine.media3.exoplayer.drm.p;
import io.bidmachine.media3.exoplayer.source.h0;
import io.bidmachine.media3.exoplayer.source.l0;
import io.bidmachine.media3.exoplayer.source.q0;
import io.bidmachine.media3.exoplayer.source.r0;
import io.bidmachine.media3.exoplayer.source.z;
import io.bidmachine.media3.exoplayer.util.ReleasableExecutor;
import io.bidmachine.media3.extractor.text.SubtitleParser;
import java.util.Objects;
import java.util.concurrent.Executor;
import r7.b2;

/* JADX INFO: loaded from: classes9.dex */
public final class r0 extends io.bidmachine.media3.exoplayer.source.a implements q0.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final a.InterfaceC0832a f60726h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final l0.a f60727i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final io.bidmachine.media3.exoplayer.drm.q f60728j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final io.bidmachine.media3.exoplayer.upstream.d f60729k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f60730l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f60731m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Format f60732n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final com.google.common.base.k f60733o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f60734p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f60735q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f60736r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f60737s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private p7.i f60738t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private MediaItem f60739u;

    class a extends u {
        a(Timeline timeline) {
            super(timeline);
        }

        @Override // io.bidmachine.media3.exoplayer.source.u, io.bidmachine.media3.common.Timeline
        public Timeline.Period getPeriod(int i10, Timeline.Period period, boolean z10) {
            super.getPeriod(i10, period, z10);
            period.f57653f = true;
            return period;
        }

        @Override // io.bidmachine.media3.exoplayer.source.u, io.bidmachine.media3.common.Timeline
        public Timeline.Window getWindow(int i10, Timeline.Window window, long j10) {
            super.getWindow(i10, window, j10);
            window.f57675k = true;
            return window;
        }
    }

    public static final class b implements i0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final a.InterfaceC0832a f60741c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private l0.a f60742d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private io.bidmachine.media3.exoplayer.drm.s f60743e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private io.bidmachine.media3.exoplayer.upstream.d f60744f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f60745g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private com.google.common.base.k f60746h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f60747i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private Format f60748j;

        public b(a.InterfaceC0832a interfaceC0832a) {
            this(interfaceC0832a, new e8.d());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ l0 d(e8.i iVar, b2 b2Var) {
            return new io.bidmachine.media3.exoplayer.source.c(iVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ ReleasableExecutor e(com.google.common.base.k kVar, io.bidmachine.media3.common.util.h hVar) {
            return ReleasableExecutor.from((Executor) kVar.get(), hVar);
        }

        b c(int i10, Format format) {
            this.f60747i = i10;
            this.f60748j = (Format) Assertions.checkNotNull(format);
            return this;
        }

        @Override // io.bidmachine.media3.exoplayer.source.i0, io.bidmachine.media3.exoplayer.source.z.a
        @Deprecated
        public /* bridge */ /* synthetic */ z.a experimentalParseSubtitlesDuringExtraction(boolean z10) {
            return super.experimentalParseSubtitlesDuringExtraction(z10);
        }

        @Override // io.bidmachine.media3.exoplayer.source.i0, io.bidmachine.media3.exoplayer.source.z.a
        public /* bridge */ /* synthetic */ z.a experimentalSetCodecsToParseWithinGopSampleDependencies(int i10) {
            return super.experimentalSetCodecsToParseWithinGopSampleDependencies(i10);
        }

        @Override // io.bidmachine.media3.exoplayer.source.i0, io.bidmachine.media3.exoplayer.source.z.a
        public int[] getSupportedTypes() {
            return new int[]{4};
        }

        @Override // io.bidmachine.media3.exoplayer.source.i0, io.bidmachine.media3.exoplayer.source.z.a
        public /* bridge */ /* synthetic */ z.a setCmcdConfigurationFactory(c.a aVar) {
            return super.setCmcdConfigurationFactory(aVar);
        }

        public b setContinueLoadingCheckIntervalBytes(int i10) {
            this.f60745g = i10;
            return this;
        }

        public <T extends Executor> b setDownloadExecutor(final com.google.common.base.k kVar, final io.bidmachine.media3.common.util.h hVar) {
            this.f60746h = new com.google.common.base.k() { // from class: io.bidmachine.media3.exoplayer.source.t0
                @Override // com.google.common.base.k
                public final Object get() {
                    return r0.b.e(kVar, hVar);
                }
            };
            return this;
        }

        @Override // io.bidmachine.media3.exoplayer.source.i0, io.bidmachine.media3.exoplayer.source.z.a
        public /* bridge */ /* synthetic */ z.a setSubtitleParserFactory(SubtitleParser.a aVar) {
            return super.setSubtitleParserFactory(aVar);
        }

        public b(a.InterfaceC0832a interfaceC0832a, final e8.i iVar) {
            this(interfaceC0832a, new l0.a() { // from class: io.bidmachine.media3.exoplayer.source.s0
                @Override // io.bidmachine.media3.exoplayer.source.l0.a
                public final l0 createProgressiveMediaExtractor(b2 b2Var) {
                    return r0.b.d(iVar, b2Var);
                }
            });
        }

        @Override // io.bidmachine.media3.exoplayer.source.i0, io.bidmachine.media3.exoplayer.source.z.a
        public r0 createMediaSource(MediaItem mediaItem) {
            Assertions.checkNotNull(mediaItem.f57363b);
            return new r0(mediaItem, this.f60741c, this.f60742d, this.f60743e.get(mediaItem), this.f60744f, this.f60745g, this.f60747i, this.f60748j, this.f60746h, null);
        }

        @Override // io.bidmachine.media3.exoplayer.source.i0, io.bidmachine.media3.exoplayer.source.z.a
        public b setDrmSessionManagerProvider(io.bidmachine.media3.exoplayer.drm.s sVar) {
            this.f60743e = (io.bidmachine.media3.exoplayer.drm.s) Assertions.checkNotNull(sVar, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        @Override // io.bidmachine.media3.exoplayer.source.i0, io.bidmachine.media3.exoplayer.source.z.a
        public b setLoadErrorHandlingPolicy(io.bidmachine.media3.exoplayer.upstream.d dVar) {
            this.f60744f = (io.bidmachine.media3.exoplayer.upstream.d) Assertions.checkNotNull(dVar, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        public b(a.InterfaceC0832a interfaceC0832a, l0.a aVar) {
            this(interfaceC0832a, aVar, new io.bidmachine.media3.exoplayer.drm.i(), new io.bidmachine.media3.exoplayer.upstream.c(), 1048576);
        }

        public b(a.InterfaceC0832a interfaceC0832a, l0.a aVar, io.bidmachine.media3.exoplayer.drm.s sVar, io.bidmachine.media3.exoplayer.upstream.d dVar, int i10) {
            this.f60741c = interfaceC0832a;
            this.f60742d = aVar;
            this.f60743e = sVar;
            this.f60744f = dVar;
            this.f60745g = i10;
        }
    }

    public interface c {
    }

    /* synthetic */ r0(MediaItem mediaItem, a.InterfaceC0832a interfaceC0832a, l0.a aVar, io.bidmachine.media3.exoplayer.drm.q qVar, io.bidmachine.media3.exoplayer.upstream.d dVar, int i10, int i11, Format format, com.google.common.base.k kVar, a aVar2) {
        this(mediaItem, interfaceC0832a, aVar, qVar, dVar, i10, i11, format, kVar);
    }

    private MediaItem.LocalConfiguration k() {
        return (MediaItem.LocalConfiguration) Assertions.checkNotNull(getMediaItem().f57363b);
    }

    private void l() {
        Timeline z0Var = new z0(this.f60735q, this.f60736r, false, this.f60737s, (Object) null, getMediaItem());
        if (this.f60734p) {
            z0Var = new a(z0Var);
        }
        j(z0Var);
    }

    @Override // io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    public boolean canUpdateMediaItem(MediaItem mediaItem) {
        MediaItem.LocalConfiguration localConfigurationK = k();
        MediaItem.LocalConfiguration localConfiguration = mediaItem.f57363b;
        return localConfiguration != null && localConfiguration.f57446a.equals(localConfigurationK.f57446a) && localConfiguration.f57455j == localConfigurationK.f57455j && Objects.equals(localConfiguration.f57451f, localConfigurationK.f57451f);
    }

    public void clearListener() {
    }

    @Override // io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    public y createPeriod(z.b bVar, c8.b bVar2, long j10) {
        io.bidmachine.media3.datasource.a aVarCreateDataSource = this.f60726h.createDataSource();
        p7.i iVar = this.f60738t;
        if (iVar != null) {
            aVarCreateDataSource.addTransferListener(iVar);
        }
        MediaItem.LocalConfiguration localConfigurationK = k();
        Uri uri = localConfigurationK.f57446a;
        l0 l0VarCreateProgressiveMediaExtractor = this.f60727i.createProgressiveMediaExtractor(g());
        io.bidmachine.media3.exoplayer.drm.q qVar = this.f60728j;
        p.a aVarB = b(bVar);
        io.bidmachine.media3.exoplayer.upstream.d dVar = this.f60729k;
        h0.a aVarD = d(bVar);
        String str = localConfigurationK.f57451f;
        int i10 = this.f60730l;
        int i11 = this.f60731m;
        Format format = this.f60732n;
        long jMsToUs = Util.msToUs(localConfigurationK.f57455j);
        com.google.common.base.k kVar = this.f60733o;
        return new q0(uri, aVarCreateDataSource, l0VarCreateProgressiveMediaExtractor, qVar, aVarB, dVar, aVarD, this, bVar2, str, i10, i11, format, jMsToUs, kVar != null ? (ReleasableExecutor) kVar.get() : null);
    }

    @Override // io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    @Nullable
    public /* bridge */ /* synthetic */ Timeline getInitialTimeline() {
        return super.getInitialTimeline();
    }

    @Override // io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    public synchronized MediaItem getMediaItem() {
        return this.f60739u;
    }

    @Override // io.bidmachine.media3.exoplayer.source.a
    protected void i(p7.i iVar) {
        this.f60738t = iVar;
        this.f60728j.setPlayer((Looper) Assertions.checkNotNull(Looper.myLooper()), g());
        this.f60728j.prepare();
        l();
    }

    @Override // io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    public /* bridge */ /* synthetic */ boolean isSingleWindow() {
        return super.isSingleWindow();
    }

    @Override // io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    public void maybeThrowSourceInfoRefreshError() {
    }

    @Override // io.bidmachine.media3.exoplayer.source.q0.c
    public void onSourceInfoRefreshed(long j10, io.bidmachine.media3.extractor.h hVar, boolean z10) {
        if (j10 == -9223372036854775807L) {
            j10 = this.f60735q;
        }
        boolean zIsSeekable = hVar.isSeekable();
        if (!this.f60734p && this.f60735q == j10 && this.f60736r == zIsSeekable && this.f60737s == z10) {
            return;
        }
        this.f60735q = j10;
        this.f60736r = zIsSeekable;
        this.f60737s = z10;
        this.f60734p = false;
        l();
    }

    @Override // io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    public void releasePeriod(y yVar) {
        ((q0) yVar).release();
    }

    @Override // io.bidmachine.media3.exoplayer.source.a
    protected void releaseSourceInternal() {
        this.f60728j.release();
    }

    public void setListener(c cVar) {
    }

    @Override // io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    public synchronized void updateMediaItem(MediaItem mediaItem) {
        this.f60739u = mediaItem;
    }

    private r0(MediaItem mediaItem, a.InterfaceC0832a interfaceC0832a, l0.a aVar, io.bidmachine.media3.exoplayer.drm.q qVar, io.bidmachine.media3.exoplayer.upstream.d dVar, int i10, int i11, Format format, com.google.common.base.k kVar) {
        this.f60739u = mediaItem;
        this.f60726h = interfaceC0832a;
        this.f60727i = aVar;
        this.f60728j = qVar;
        this.f60729k = dVar;
        this.f60730l = i10;
        this.f60732n = format;
        this.f60731m = i11;
        this.f60734p = true;
        this.f60735q = -9223372036854775807L;
        this.f60733o = kVar;
    }
}
