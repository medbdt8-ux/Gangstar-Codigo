package com.google.android.exoplayer2.source;

import android.content.Context;
import androidx.annotation.Nullable;
import androidx.media3.common.C;
import androidx.media3.common.MimeTypes;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.extractor.g;
import com.google.android.exoplayer2.source.m0;
import com.google.android.exoplayer2.source.v0;
import com.google.android.exoplayer2.source.w;
import com.google.android.exoplayer2.upstream.c;
import com.google.android.exoplayer2.upstream.d;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import com.google.common.primitives.Ints;
import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public final class o implements e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f23833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c.a f23834b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private w.a f23835c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.exoplayer2.ui.b f23836d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.exoplayer2.upstream.i f23837e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f23838f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f23839g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f23840h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f23841i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f23842j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f23843k;

    /* JADX INFO: Access modifiers changed from: private */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final l2.j f23844a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map f23845b = new HashMap();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Set f23846c = new HashSet();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Map f23847d = new HashMap();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private c.a f23848e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private com.google.android.exoplayer2.drm.r f23849f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private com.google.android.exoplayer2.upstream.i f23850g;

        public a(l2.j jVar) {
            this.f23844a = jVar;
        }

        private void f() {
            l(0);
            l(1);
            l(2);
            l(3);
            l(4);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ w.a k(c.a aVar) {
            return new m0.b(aVar, this.f23844a);
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x0086  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private com.google.common.base.k l(int r5) {
            /*
                r4 = this;
                java.util.Map r0 = r4.f23845b
                java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
                boolean r0 = r0.containsKey(r1)
                if (r0 == 0) goto L19
                java.util.Map r0 = r4.f23845b
                java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
                java.lang.Object r5 = r0.get(r5)
                com.google.common.base.k r5 = (com.google.common.base.k) r5
                return r5
            L19:
                com.google.android.exoplayer2.upstream.c$a r0 = r4.f23848e
                java.lang.Object r0 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
                com.google.android.exoplayer2.upstream.c$a r0 = (com.google.android.exoplayer2.upstream.c.a) r0
                java.lang.Class<com.google.android.exoplayer2.source.w$a> r1 = com.google.android.exoplayer2.source.w.a.class
                r2 = 0
                if (r5 == 0) goto L6b
                r3 = 1
                if (r5 == r3) goto L5b
                r3 = 2
                if (r5 == r3) goto L4a
                r3 = 3
                if (r5 == r3) goto L3a
                r1 = 4
                if (r5 == r1) goto L33
                goto L7b
            L33:
                com.google.android.exoplayer2.source.n r1 = new com.google.android.exoplayer2.source.n     // Catch: java.lang.ClassNotFoundException -> L7b
                r1.<init>()     // Catch: java.lang.ClassNotFoundException -> L7b
            L38:
                r2 = r1
                goto L7b
            L3a:
                java.lang.String r0 = "com.google.android.exoplayer2.source.rtsp.RtspMediaSource$Factory"
                java.lang.Class r0 = java.lang.Class.forName(r0)     // Catch: java.lang.ClassNotFoundException -> L7b
                java.lang.Class r0 = r0.asSubclass(r1)     // Catch: java.lang.ClassNotFoundException -> L7b
                com.google.android.exoplayer2.source.m r1 = new com.google.android.exoplayer2.source.m     // Catch: java.lang.ClassNotFoundException -> L7b
                r1.<init>()     // Catch: java.lang.ClassNotFoundException -> L7b
                goto L38
            L4a:
                java.lang.String r3 = "com.google.android.exoplayer2.source.hls.HlsMediaSource$Factory"
                java.lang.Class r3 = java.lang.Class.forName(r3)     // Catch: java.lang.ClassNotFoundException -> L7b
                java.lang.Class r1 = r3.asSubclass(r1)     // Catch: java.lang.ClassNotFoundException -> L7b
                com.google.android.exoplayer2.source.l r3 = new com.google.android.exoplayer2.source.l     // Catch: java.lang.ClassNotFoundException -> L7b
                r3.<init>()     // Catch: java.lang.ClassNotFoundException -> L7b
            L59:
                r2 = r3
                goto L7b
            L5b:
                java.lang.String r3 = "com.google.android.exoplayer2.source.smoothstreaming.SsMediaSource$Factory"
                java.lang.Class r3 = java.lang.Class.forName(r3)     // Catch: java.lang.ClassNotFoundException -> L7b
                java.lang.Class r1 = r3.asSubclass(r1)     // Catch: java.lang.ClassNotFoundException -> L7b
                com.google.android.exoplayer2.source.k r3 = new com.google.android.exoplayer2.source.k     // Catch: java.lang.ClassNotFoundException -> L7b
                r3.<init>()     // Catch: java.lang.ClassNotFoundException -> L7b
                goto L59
            L6b:
                java.lang.String r3 = "com.google.android.exoplayer2.source.dash.DashMediaSource$Factory"
                java.lang.Class r3 = java.lang.Class.forName(r3)     // Catch: java.lang.ClassNotFoundException -> L7b
                java.lang.Class r1 = r3.asSubclass(r1)     // Catch: java.lang.ClassNotFoundException -> L7b
                com.google.android.exoplayer2.source.j r3 = new com.google.android.exoplayer2.source.j     // Catch: java.lang.ClassNotFoundException -> L7b
                r3.<init>()     // Catch: java.lang.ClassNotFoundException -> L7b
                goto L59
            L7b:
                java.util.Map r0 = r4.f23845b
                java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
                r0.put(r1, r2)
                if (r2 == 0) goto L8f
                java.util.Set r0 = r4.f23846c
                java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
                r0.add(r5)
            L8f:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.o.a.l(int):com.google.common.base.k");
        }

        @Nullable
        public w.a getMediaSourceFactory(int i10) {
            w.a aVar = (w.a) this.f23847d.get(Integer.valueOf(i10));
            if (aVar != null) {
                return aVar;
            }
            com.google.common.base.k kVarL = l(i10);
            if (kVarL == null) {
                return null;
            }
            w.a aVar2 = (w.a) kVarL.get();
            com.google.android.exoplayer2.drm.r rVar = this.f23849f;
            if (rVar != null) {
                aVar2.setDrmSessionManagerProvider(rVar);
            }
            com.google.android.exoplayer2.upstream.i iVar = this.f23850g;
            if (iVar != null) {
                aVar2.setLoadErrorHandlingPolicy(iVar);
            }
            this.f23847d.put(Integer.valueOf(i10), aVar2);
            return aVar2;
        }

        public int[] getSupportedTypes() {
            f();
            return Ints.toArray(this.f23846c);
        }

        public void setDataSourceFactory(c.a aVar) {
            if (aVar != this.f23848e) {
                this.f23848e = aVar;
                this.f23845b.clear();
                this.f23847d.clear();
            }
        }

        public void setDrmSessionManagerProvider(com.google.android.exoplayer2.drm.r rVar) {
            this.f23849f = rVar;
            Iterator it = this.f23847d.values().iterator();
            while (it.hasNext()) {
                ((w.a) it.next()).setDrmSessionManagerProvider(rVar);
            }
        }

        public void setLoadErrorHandlingPolicy(com.google.android.exoplayer2.upstream.i iVar) {
            this.f23850g = iVar;
            Iterator it = this.f23847d.values().iterator();
            while (it.hasNext()) {
                ((w.a) it.next()).setLoadErrorHandlingPolicy(iVar);
            }
        }
    }

    private static final class b implements l2.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Format f23851a;

        public b(Format format) {
            this.f23851a = format;
        }

        @Override // l2.f
        public void init(l2.h hVar) {
            com.google.android.exoplayer2.extractor.h hVarTrack = hVar.track(0, 3);
            hVar.seekMap(new g.b(-9223372036854775807L));
            hVar.endTracks();
            hVarTrack.format(this.f23851a.buildUpon().setSampleMimeType(MimeTypes.TEXT_UNKNOWN).setCodecs(this.f23851a.f21098m).build());
        }

        @Override // l2.f
        public int read(l2.g gVar, l2.n nVar) throws IOException {
            return gVar.skip(Integer.MAX_VALUE) == -1 ? -1 : 0;
        }

        @Override // l2.f
        public void release() {
        }

        @Override // l2.f
        public void seek(long j10, long j11) {
        }

        @Override // l2.f
        public boolean sniff(l2.g gVar) {
            return true;
        }
    }

    public o(Context context) {
        this(new d.a(context));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ w.a b(Class cls) {
        return g(cls);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ w.a c(Class cls, c.a aVar) {
        return h(cls, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ l2.f[] d(Format format) {
        z2.k kVar = z2.k.f83510a;
        return new l2.f[]{kVar.supportsFormat(format) ? new z2.l(kVar.createDecoder(format), format) : new b(format)};
    }

    private static w e(MediaItem mediaItem, w wVar) {
        MediaItem.d dVar = mediaItem.f21145g;
        if (dVar.f21167a == 0 && dVar.f21168b == Long.MIN_VALUE && !dVar.f21170e) {
            return wVar;
        }
        long jMsToUs = Util.msToUs(mediaItem.f21145g.f21167a);
        long jMsToUs2 = Util.msToUs(mediaItem.f21145g.f21168b);
        MediaItem.d dVar2 = mediaItem.f21145g;
        return new ClippingMediaSource(wVar, jMsToUs, jMsToUs2, !dVar2.f21171f, dVar2.f21169c, dVar2.f21170e);
    }

    private w f(MediaItem mediaItem, w wVar) {
        Assertions.checkNotNull(mediaItem.f21141b);
        if (mediaItem.f21141b.f21212d == null) {
            return wVar;
        }
        Log.w("DMediaSourceFactory", "Playing media without ads. Configure ad support by calling setAdsLoaderProvider and setAdViewProvider.");
        return wVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static w.a g(Class cls) {
        try {
            return (w.a) cls.getConstructor(null).newInstance(null);
        } catch (Exception e10) {
            throw new IllegalStateException(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static w.a h(Class cls, c.a aVar) {
        try {
            return (w.a) cls.getConstructor(c.a.class).newInstance(aVar);
        } catch (Exception e10) {
            throw new IllegalStateException(e10);
        }
    }

    public o clearLocalAdInsertionComponents() {
        this.f23836d = null;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.exoplayer2.source.e0, com.google.android.exoplayer2.source.w.a
    public w createMediaSource(MediaItem mediaItem) {
        Assertions.checkNotNull(mediaItem.f21141b);
        String scheme = mediaItem.f21141b.f21209a.getScheme();
        if (scheme != null && scheme.equals(C.SSAI_SCHEME)) {
            return ((w.a) Assertions.checkNotNull(this.f23835c)).createMediaSource(mediaItem);
        }
        MediaItem.h hVar = mediaItem.f21141b;
        int iInferContentTypeForUriAndMimeType = Util.inferContentTypeForUriAndMimeType(hVar.f21209a, hVar.f21210b);
        w.a mediaSourceFactory = this.f23833a.getMediaSourceFactory(iInferContentTypeForUriAndMimeType);
        Assertions.checkStateNotNull(mediaSourceFactory, "No suitable media source factory found for content type: " + iInferContentTypeForUriAndMimeType);
        MediaItem.g.a aVarBuildUpon = mediaItem.f21143e.buildUpon();
        if (mediaItem.f21143e.f21199a == -9223372036854775807L) {
            aVarBuildUpon.setTargetOffsetMs(this.f23838f);
        }
        if (mediaItem.f21143e.f21202e == -3.4028235E38f) {
            aVarBuildUpon.setMinPlaybackSpeed(this.f23841i);
        }
        if (mediaItem.f21143e.f21203f == -3.4028235E38f) {
            aVarBuildUpon.setMaxPlaybackSpeed(this.f23842j);
        }
        if (mediaItem.f21143e.f21200b == -9223372036854775807L) {
            aVarBuildUpon.setMinOffsetMs(this.f23839g);
        }
        if (mediaItem.f21143e.f21201c == -9223372036854775807L) {
            aVarBuildUpon.setMaxOffsetMs(this.f23840h);
        }
        MediaItem.g gVarBuild = aVarBuildUpon.build();
        if (!gVarBuild.equals(mediaItem.f21143e)) {
            mediaItem = mediaItem.buildUpon().setLiveConfiguration(gVarBuild).build();
        }
        w wVarCreateMediaSource = mediaSourceFactory.createMediaSource(mediaItem);
        ImmutableList immutableList = ((MediaItem.h) Util.castNonNull(mediaItem.f21141b)).f21215g;
        if (!immutableList.isEmpty()) {
            w[] wVarArr = new w[immutableList.size() + 1];
            wVarArr[0] = wVarCreateMediaSource;
            for (int i10 = 0; i10 < immutableList.size(); i10++) {
                if (this.f23843k) {
                    final Format formatBuild = new Format.b().setSampleMimeType(((MediaItem.l) immutableList.get(i10)).f21227b).setLanguage(((MediaItem.l) immutableList.get(i10)).f21228c).setSelectionFlags(((MediaItem.l) immutableList.get(i10)).f21229d).setRoleFlags(((MediaItem.l) immutableList.get(i10)).f21230e).setLabel(((MediaItem.l) immutableList.get(i10)).f21231f).setId(((MediaItem.l) immutableList.get(i10)).f21232g).build();
                    m0.b bVar = new m0.b(this.f23834b, new l2.j() { // from class: com.google.android.exoplayer2.source.i
                        @Override // l2.j
                        public final l2.f[] createExtractors() {
                            return o.d(formatBuild);
                        }
                    });
                    com.google.android.exoplayer2.upstream.i iVar = this.f23837e;
                    if (iVar != null) {
                        bVar.setLoadErrorHandlingPolicy(iVar);
                    }
                    wVarArr[i10 + 1] = bVar.createMediaSource(MediaItem.fromUri(((MediaItem.l) immutableList.get(i10)).f21226a.toString()));
                } else {
                    v0.b bVar2 = new v0.b(this.f23834b);
                    com.google.android.exoplayer2.upstream.i iVar2 = this.f23837e;
                    if (iVar2 != null) {
                        bVar2.setLoadErrorHandlingPolicy(iVar2);
                    }
                    wVarArr[i10 + 1] = bVar2.createMediaSource((MediaItem.l) immutableList.get(i10), -9223372036854775807L);
                }
            }
            wVarCreateMediaSource = new MergingMediaSource(wVarArr);
        }
        return f(mediaItem, e(mediaItem, wVarCreateMediaSource));
    }

    public o experimentalUseProgressiveMediaSourceForSubtitles(boolean z10) {
        this.f23843k = z10;
        return this;
    }

    @Override // com.google.android.exoplayer2.source.e0, com.google.android.exoplayer2.source.w.a
    public int[] getSupportedTypes() {
        return this.f23833a.getSupportedTypes();
    }

    @Deprecated
    public o setAdViewProvider(@Nullable com.google.android.exoplayer2.ui.b bVar) {
        this.f23836d = bVar;
        return this;
    }

    public o setDataSourceFactory(c.a aVar) {
        this.f23834b = aVar;
        this.f23833a.setDataSourceFactory(aVar);
        return this;
    }

    public o setLiveMaxOffsetMs(long j10) {
        this.f23840h = j10;
        return this;
    }

    public o setLiveMaxSpeed(float f10) {
        this.f23842j = f10;
        return this;
    }

    public o setLiveMinOffsetMs(long j10) {
        this.f23839g = j10;
        return this;
    }

    public o setLiveMinSpeed(float f10) {
        this.f23841i = f10;
        return this;
    }

    public o setLiveTargetOffsetMs(long j10) {
        this.f23838f = j10;
        return this;
    }

    public o setLocalAdInsertionComponents(x2.c cVar, com.google.android.exoplayer2.ui.b bVar) {
        coil.intercept.a.a(Assertions.checkNotNull(cVar));
        this.f23836d = (com.google.android.exoplayer2.ui.b) Assertions.checkNotNull(bVar);
        return this;
    }

    public o setServerSideAdInsertionMediaSourceFactory(@Nullable w.a aVar) {
        this.f23835c = aVar;
        return this;
    }

    public o(Context context, l2.j jVar) {
        this(new d.a(context), jVar);
    }

    @Override // com.google.android.exoplayer2.source.e0, com.google.android.exoplayer2.source.w.a
    public o setDrmSessionManagerProvider(com.google.android.exoplayer2.drm.r rVar) {
        this.f23833a.setDrmSessionManagerProvider((com.google.android.exoplayer2.drm.r) Assertions.checkNotNull(rVar, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior."));
        return this;
    }

    @Override // com.google.android.exoplayer2.source.e0, com.google.android.exoplayer2.source.w.a
    public o setLoadErrorHandlingPolicy(com.google.android.exoplayer2.upstream.i iVar) {
        this.f23837e = (com.google.android.exoplayer2.upstream.i) Assertions.checkNotNull(iVar, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
        this.f23833a.setLoadErrorHandlingPolicy(iVar);
        return this;
    }

    public o(c.a aVar) {
        this(aVar, new l2.d());
    }

    public o(c.a aVar, l2.j jVar) {
        this.f23834b = aVar;
        a aVar2 = new a(jVar);
        this.f23833a = aVar2;
        aVar2.setDataSourceFactory(aVar);
        this.f23838f = -9223372036854775807L;
        this.f23839g = -9223372036854775807L;
        this.f23840h = -9223372036854775807L;
        this.f23841i = -3.4028235E38f;
        this.f23842j = -3.4028235E38f;
    }

    @Deprecated
    public o setAdsLoaderProvider(@Nullable x2.c cVar) {
        return this;
    }
}
