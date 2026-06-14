package io.bidmachine.media3.exoplayer.hls;

import android.os.Looper;
import androidx.annotation.Nullable;
import c8.c;
import io.bidmachine.media3.common.MediaItem;
import io.bidmachine.media3.common.MediaLibraryInfo;
import io.bidmachine.media3.common.Timeline;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.datasource.a;
import io.bidmachine.media3.exoplayer.hls.playlist.HlsMultivariantPlaylist;
import io.bidmachine.media3.exoplayer.hls.playlist.HlsPlaylistTracker;
import io.bidmachine.media3.exoplayer.hls.playlist.c;
import io.bidmachine.media3.exoplayer.source.h0;
import io.bidmachine.media3.exoplayer.source.i0;
import io.bidmachine.media3.exoplayer.source.y;
import io.bidmachine.media3.exoplayer.source.z;
import io.bidmachine.media3.exoplayer.source.z0;
import io.bidmachine.media3.extractor.text.SubtitleParser;
import java.io.IOException;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
public final class HlsMediaSource extends io.bidmachine.media3.exoplayer.source.a implements HlsPlaylistTracker.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final g f59515h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final f f59516i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final io.bidmachine.media3.exoplayer.source.h f59517j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final c8.c f59518k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final io.bidmachine.media3.exoplayer.drm.q f59519l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final io.bidmachine.media3.exoplayer.upstream.d f59520m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final boolean f59521n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f59522o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final boolean f59523p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final HlsPlaylistTracker f59524q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final long f59525r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final long f59526s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private MediaItem.LiveConfiguration f59527t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private p7.i f59528u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private MediaItem f59529v;

    public static final class Factory implements i0 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final /* synthetic */ int f59530r = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final f f59531c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private g f59532d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private SubtitleParser.a f59533e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f59534f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f59535g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private v7.e f59536h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private HlsPlaylistTracker.a f59537i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private io.bidmachine.media3.exoplayer.source.h f59538j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private io.bidmachine.media3.exoplayer.drm.s f59539k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private io.bidmachine.media3.exoplayer.upstream.d f59540l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private boolean f59541m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f59542n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private boolean f59543o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private long f59544p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private long f59545q;

        public Factory(a.InterfaceC0832a interfaceC0832a) {
            this(new c(interfaceC0832a));
        }

        @Override // io.bidmachine.media3.exoplayer.source.i0, io.bidmachine.media3.exoplayer.source.z.a
        public int[] getSupportedTypes() {
            return new int[]{2};
        }

        public Factory setAllowChunklessPreparation(boolean z10) {
            this.f59541m = z10;
            return this;
        }

        public Factory setCompositeSequenceableLoaderFactory(io.bidmachine.media3.exoplayer.source.h hVar) {
            this.f59538j = (io.bidmachine.media3.exoplayer.source.h) Assertions.checkNotNull(hVar, "HlsMediaSource.Factory#setCompositeSequenceableLoaderFactory no longer handles null by instantiating a new DefaultCompositeSequenceableLoaderFactory. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        public Factory setExtractorFactory(@Nullable g gVar) {
            this.f59532d = gVar;
            return this;
        }

        public Factory setMetadataType(int i10) {
            this.f59542n = i10;
            return this;
        }

        public Factory setPlaylistParserFactory(v7.e eVar) {
            this.f59536h = (v7.e) Assertions.checkNotNull(eVar, "HlsMediaSource.Factory#setPlaylistParserFactory no longer handles null by instantiating a new DefaultHlsPlaylistParserFactory. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        public Factory setPlaylistTrackerFactory(HlsPlaylistTracker.a aVar) {
            this.f59537i = (HlsPlaylistTracker.a) Assertions.checkNotNull(aVar, "HlsMediaSource.Factory#setPlaylistTrackerFactory no longer handles null by defaulting to DefaultHlsPlaylistTracker.FACTORY. Explicitly pass a reference to this instance in order to retain the old behavior.");
            return this;
        }

        public Factory setTimestampAdjusterInitializationTimeoutMs(long j10) {
            this.f59545q = j10;
            return this;
        }

        public Factory setUseSessionKeys(boolean z10) {
            this.f59543o = z10;
            return this;
        }

        public Factory(f fVar) {
            this.f59531c = (f) Assertions.checkNotNull(fVar);
            this.f59539k = new io.bidmachine.media3.exoplayer.drm.i();
            this.f59536h = new v7.a();
            this.f59537i = io.bidmachine.media3.exoplayer.hls.playlist.a.f59709r;
            this.f59540l = new io.bidmachine.media3.exoplayer.upstream.c();
            this.f59538j = new io.bidmachine.media3.exoplayer.source.i();
            this.f59542n = 1;
            this.f59544p = -9223372036854775807L;
            this.f59541m = true;
            experimentalParseSubtitlesDuringExtraction(true);
        }

        @Override // io.bidmachine.media3.exoplayer.source.i0, io.bidmachine.media3.exoplayer.source.z.a
        public HlsMediaSource createMediaSource(MediaItem mediaItem) {
            Assertions.checkNotNull(mediaItem.f57363b);
            if (this.f59532d == null) {
                this.f59532d = new d();
            }
            SubtitleParser.a aVar = this.f59533e;
            if (aVar != null) {
                this.f59532d.setSubtitleParserFactory(aVar);
            }
            this.f59532d.experimentalParseSubtitlesDuringExtraction(this.f59534f);
            this.f59532d.experimentalSetCodecsToParseWithinGopSampleDependencies(this.f59535g);
            g gVar = this.f59532d;
            v7.e eVar = this.f59536h;
            List list = mediaItem.f57363b.f57450e;
            v7.e cVar = !list.isEmpty() ? new v7.c(eVar, list) : eVar;
            f fVar = this.f59531c;
            io.bidmachine.media3.exoplayer.source.h hVar = this.f59538j;
            io.bidmachine.media3.exoplayer.drm.q qVar = this.f59539k.get(mediaItem);
            io.bidmachine.media3.exoplayer.upstream.d dVar = this.f59540l;
            return new HlsMediaSource(mediaItem, fVar, gVar, hVar, null, qVar, dVar, this.f59537i.createTracker(this.f59531c, dVar, cVar, null), this.f59544p, this.f59541m, this.f59542n, this.f59543o, this.f59545q);
        }

        @Override // io.bidmachine.media3.exoplayer.source.i0, io.bidmachine.media3.exoplayer.source.z.a
        @Deprecated
        public Factory experimentalParseSubtitlesDuringExtraction(boolean z10) {
            this.f59534f = z10;
            return this;
        }

        @Override // io.bidmachine.media3.exoplayer.source.i0, io.bidmachine.media3.exoplayer.source.z.a
        public Factory experimentalSetCodecsToParseWithinGopSampleDependencies(int i10) {
            this.f59535g = i10;
            return this;
        }

        @Override // io.bidmachine.media3.exoplayer.source.i0, io.bidmachine.media3.exoplayer.source.z.a
        public Factory setCmcdConfigurationFactory(c.a aVar) {
            coil.intercept.a.a(Assertions.checkNotNull(aVar));
            return this;
        }

        @Override // io.bidmachine.media3.exoplayer.source.i0, io.bidmachine.media3.exoplayer.source.z.a
        public Factory setDrmSessionManagerProvider(io.bidmachine.media3.exoplayer.drm.s sVar) {
            this.f59539k = (io.bidmachine.media3.exoplayer.drm.s) Assertions.checkNotNull(sVar, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        @Override // io.bidmachine.media3.exoplayer.source.i0, io.bidmachine.media3.exoplayer.source.z.a
        public Factory setLoadErrorHandlingPolicy(io.bidmachine.media3.exoplayer.upstream.d dVar) {
            this.f59540l = (io.bidmachine.media3.exoplayer.upstream.d) Assertions.checkNotNull(dVar, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        @Override // io.bidmachine.media3.exoplayer.source.i0, io.bidmachine.media3.exoplayer.source.z.a
        public Factory setSubtitleParserFactory(SubtitleParser.a aVar) {
            this.f59533e = aVar;
            return this;
        }
    }

    static {
        MediaLibraryInfo.registerModule("media3.exoplayer.hls");
    }

    private z0 k(io.bidmachine.media3.exoplayer.hls.playlist.c cVar, long j10, long j11, h hVar) {
        long initialStartTimeUs = cVar.f59745h - this.f59524q.getInitialStartTimeUs();
        long j12 = cVar.f59752o ? initialStartTimeUs + cVar.f59758u : -9223372036854775807L;
        long jO = o(cVar);
        long j13 = this.f59527t.f57428a;
        r(cVar, Util.constrainValue(j13 != -9223372036854775807L ? Util.msToUs(j13) : q(cVar, jO), jO, cVar.f59758u + jO));
        return new z0(j10, j11, -9223372036854775807L, j12, cVar.f59758u, initialStartTimeUs, p(cVar, jO), true, !cVar.f59752o, cVar.f59741d == 2 && cVar.f59743f, hVar, getMediaItem(), this.f59527t);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private io.bidmachine.media3.exoplayer.source.z0 l(io.bidmachine.media3.exoplayer.hls.playlist.c r25, long r26, long r28, io.bidmachine.media3.exoplayer.hls.h r30) {
        /*
            r24 = this;
            r0 = r25
            long r1 = r0.f59742e
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 == 0) goto L31
            java.util.List r1 = r0.f59755r
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L16
            goto L31
        L16:
            boolean r1 = r0.f59744g
            if (r1 != 0) goto L2e
            long r1 = r0.f59742e
            long r3 = r0.f59758u
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 != 0) goto L23
            goto L2e
        L23:
            java.util.List r3 = r0.f59755r
            io.bidmachine.media3.exoplayer.hls.playlist.c$f r1 = n(r3, r1)
            long r1 = r1.f59790f
        L2b:
            r16 = r1
            goto L34
        L2e:
            long r1 = r0.f59742e
            goto L2b
        L31:
            r1 = 0
            goto L2b
        L34:
            io.bidmachine.media3.exoplayer.source.z0 r1 = new io.bidmachine.media3.exoplayer.source.z0
            r3 = r1
            long r10 = r0.f59758u
            r12 = r10
            io.bidmachine.media3.common.MediaItem r22 = r24.getMediaItem()
            r23 = 0
            r8 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r14 = 0
            r18 = 1
            r19 = 0
            r20 = 1
            r4 = r26
            r6 = r28
            r21 = r30
            r3.<init>(r4, r6, r8, r10, r12, r14, r16, r18, r19, r20, r21, r22, r23)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.exoplayer.hls.HlsMediaSource.l(io.bidmachine.media3.exoplayer.hls.playlist.c, long, long, io.bidmachine.media3.exoplayer.hls.h):io.bidmachine.media3.exoplayer.source.z0");
    }

    private static c.d m(List list, long j10) {
        c.d dVar = null;
        for (int i10 = 0; i10 < list.size(); i10++) {
            c.d dVar2 = (c.d) list.get(i10);
            long j11 = dVar2.f59790f;
            if (j11 > j10 || !dVar2.f59779m) {
                if (j11 > j10) {
                    break;
                }
            } else {
                dVar = dVar2;
            }
        }
        return dVar;
    }

    private static c.f n(List list, long j10) {
        return (c.f) list.get(Util.binarySearchFloor((List<? extends Comparable<? super Long>>) list, Long.valueOf(j10), true, true));
    }

    private long o(io.bidmachine.media3.exoplayer.hls.playlist.c cVar) {
        if (cVar.f59753p) {
            return Util.msToUs(Util.getNowUnixTimeMs(this.f59525r)) - cVar.getEndTimeUs();
        }
        return 0L;
    }

    private long p(io.bidmachine.media3.exoplayer.hls.playlist.c cVar, long j10) {
        long jMsToUs = cVar.f59742e;
        if (jMsToUs == -9223372036854775807L) {
            jMsToUs = (cVar.f59758u + j10) - Util.msToUs(this.f59527t.f57428a);
        }
        if (cVar.f59744g) {
            return jMsToUs;
        }
        c.d dVarM = m(cVar.f59756s, jMsToUs);
        if (dVarM != null) {
            return dVarM.f59790f;
        }
        if (cVar.f59755r.isEmpty()) {
            return 0L;
        }
        c.f fVarN = n(cVar.f59755r, jMsToUs);
        c.d dVarM2 = m(fVarN.f59785n, jMsToUs);
        return dVarM2 != null ? dVarM2.f59790f : fVarN.f59790f;
    }

    private static long q(io.bidmachine.media3.exoplayer.hls.playlist.c cVar, long j10) {
        long j11;
        c.h hVar = cVar.f59759v;
        long j12 = cVar.f59742e;
        if (j12 != -9223372036854775807L) {
            j11 = cVar.f59758u - j12;
        } else {
            long j13 = hVar.f59800d;
            if (j13 == -9223372036854775807L || cVar.f59751n == -9223372036854775807L) {
                long j14 = hVar.f59799c;
                j11 = j14 != -9223372036854775807L ? j14 : cVar.f59750m * 3;
            } else {
                j11 = j13;
            }
        }
        return j11 + j10;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void r(io.bidmachine.media3.exoplayer.hls.playlist.c r5, long r6) {
        /*
            r4 = this;
            io.bidmachine.media3.common.MediaItem r0 = r4.getMediaItem()
            io.bidmachine.media3.common.MediaItem$LiveConfiguration r0 = r0.f57365d
            float r1 = r0.f57431d
            r2 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 != 0) goto L2a
            float r0 = r0.f57432e
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L2a
            io.bidmachine.media3.exoplayer.hls.playlist.c$h r5 = r5.f59759v
            long r0 = r5.f59799c
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L2a
            long r0 = r5.f59800d
            int r5 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r5 != 0) goto L2a
            r5 = 1
            goto L2b
        L2a:
            r5 = 0
        L2b:
            io.bidmachine.media3.common.MediaItem$LiveConfiguration$a r0 = new io.bidmachine.media3.common.MediaItem$LiveConfiguration$a
            r0.<init>()
            long r6 = io.bidmachine.media3.common.util.Util.usToMs(r6)
            io.bidmachine.media3.common.MediaItem$LiveConfiguration$a r6 = r0.setTargetOffsetMs(r6)
            r7 = 1065353216(0x3f800000, float:1.0)
            if (r5 == 0) goto L3e
            r0 = r7
            goto L42
        L3e:
            io.bidmachine.media3.common.MediaItem$LiveConfiguration r0 = r4.f59527t
            float r0 = r0.f57431d
        L42:
            io.bidmachine.media3.common.MediaItem$LiveConfiguration$a r6 = r6.setMinPlaybackSpeed(r0)
            if (r5 == 0) goto L49
            goto L4d
        L49:
            io.bidmachine.media3.common.MediaItem$LiveConfiguration r5 = r4.f59527t
            float r7 = r5.f57432e
        L4d:
            io.bidmachine.media3.common.MediaItem$LiveConfiguration$a r5 = r6.setMaxPlaybackSpeed(r7)
            io.bidmachine.media3.common.MediaItem$LiveConfiguration r5 = r5.build()
            r4.f59527t = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.exoplayer.hls.HlsMediaSource.r(io.bidmachine.media3.exoplayer.hls.playlist.c, long):void");
    }

    @Override // io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    public boolean canUpdateMediaItem(MediaItem mediaItem) {
        MediaItem mediaItem2 = getMediaItem();
        MediaItem.LocalConfiguration localConfiguration = (MediaItem.LocalConfiguration) Assertions.checkNotNull(mediaItem2.f57363b);
        MediaItem.LocalConfiguration localConfiguration2 = mediaItem.f57363b;
        return localConfiguration2 != null && localConfiguration2.f57446a.equals(localConfiguration.f57446a) && localConfiguration2.f57450e.equals(localConfiguration.f57450e) && Objects.equals(localConfiguration2.f57448c, localConfiguration.f57448c) && mediaItem2.f57365d.equals(mediaItem.f57365d);
    }

    @Override // io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    public y createPeriod(z.b bVar, c8.b bVar2, long j10) {
        h0.a aVarD = d(bVar);
        return new k(this.f59515h, this.f59524q, this.f59516i, this.f59528u, this.f59518k, this.f59519l, b(bVar), this.f59520m, aVarD, bVar2, this.f59517j, this.f59521n, this.f59522o, this.f59523p, g(), this.f59526s);
    }

    @Override // io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    @Nullable
    public /* bridge */ /* synthetic */ Timeline getInitialTimeline() {
        return super.getInitialTimeline();
    }

    @Override // io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    public synchronized MediaItem getMediaItem() {
        return this.f59529v;
    }

    @Override // io.bidmachine.media3.exoplayer.source.a
    protected void i(p7.i iVar) {
        this.f59528u = iVar;
        this.f59519l.setPlayer((Looper) Assertions.checkNotNull(Looper.myLooper()), g());
        this.f59519l.prepare();
        this.f59524q.start(((MediaItem.LocalConfiguration) Assertions.checkNotNull(getMediaItem().f57363b)).f57446a, d(null), this);
    }

    @Override // io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    public /* bridge */ /* synthetic */ boolean isSingleWindow() {
        return super.isSingleWindow();
    }

    @Override // io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    public void maybeThrowSourceInfoRefreshError() throws IOException {
        this.f59524q.maybeThrowPrimaryPlaylistRefreshError();
    }

    @Override // io.bidmachine.media3.exoplayer.hls.playlist.HlsPlaylistTracker.c
    public void onPrimaryPlaylistRefreshed(io.bidmachine.media3.exoplayer.hls.playlist.c cVar) {
        long jUsToMs = cVar.f59753p ? Util.usToMs(cVar.f59745h) : -9223372036854775807L;
        int i10 = cVar.f59741d;
        long j10 = (i10 == 2 || i10 == 1) ? jUsToMs : -9223372036854775807L;
        h hVar = new h((HlsMultivariantPlaylist) Assertions.checkNotNull(this.f59524q.getMultivariantPlaylist()), cVar);
        j(this.f59524q.isLive() ? k(cVar, j10, jUsToMs, hVar) : l(cVar, j10, jUsToMs, hVar));
    }

    @Override // io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    public void releasePeriod(y yVar) {
        ((k) yVar).release();
    }

    @Override // io.bidmachine.media3.exoplayer.source.a
    protected void releaseSourceInternal() {
        this.f59524q.stop();
        this.f59519l.release();
    }

    @Override // io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    public synchronized void updateMediaItem(MediaItem mediaItem) {
        this.f59529v = mediaItem;
    }

    private HlsMediaSource(MediaItem mediaItem, f fVar, g gVar, io.bidmachine.media3.exoplayer.source.h hVar, c8.c cVar, io.bidmachine.media3.exoplayer.drm.q qVar, io.bidmachine.media3.exoplayer.upstream.d dVar, HlsPlaylistTracker hlsPlaylistTracker, long j10, boolean z10, int i10, boolean z11, long j11) {
        this.f59529v = mediaItem;
        this.f59527t = mediaItem.f57365d;
        this.f59516i = fVar;
        this.f59515h = gVar;
        this.f59517j = hVar;
        this.f59518k = cVar;
        this.f59519l = qVar;
        this.f59520m = dVar;
        this.f59524q = hlsPlaylistTracker;
        this.f59525r = j10;
        this.f59521n = z10;
        this.f59522o = i10;
        this.f59523p = z11;
        this.f59526s = j11;
    }
}
