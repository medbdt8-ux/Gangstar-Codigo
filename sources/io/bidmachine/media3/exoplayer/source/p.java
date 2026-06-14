package io.bidmachine.media3.exoplayer.source;

import android.content.Context;
import androidx.annotation.Nullable;
import androidx.media3.common.C;
import androidx.media3.common.MimeTypes;
import c8.c;
import com.google.common.collect.ImmutableList;
import com.google.common.primitives.Ints;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.MediaItem;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.datasource.a;
import io.bidmachine.media3.datasource.b;
import io.bidmachine.media3.exoplayer.dash.DashMediaSource;
import io.bidmachine.media3.exoplayer.hls.HlsMediaSource;
import io.bidmachine.media3.exoplayer.source.ClippingMediaSource;
import io.bidmachine.media3.exoplayer.source.b1;
import io.bidmachine.media3.exoplayer.source.r0;
import io.bidmachine.media3.exoplayer.source.t;
import io.bidmachine.media3.exoplayer.source.z;
import io.bidmachine.media3.extractor.h;
import io.bidmachine.media3.extractor.text.SubtitleParser;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
public final class p implements i0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f60654c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a.InterfaceC0832a f60655d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private SubtitleParser.a f60656e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private z.a f60657f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private io.bidmachine.media3.common.b f60658g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private io.bidmachine.media3.exoplayer.upstream.d f60659h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f60660i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f60661j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f60662k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f60663l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f60664m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f60665n;

    /* JADX INFO: Access modifiers changed from: private */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e8.i f60666a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private a.InterfaceC0832a f60669d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private SubtitleParser.a f60671f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f60672g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private io.bidmachine.media3.exoplayer.drm.s f60673h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private io.bidmachine.media3.exoplayer.upstream.d f60674i;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map f60667b = new HashMap();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Map f60668c = new HashMap();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f60670e = true;

        public a(e8.i iVar, SubtitleParser.a aVar) {
            this.f60666a = iVar;
            this.f60671f = aVar;
        }

        private void f() {
            m(0);
            m(1);
            m(2);
            m(3);
            m(4);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ z.a k(a.InterfaceC0832a interfaceC0832a) {
            return new r0.b(interfaceC0832a, this.f60666a);
        }

        private com.google.common.base.k l(int i10) {
            com.google.common.base.k kVar;
            com.google.common.base.k kVar2;
            com.google.common.base.k kVar3 = (com.google.common.base.k) this.f60667b.get(Integer.valueOf(i10));
            if (kVar3 != null) {
                return kVar3;
            }
            final a.InterfaceC0832a interfaceC0832a = (a.InterfaceC0832a) Assertions.checkNotNull(this.f60669d);
            if (i10 == 0) {
                int i11 = DashMediaSource.Factory.f59047k;
                final Class clsAsSubclass = DashMediaSource.Factory.class.asSubclass(z.a.class);
                kVar = new com.google.common.base.k() { // from class: io.bidmachine.media3.exoplayer.source.k
                    @Override // com.google.common.base.k
                    public final Object get() {
                        return p.c(clsAsSubclass, interfaceC0832a);
                    }
                };
            } else if (i10 == 1) {
                final Class<? extends U> clsAsSubclass2 = Class.forName("io.bidmachine.media3.exoplayer.smoothstreaming.SsMediaSource$Factory").asSubclass(z.a.class);
                kVar = new com.google.common.base.k() { // from class: io.bidmachine.media3.exoplayer.source.l
                    @Override // com.google.common.base.k
                    public final Object get() {
                        return p.c(clsAsSubclass2, interfaceC0832a);
                    }
                };
            } else {
                if (i10 != 2) {
                    if (i10 == 3) {
                        final Class<? extends U> clsAsSubclass3 = Class.forName("io.bidmachine.media3.exoplayer.rtsp.RtspMediaSource$Factory").asSubclass(z.a.class);
                        kVar2 = new com.google.common.base.k() { // from class: io.bidmachine.media3.exoplayer.source.n
                            @Override // com.google.common.base.k
                            public final Object get() {
                                return p.b(clsAsSubclass3);
                            }
                        };
                    } else {
                        if (i10 != 4) {
                            throw new IllegalArgumentException("Unrecognized contentType: " + i10);
                        }
                        kVar2 = new com.google.common.base.k() { // from class: io.bidmachine.media3.exoplayer.source.o
                            @Override // com.google.common.base.k
                            public final Object get() {
                                return this.f60650a.k(interfaceC0832a);
                            }
                        };
                    }
                    this.f60667b.put(Integer.valueOf(i10), kVar2);
                    return kVar2;
                }
                int i12 = HlsMediaSource.Factory.f59530r;
                final Class clsAsSubclass4 = HlsMediaSource.Factory.class.asSubclass(z.a.class);
                kVar = new com.google.common.base.k() { // from class: io.bidmachine.media3.exoplayer.source.m
                    @Override // com.google.common.base.k
                    public final Object get() {
                        return p.c(clsAsSubclass4, interfaceC0832a);
                    }
                };
            }
            kVar2 = kVar;
            this.f60667b.put(Integer.valueOf(i10), kVar2);
            return kVar2;
        }

        private com.google.common.base.k m(int i10) {
            try {
                return l(i10);
            } catch (ClassNotFoundException unused) {
                return null;
            }
        }

        public z.a getMediaSourceFactory(int i10) throws ClassNotFoundException {
            z.a aVar = (z.a) this.f60668c.get(Integer.valueOf(i10));
            if (aVar != null) {
                return aVar;
            }
            z.a aVar2 = (z.a) l(i10).get();
            io.bidmachine.media3.exoplayer.drm.s sVar = this.f60673h;
            if (sVar != null) {
                aVar2.setDrmSessionManagerProvider(sVar);
            }
            io.bidmachine.media3.exoplayer.upstream.d dVar = this.f60674i;
            if (dVar != null) {
                aVar2.setLoadErrorHandlingPolicy(dVar);
            }
            aVar2.setSubtitleParserFactory(this.f60671f);
            aVar2.experimentalParseSubtitlesDuringExtraction(this.f60670e);
            aVar2.experimentalSetCodecsToParseWithinGopSampleDependencies(this.f60672g);
            this.f60668c.put(Integer.valueOf(i10), aVar2);
            return aVar2;
        }

        public int[] getSupportedTypes() {
            f();
            return Ints.toArray(this.f60667b.keySet());
        }

        public void setCmcdConfigurationFactory(c.a aVar) {
            Iterator it = this.f60668c.values().iterator();
            while (it.hasNext()) {
                ((z.a) it.next()).setCmcdConfigurationFactory(aVar);
            }
        }

        public void setCodecsToParseWithinGopSampleDependencies(int i10) {
            this.f60672g = i10;
            this.f60666a.experimentalSetCodecsToParseWithinGopSampleDependencies(i10);
        }

        public void setDataSourceFactory(a.InterfaceC0832a interfaceC0832a) {
            if (interfaceC0832a != this.f60669d) {
                this.f60669d = interfaceC0832a;
                this.f60667b.clear();
                this.f60668c.clear();
            }
        }

        public void setDrmSessionManagerProvider(io.bidmachine.media3.exoplayer.drm.s sVar) {
            this.f60673h = sVar;
            Iterator it = this.f60668c.values().iterator();
            while (it.hasNext()) {
                ((z.a) it.next()).setDrmSessionManagerProvider(sVar);
            }
        }

        public void setJpegExtractorFlags(int i10) {
            e8.i iVar = this.f60666a;
            if (iVar instanceof e8.d) {
                ((e8.d) iVar).setJpegExtractorFlags(i10);
            }
        }

        public void setLoadErrorHandlingPolicy(io.bidmachine.media3.exoplayer.upstream.d dVar) {
            this.f60674i = dVar;
            Iterator it = this.f60668c.values().iterator();
            while (it.hasNext()) {
                ((z.a) it.next()).setLoadErrorHandlingPolicy(dVar);
            }
        }

        public void setParseSubtitlesDuringExtraction(boolean z10) {
            this.f60670e = z10;
            this.f60666a.experimentalSetTextTrackTranscodingEnabled(z10);
            Iterator it = this.f60668c.values().iterator();
            while (it.hasNext()) {
                ((z.a) it.next()).experimentalParseSubtitlesDuringExtraction(z10);
            }
        }

        public void setSubtitleParserFactory(SubtitleParser.a aVar) {
            this.f60671f = aVar;
            this.f60666a.setSubtitleParserFactory(aVar);
            Iterator it = this.f60668c.values().iterator();
            while (it.hasNext()) {
                ((z.a) it.next()).setSubtitleParserFactory(aVar);
            }
        }
    }

    private static final class b implements e8.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Format f60675a;

        public b(Format format) {
            this.f60675a = format;
        }

        @Override // e8.e
        public /* bridge */ /* synthetic */ List getSniffFailureDetails() {
            return super.getSniffFailureDetails();
        }

        @Override // e8.e
        public /* bridge */ /* synthetic */ e8.e getUnderlyingImplementation() {
            return super.getUnderlyingImplementation();
        }

        @Override // e8.e
        public void init(e8.g gVar) {
            io.bidmachine.media3.extractor.k kVarTrack = gVar.track(0, 3);
            gVar.seekMap(new h.b(-9223372036854775807L));
            gVar.endTracks();
            kVarTrack.format(this.f60675a.buildUpon().setSampleMimeType(MimeTypes.TEXT_UNKNOWN).setCodecs(this.f60675a.f57309o).build());
        }

        @Override // e8.e
        public int read(e8.f fVar, e8.n nVar) throws IOException {
            return fVar.skip(Integer.MAX_VALUE) == -1 ? -1 : 0;
        }

        @Override // e8.e
        public void release() {
        }

        @Override // e8.e
        public void seek(long j10, long j11) {
        }

        @Override // e8.e
        public boolean sniff(e8.f fVar) {
            return true;
        }
    }

    public p(Context context) {
        this(new b.a(context));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ z.a b(Class cls) {
        return g(cls);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ z.a c(Class cls, a.InterfaceC0832a interfaceC0832a) {
        return h(cls, interfaceC0832a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ e8.e[] d(Format format) {
        return new e8.e[]{this.f60656e.supportsFormat(format) ? new io.bidmachine.media3.extractor.text.b(this.f60656e.create(format), null) : new b(format)};
    }

    private static z e(MediaItem mediaItem, z zVar) {
        MediaItem.ClippingConfiguration clippingConfiguration = mediaItem.f57367f;
        return (clippingConfiguration.f57384b == 0 && clippingConfiguration.f57386d == Long.MIN_VALUE && !clippingConfiguration.f57388f) ? zVar : new ClippingMediaSource.b(zVar).setStartPositionUs(mediaItem.f57367f.f57384b).setEndPositionUs(mediaItem.f57367f.f57386d).setEnableInitialDiscontinuity(!mediaItem.f57367f.f57389g).setAllowDynamicClippingUpdates(mediaItem.f57367f.f57387e).setRelativeToDefaultPosition(mediaItem.f57367f.f57388f).build();
    }

    private z f(MediaItem mediaItem, z zVar) {
        Assertions.checkNotNull(mediaItem.f57363b);
        if (mediaItem.f57363b.f57449d == null) {
            return zVar;
        }
        Log.w("DMediaSourceFactory", "Playing media without ads. Configure ad support by calling setAdsLoaderProvider and setAdViewProvider.");
        return zVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static z.a g(Class cls) {
        try {
            return (z.a) cls.getConstructor(null).newInstance(null);
        } catch (Exception e10) {
            throw new IllegalStateException(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static z.a h(Class cls, a.InterfaceC0832a interfaceC0832a) {
        try {
            return (z.a) cls.getConstructor(a.InterfaceC0832a.class).newInstance(interfaceC0832a);
        } catch (Exception e10) {
            throw new IllegalStateException(e10);
        }
    }

    public p clearLocalAdInsertionComponents() {
        this.f60658g = null;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.bidmachine.media3.exoplayer.source.i0, io.bidmachine.media3.exoplayer.source.z.a
    public z createMediaSource(MediaItem mediaItem) {
        Assertions.checkNotNull(mediaItem.f57363b);
        String scheme = mediaItem.f57363b.f57446a.getScheme();
        if (scheme != null && scheme.equals(C.SSAI_SCHEME)) {
            return ((z.a) Assertions.checkNotNull(this.f60657f)).createMediaSource(mediaItem);
        }
        if (Objects.equals(mediaItem.f57363b.f57447b, "application/x-image-uri")) {
            long jMsToUs = Util.msToUs(mediaItem.f57363b.f57455j);
            coil.intercept.a.a(Assertions.checkNotNull(null));
            return new t.b(jMsToUs, null).createMediaSource(mediaItem);
        }
        MediaItem.LocalConfiguration localConfiguration = mediaItem.f57363b;
        int iInferContentTypeForUriAndMimeType = Util.inferContentTypeForUriAndMimeType(localConfiguration.f57446a, localConfiguration.f57447b);
        if (mediaItem.f57363b.f57455j != -9223372036854775807L) {
            this.f60654c.setJpegExtractorFlags(1);
        }
        try {
            z.a mediaSourceFactory = this.f60654c.getMediaSourceFactory(iInferContentTypeForUriAndMimeType);
            MediaItem.LiveConfiguration.a aVarBuildUpon = mediaItem.f57365d.buildUpon();
            if (mediaItem.f57365d.f57428a == -9223372036854775807L) {
                aVarBuildUpon.setTargetOffsetMs(this.f60660i);
            }
            if (mediaItem.f57365d.f57431d == -3.4028235E38f) {
                aVarBuildUpon.setMinPlaybackSpeed(this.f60663l);
            }
            if (mediaItem.f57365d.f57432e == -3.4028235E38f) {
                aVarBuildUpon.setMaxPlaybackSpeed(this.f60664m);
            }
            if (mediaItem.f57365d.f57429b == -9223372036854775807L) {
                aVarBuildUpon.setMinOffsetMs(this.f60661j);
            }
            if (mediaItem.f57365d.f57430c == -9223372036854775807L) {
                aVarBuildUpon.setMaxOffsetMs(this.f60662k);
            }
            MediaItem.LiveConfiguration liveConfigurationBuild = aVarBuildUpon.build();
            if (!liveConfigurationBuild.equals(mediaItem.f57365d)) {
                mediaItem = mediaItem.buildUpon().setLiveConfiguration(liveConfigurationBuild).build();
            }
            z zVarCreateMediaSource = mediaSourceFactory.createMediaSource(mediaItem);
            ImmutableList immutableList = ((MediaItem.LocalConfiguration) Util.castNonNull(mediaItem.f57363b)).f57452g;
            if (!immutableList.isEmpty()) {
                z[] zVarArr = new z[immutableList.size() + 1];
                zVarArr[0] = zVarCreateMediaSource;
                for (int i10 = 0; i10 < immutableList.size(); i10++) {
                    if (this.f60665n) {
                        final Format formatBuild = new Format.b().setSampleMimeType(((MediaItem.SubtitleConfiguration) immutableList.get(i10)).f57474b).setLanguage(((MediaItem.SubtitleConfiguration) immutableList.get(i10)).f57475c).setSelectionFlags(((MediaItem.SubtitleConfiguration) immutableList.get(i10)).f57476d).setRoleFlags(((MediaItem.SubtitleConfiguration) immutableList.get(i10)).f57477e).setLabel(((MediaItem.SubtitleConfiguration) immutableList.get(i10)).f57478f).setId(((MediaItem.SubtitleConfiguration) immutableList.get(i10)).f57479g).build();
                        r0.b bVar = new r0.b(this.f60655d, new e8.i() { // from class: io.bidmachine.media3.exoplayer.source.j
                            @Override // e8.i
                            public final e8.e[] createExtractors() {
                                return this.f60625b.d(formatBuild);
                            }
                        });
                        if (this.f60656e.supportsFormat(formatBuild)) {
                            formatBuild = formatBuild.buildUpon().setSampleMimeType("application/x-media3-cues").setCodecs(formatBuild.f57309o).setCueReplacementBehavior(this.f60656e.getCueReplacementBehavior(formatBuild)).build();
                        }
                        r0.b bVarC = bVar.c(0, formatBuild);
                        io.bidmachine.media3.exoplayer.upstream.d dVar = this.f60659h;
                        if (dVar != null) {
                            bVarC.setLoadErrorHandlingPolicy(dVar);
                        }
                        zVarArr[i10 + 1] = bVarC.createMediaSource(MediaItem.fromUri(((MediaItem.SubtitleConfiguration) immutableList.get(i10)).f57473a.toString()));
                    } else {
                        b1.b bVar2 = new b1.b(this.f60655d);
                        io.bidmachine.media3.exoplayer.upstream.d dVar2 = this.f60659h;
                        if (dVar2 != null) {
                            bVar2.setLoadErrorHandlingPolicy(dVar2);
                        }
                        zVarArr[i10 + 1] = bVar2.createMediaSource((MediaItem.SubtitleConfiguration) immutableList.get(i10), -9223372036854775807L);
                    }
                }
                zVarCreateMediaSource = new MergingMediaSource(zVarArr);
            }
            return f(mediaItem, e(mediaItem, zVarCreateMediaSource));
        } catch (ClassNotFoundException e10) {
            throw new IllegalStateException(e10);
        }
    }

    @Override // io.bidmachine.media3.exoplayer.source.i0, io.bidmachine.media3.exoplayer.source.z.a
    public int[] getSupportedTypes() {
        return this.f60654c.getSupportedTypes();
    }

    @Deprecated
    public p setAdViewProvider(@Nullable io.bidmachine.media3.common.b bVar) {
        this.f60658g = bVar;
        return this;
    }

    public p setDataSourceFactory(a.InterfaceC0832a interfaceC0832a) {
        this.f60655d = interfaceC0832a;
        this.f60654c.setDataSourceFactory(interfaceC0832a);
        return this;
    }

    public p setExternalImageLoader(@Nullable r rVar) {
        return this;
    }

    public p setLiveMaxOffsetMs(long j10) {
        this.f60662k = j10;
        return this;
    }

    public p setLiveMaxSpeed(float f10) {
        this.f60664m = f10;
        return this;
    }

    public p setLiveMinOffsetMs(long j10) {
        this.f60661j = j10;
        return this;
    }

    public p setLiveMinSpeed(float f10) {
        this.f60663l = f10;
        return this;
    }

    public p setLiveTargetOffsetMs(long j10) {
        this.f60660i = j10;
        return this;
    }

    public p setLocalAdInsertionComponents(z7.a aVar, io.bidmachine.media3.common.b bVar) {
        coil.intercept.a.a(Assertions.checkNotNull(aVar));
        this.f60658g = (io.bidmachine.media3.common.b) Assertions.checkNotNull(bVar);
        return this;
    }

    public p setServerSideAdInsertionMediaSourceFactory(@Nullable z.a aVar) {
        this.f60657f = aVar;
        return this;
    }

    public p(Context context, e8.i iVar) {
        this(new b.a(context), iVar);
    }

    @Override // io.bidmachine.media3.exoplayer.source.i0, io.bidmachine.media3.exoplayer.source.z.a
    @Deprecated
    public p experimentalParseSubtitlesDuringExtraction(boolean z10) {
        this.f60665n = z10;
        this.f60654c.setParseSubtitlesDuringExtraction(z10);
        return this;
    }

    @Override // io.bidmachine.media3.exoplayer.source.i0, io.bidmachine.media3.exoplayer.source.z.a
    public p experimentalSetCodecsToParseWithinGopSampleDependencies(int i10) {
        this.f60654c.setCodecsToParseWithinGopSampleDependencies(i10);
        return this;
    }

    @Override // io.bidmachine.media3.exoplayer.source.i0, io.bidmachine.media3.exoplayer.source.z.a
    public p setCmcdConfigurationFactory(c.a aVar) {
        a aVar2 = this.f60654c;
        coil.intercept.a.a(Assertions.checkNotNull(aVar));
        aVar2.setCmcdConfigurationFactory(null);
        return this;
    }

    @Override // io.bidmachine.media3.exoplayer.source.i0, io.bidmachine.media3.exoplayer.source.z.a
    public p setDrmSessionManagerProvider(io.bidmachine.media3.exoplayer.drm.s sVar) {
        this.f60654c.setDrmSessionManagerProvider((io.bidmachine.media3.exoplayer.drm.s) Assertions.checkNotNull(sVar, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior."));
        return this;
    }

    @Override // io.bidmachine.media3.exoplayer.source.i0, io.bidmachine.media3.exoplayer.source.z.a
    public p setLoadErrorHandlingPolicy(io.bidmachine.media3.exoplayer.upstream.d dVar) {
        this.f60659h = (io.bidmachine.media3.exoplayer.upstream.d) Assertions.checkNotNull(dVar, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
        this.f60654c.setLoadErrorHandlingPolicy(dVar);
        return this;
    }

    @Override // io.bidmachine.media3.exoplayer.source.i0, io.bidmachine.media3.exoplayer.source.z.a
    public p setSubtitleParserFactory(SubtitleParser.a aVar) {
        this.f60656e = (SubtitleParser.a) Assertions.checkNotNull(aVar);
        this.f60654c.setSubtitleParserFactory(aVar);
        return this;
    }

    public p(a.InterfaceC0832a interfaceC0832a) {
        this(interfaceC0832a, new e8.d());
    }

    public p(a.InterfaceC0832a interfaceC0832a, e8.i iVar) {
        this.f60655d = interfaceC0832a;
        io.bidmachine.media3.extractor.text.a aVar = new io.bidmachine.media3.extractor.text.a();
        this.f60656e = aVar;
        a aVar2 = new a(iVar, aVar);
        this.f60654c = aVar2;
        aVar2.setDataSourceFactory(interfaceC0832a);
        this.f60660i = -9223372036854775807L;
        this.f60661j = -9223372036854775807L;
        this.f60662k = -9223372036854775807L;
        this.f60663l = -3.4028235E38f;
        this.f60664m = -3.4028235E38f;
        this.f60665n = true;
    }

    @Deprecated
    public p setAdsLoaderProvider(@Nullable z7.a aVar) {
        return this;
    }
}
