package io.odeeo.internal.c0;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.Nullable;
import androidx.media3.common.MimeTypes;
import io.odeeo.internal.c0.a0;
import io.odeeo.internal.c0.i0;
import io.odeeo.internal.d.t;
import io.odeeo.internal.d.z;
import io.odeeo.internal.i.v;
import io.odeeo.internal.r0.i;
import io.odeeo.internal.r0.p;
import io.odeeo.internal.r0.t;
import io.odeeo.internal.w0.h1;
import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes10.dex */
public final class j implements v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i.a f70585b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f70586c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public a f70587d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public io.odeeo.internal.q0.a f70588e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public io.odeeo.internal.r0.v f70589f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f70590g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f70591h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f70592i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f70593j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f70594k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f70595l;

    public interface a {
        @Nullable
        io.odeeo.internal.d0.b getAdsLoader(z.b bVar);
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final i.a f70596a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final io.odeeo.internal.i.l f70597b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Map<Integer, io.odeeo.internal.v0.b0<v>> f70598c = new HashMap();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Set<Integer> f70599d = new HashSet();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Map<Integer, v> f70600e = new HashMap();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @Nullable
        public t.b f70601f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @Nullable
        public String f70602g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @Nullable
        public io.odeeo.internal.h.h f70603h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @Nullable
        public io.odeeo.internal.h.i f70604i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @Nullable
        public io.odeeo.internal.r0.v f70605j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @Nullable
        public List<Object> f70606k;

        public b(i.a aVar, io.odeeo.internal.i.l lVar) {
            this.f70596a = aVar;
            this.f70597b = lVar;
        }

        @Nullable
        public v getMediaSourceFactory(int i10) {
            v vVar = this.f70600e.get(Integer.valueOf(i10));
            if (vVar != null) {
                return vVar;
            }
            io.odeeo.internal.v0.b0<v> b0VarA = a(i10);
            if (b0VarA == null) {
                return null;
            }
            v vVar2 = b0VarA.get();
            t.b bVar = this.f70601f;
            if (bVar != null) {
                vVar2.setDrmHttpDataSourceFactory(bVar);
            }
            String str = this.f70602g;
            if (str != null) {
                vVar2.setDrmUserAgent(str);
            }
            io.odeeo.internal.h.h hVar = this.f70603h;
            if (hVar != null) {
                vVar2.setDrmSessionManager(hVar);
            }
            io.odeeo.internal.h.i iVar = this.f70604i;
            if (iVar != null) {
                vVar2.setDrmSessionManagerProvider(iVar);
            }
            io.odeeo.internal.r0.v vVar3 = this.f70605j;
            if (vVar3 != null) {
                vVar2.setLoadErrorHandlingPolicy(vVar3);
            }
            List<Object> list = this.f70606k;
            if (list != null) {
                vVar2.setStreamKeys(list);
            }
            this.f70600e.put(Integer.valueOf(i10), vVar2);
            return vVar2;
        }

        public int[] getSupportedTypes() {
            a();
            return io.odeeo.internal.y0.d.toArray(this.f70599d);
        }

        public void setDrmHttpDataSourceFactory(@Nullable t.b bVar) {
            this.f70601f = bVar;
            Iterator<v> it = this.f70600e.values().iterator();
            while (it.hasNext()) {
                it.next().setDrmHttpDataSourceFactory(bVar);
            }
        }

        public void setDrmSessionManager(@Nullable io.odeeo.internal.h.h hVar) {
            this.f70603h = hVar;
            Iterator<v> it = this.f70600e.values().iterator();
            while (it.hasNext()) {
                it.next().setDrmSessionManager(hVar);
            }
        }

        public void setDrmSessionManagerProvider(@Nullable io.odeeo.internal.h.i iVar) {
            this.f70604i = iVar;
            Iterator<v> it = this.f70600e.values().iterator();
            while (it.hasNext()) {
                it.next().setDrmSessionManagerProvider(iVar);
            }
        }

        public void setDrmUserAgent(@Nullable String str) {
            this.f70602g = str;
            Iterator<v> it = this.f70600e.values().iterator();
            while (it.hasNext()) {
                it.next().setDrmUserAgent(str);
            }
        }

        public void setLoadErrorHandlingPolicy(@Nullable io.odeeo.internal.r0.v vVar) {
            this.f70605j = vVar;
            Iterator<v> it = this.f70600e.values().iterator();
            while (it.hasNext()) {
                it.next().setLoadErrorHandlingPolicy(vVar);
            }
        }

        public void setStreamKeys(@Nullable List<Object> list) {
            this.f70606k = list;
            Iterator<v> it = this.f70600e.values().iterator();
            while (it.hasNext()) {
                it.next().setStreamKeys(list);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ v b(Class cls) {
            return j.b((Class<? extends v>) cls, this.f70596a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ v c(Class cls) {
            return j.b((Class<? extends v>) cls, this.f70596a);
        }

        public final void a() {
            a(0);
            a(1);
            a(2);
            a(3);
            a(4);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ v b() {
            return new a0.b(this.f70596a, this.f70597b);
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x007d  */
        @androidx.annotation.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final io.odeeo.internal.v0.b0<io.odeeo.internal.c0.v> a(int r4) {
            /*
                r3 = this;
                java.util.Map<java.lang.Integer, io.odeeo.internal.v0.b0<io.odeeo.internal.c0.v>> r0 = r3.f70598c
                java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
                boolean r0 = r0.containsKey(r1)
                if (r0 == 0) goto L19
                java.util.Map<java.lang.Integer, io.odeeo.internal.v0.b0<io.odeeo.internal.c0.v>> r0 = r3.f70598c
                java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
                java.lang.Object r4 = r0.get(r4)
                io.odeeo.internal.v0.b0 r4 = (io.odeeo.internal.v0.b0) r4
                return r4
            L19:
                java.lang.Class<io.odeeo.internal.c0.v> r0 = io.odeeo.internal.c0.v.class
                if (r4 == 0) goto L61
                r1 = 1
                if (r4 == r1) goto L51
                r1 = 2
                if (r4 == r1) goto L41
                r1 = 3
                if (r4 == r1) goto L30
                r0 = 4
                if (r4 == r0) goto L2a
                goto L71
            L2a:
                ya.g r0 = new ya.g     // Catch: java.lang.ClassNotFoundException -> L71
                r0.<init>()     // Catch: java.lang.ClassNotFoundException -> L71
                goto L72
            L30:
                java.lang.String r1 = "com.google.android.exoplayer2.source.rtsp.RtspMediaSource$Factory"
                java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch: java.lang.ClassNotFoundException -> L71
                java.lang.Class r0 = r1.asSubclass(r0)     // Catch: java.lang.ClassNotFoundException -> L71
                ya.h r1 = new ya.h     // Catch: java.lang.ClassNotFoundException -> L71
                r1.<init>()     // Catch: java.lang.ClassNotFoundException -> L71
            L3f:
                r0 = r1
                goto L72
            L41:
                java.lang.String r1 = "com.google.android.exoplayer2.source.hls.HlsMediaSource$Factory"
                java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch: java.lang.ClassNotFoundException -> L71
                java.lang.Class r0 = r1.asSubclass(r0)     // Catch: java.lang.ClassNotFoundException -> L71
                ya.i r1 = new ya.i     // Catch: java.lang.ClassNotFoundException -> L71
                r1.<init>()     // Catch: java.lang.ClassNotFoundException -> L71
                goto L3f
            L51:
                java.lang.String r1 = "com.google.android.exoplayer2.source.smoothstreaming.SsMediaSource$Factory"
                java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch: java.lang.ClassNotFoundException -> L71
                java.lang.Class r0 = r1.asSubclass(r0)     // Catch: java.lang.ClassNotFoundException -> L71
                ya.j r1 = new ya.j     // Catch: java.lang.ClassNotFoundException -> L71
                r1.<init>()     // Catch: java.lang.ClassNotFoundException -> L71
                goto L3f
            L61:
                java.lang.String r1 = "com.google.android.exoplayer2.source.dash.DashMediaSource$Factory"
                java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch: java.lang.ClassNotFoundException -> L71
                java.lang.Class r0 = r1.asSubclass(r0)     // Catch: java.lang.ClassNotFoundException -> L71
                ya.k r1 = new ya.k     // Catch: java.lang.ClassNotFoundException -> L71
                r1.<init>()     // Catch: java.lang.ClassNotFoundException -> L71
                goto L3f
            L71:
                r0 = 0
            L72:
                java.util.Map<java.lang.Integer, io.odeeo.internal.v0.b0<io.odeeo.internal.c0.v>> r1 = r3.f70598c
                java.lang.Integer r2 = java.lang.Integer.valueOf(r4)
                r1.put(r2, r0)
                if (r0 == 0) goto L86
                java.util.Set<java.lang.Integer> r1 = r3.f70599d
                java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
                r1.add(r4)
            L86:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.c0.j.b.a(int):io.odeeo.internal.v0.b0");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ v a(Class cls) {
            return j.b((Class<? extends v>) cls, this.f70596a);
        }
    }

    public static final class c implements io.odeeo.internal.i.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final io.odeeo.internal.d.t f70607a;

        public c(io.odeeo.internal.d.t tVar) {
            this.f70607a = tVar;
        }

        @Override // io.odeeo.internal.i.h
        public void init(io.odeeo.internal.i.j jVar) {
            io.odeeo.internal.i.x xVarTrack = jVar.track(0, 3);
            jVar.seekMap(new v.b(-9223372036854775807L));
            jVar.endTracks();
            xVarTrack.format(this.f70607a.buildUpon().setSampleMimeType(MimeTypes.TEXT_UNKNOWN).setCodecs(this.f70607a.f71248l).build());
        }

        @Override // io.odeeo.internal.i.h
        public int read(io.odeeo.internal.i.i iVar, io.odeeo.internal.i.u uVar) throws IOException {
            return iVar.skip(Integer.MAX_VALUE) == -1 ? -1 : 0;
        }

        @Override // io.odeeo.internal.i.h
        public void release() {
        }

        @Override // io.odeeo.internal.i.h
        public void seek(long j10, long j11) {
        }

        @Override // io.odeeo.internal.i.h
        public boolean sniff(io.odeeo.internal.i.i iVar) {
            return true;
        }
    }

    public j(Context context) {
        this(new p.a(context));
    }

    public final t b(io.odeeo.internal.d.z zVar, t tVar) {
        io.odeeo.internal.s0.a.checkNotNull(zVar.f71387b);
        z.b bVar = zVar.f71387b.f71456d;
        if (bVar == null) {
            return tVar;
        }
        a aVar = this.f70587d;
        io.odeeo.internal.q0.a aVar2 = this.f70588e;
        if (aVar == null || aVar2 == null) {
            io.odeeo.internal.s0.p.w("DefaultMediaSourceFactory", "Playing media without ads. Configure ad support by calling setAdsLoaderProvider and setAdViewProvider.");
            return tVar;
        }
        io.odeeo.internal.d0.b adsLoader = aVar.getAdsLoader(bVar);
        if (adsLoader == null) {
            io.odeeo.internal.s0.p.w("DefaultMediaSourceFactory", "Playing media without ads, as no AdsLoader was provided.");
            return tVar;
        }
        io.odeeo.internal.r0.m mVar = new io.odeeo.internal.r0.m(bVar.f71393a);
        Object obj = bVar.f71394b;
        return new io.odeeo.internal.d0.c(tVar, mVar, obj != null ? obj : h1.of((Uri) zVar.f71386a, zVar.f71387b.f71453a, bVar.f71393a), this, adsLoader, aVar2);
    }

    @Override // io.odeeo.internal.c0.v
    @Deprecated
    public /* bridge */ /* synthetic */ t createMediaSource(Uri uri) {
        return super.createMediaSource(uri);
    }

    public j experimentalUseProgressiveMediaSourceForSubtitles(boolean z10) {
        this.f70595l = z10;
        return this;
    }

    @Override // io.odeeo.internal.c0.v
    public int[] getSupportedTypes() {
        return this.f70586c.getSupportedTypes();
    }

    public j setAdViewProvider(@Nullable io.odeeo.internal.q0.a aVar) {
        this.f70588e = aVar;
        return this;
    }

    public j setAdsLoaderProvider(@Nullable a aVar) {
        this.f70587d = aVar;
        return this;
    }

    public j setLiveMaxOffsetMs(long j10) {
        this.f70592i = j10;
        return this;
    }

    public j setLiveMaxSpeed(float f10) {
        this.f70594k = f10;
        return this;
    }

    public j setLiveMinOffsetMs(long j10) {
        this.f70591h = j10;
        return this;
    }

    public j setLiveMinSpeed(float f10) {
        this.f70593j = f10;
        return this;
    }

    public j setLiveTargetOffsetMs(long j10) {
        this.f70590g = j10;
        return this;
    }

    @Override // io.odeeo.internal.c0.v
    @Deprecated
    public /* bridge */ /* synthetic */ v setStreamKeys(@Nullable List list) {
        return setStreamKeys((List<Object>) list);
    }

    public j(Context context, io.odeeo.internal.i.l lVar) {
        this(new p.a(context), lVar);
    }

    @Override // io.odeeo.internal.c0.v
    public t createMediaSource(io.odeeo.internal.d.z zVar) {
        io.odeeo.internal.s0.a.checkNotNull(zVar.f71387b);
        z.h hVar = zVar.f71387b;
        int iInferContentTypeForUriAndMimeType = io.odeeo.internal.s0.g0.inferContentTypeForUriAndMimeType(hVar.f71453a, hVar.f71454b);
        v mediaSourceFactory = this.f70586c.getMediaSourceFactory(iInferContentTypeForUriAndMimeType);
        io.odeeo.internal.s0.a.checkStateNotNull(mediaSourceFactory, "No suitable media source factory found for content type: " + iInferContentTypeForUriAndMimeType);
        z.g.a aVarBuildUpon = zVar.f71389d.buildUpon();
        if (zVar.f71389d.f71443a == -9223372036854775807L) {
            aVarBuildUpon.setTargetOffsetMs(this.f70590g);
        }
        if (zVar.f71389d.f71446d == -3.4028235E38f) {
            aVarBuildUpon.setMinPlaybackSpeed(this.f70593j);
        }
        if (zVar.f71389d.f71447e == -3.4028235E38f) {
            aVarBuildUpon.setMaxPlaybackSpeed(this.f70594k);
        }
        if (zVar.f71389d.f71444b == -9223372036854775807L) {
            aVarBuildUpon.setMinOffsetMs(this.f70591h);
        }
        if (zVar.f71389d.f71445c == -9223372036854775807L) {
            aVarBuildUpon.setMaxOffsetMs(this.f70592i);
        }
        z.g gVarBuild = aVarBuildUpon.build();
        if (!gVarBuild.equals(zVar.f71389d)) {
            zVar = zVar.buildUpon().setLiveConfiguration(gVarBuild).build();
        }
        t tVarCreateMediaSource = mediaSourceFactory.createMediaSource(zVar);
        h1<z.k> h1Var = ((z.h) io.odeeo.internal.s0.g0.castNonNull(zVar.f71387b)).f71459g;
        if (!h1Var.isEmpty()) {
            t[] tVarArr = new t[h1Var.size() + 1];
            tVarArr[0] = tVarCreateMediaSource;
            for (int i10 = 0; i10 < h1Var.size(); i10++) {
                if (this.f70595l) {
                    final io.odeeo.internal.d.t tVarBuild = new t.b().setSampleMimeType(h1Var.get(i10).f71463b).setLanguage(h1Var.get(i10).f71464c).setSelectionFlags(h1Var.get(i10).f71465d).setRoleFlags(h1Var.get(i10).f71466e).setLabel(h1Var.get(i10).f71467f).build();
                    tVarArr[i10 + 1] = new a0.b(this.f70585b, new io.odeeo.internal.i.l() { // from class: ya.f
                        @Override // io.odeeo.internal.i.l
                        public final io.odeeo.internal.i.h[] createExtractors() {
                            return io.odeeo.internal.c0.j.a(tVarBuild);
                        }
                    }).createMediaSource(io.odeeo.internal.d.z.fromUri(h1Var.get(i10).f71462a.toString()));
                } else {
                    tVarArr[i10 + 1] = new i0.b(this.f70585b).setLoadErrorHandlingPolicy(this.f70589f).createMediaSource(h1Var.get(i10), -9223372036854775807L);
                }
            }
            tVarCreateMediaSource = new x(tVarArr);
        }
        return b(zVar, a(zVar, tVarCreateMediaSource));
    }

    @Override // io.odeeo.internal.c0.v
    @Deprecated
    public j setDrmHttpDataSourceFactory(@Nullable t.b bVar) {
        this.f70586c.setDrmHttpDataSourceFactory(bVar);
        return this;
    }

    @Override // io.odeeo.internal.c0.v
    @Deprecated
    public j setDrmSessionManager(@Nullable io.odeeo.internal.h.h hVar) {
        this.f70586c.setDrmSessionManager(hVar);
        return this;
    }

    @Override // io.odeeo.internal.c0.v
    public j setDrmSessionManagerProvider(@Nullable io.odeeo.internal.h.i iVar) {
        this.f70586c.setDrmSessionManagerProvider(iVar);
        return this;
    }

    @Override // io.odeeo.internal.c0.v
    @Deprecated
    public j setDrmUserAgent(@Nullable String str) {
        this.f70586c.setDrmUserAgent(str);
        return this;
    }

    @Override // io.odeeo.internal.c0.v
    public j setLoadErrorHandlingPolicy(@Nullable io.odeeo.internal.r0.v vVar) {
        this.f70589f = vVar;
        this.f70586c.setLoadErrorHandlingPolicy(vVar);
        return this;
    }

    @Override // io.odeeo.internal.c0.v
    @Deprecated
    public j setStreamKeys(@Nullable List<Object> list) {
        this.f70586c.setStreamKeys(list);
        return this;
    }

    public j(i.a aVar) {
        this(aVar, new io.odeeo.internal.i.f());
    }

    public static /* synthetic */ io.odeeo.internal.i.h[] a(io.odeeo.internal.d.t tVar) {
        io.odeeo.internal.i.h cVar;
        io.odeeo.internal.f0.i iVar = io.odeeo.internal.f0.i.f71921a;
        if (iVar.supportsFormat(tVar)) {
            cVar = new io.odeeo.internal.f0.j(iVar.createDecoder(tVar), tVar);
        } else {
            cVar = new c(tVar);
        }
        return new io.odeeo.internal.i.h[]{cVar};
    }

    public j(i.a aVar, io.odeeo.internal.i.l lVar) {
        this.f70585b = aVar;
        this.f70586c = new b(aVar, lVar);
        this.f70590g = -9223372036854775807L;
        this.f70591h = -9223372036854775807L;
        this.f70592i = -9223372036854775807L;
        this.f70593j = -3.4028235E38f;
        this.f70594k = -3.4028235E38f;
    }

    public static t a(io.odeeo.internal.d.z zVar, t tVar) {
        z.d dVar = zVar.f71391f;
        long j10 = dVar.f71411a;
        if (j10 == 0 && dVar.f71412b == Long.MIN_VALUE && !dVar.f71414d) {
            return tVar;
        }
        long jMsToUs = io.odeeo.internal.s0.g0.msToUs(j10);
        long jMsToUs2 = io.odeeo.internal.s0.g0.msToUs(zVar.f71391f.f71412b);
        z.d dVar2 = zVar.f71391f;
        return new e(tVar, jMsToUs, jMsToUs2, !dVar2.f71415e, dVar2.f71413c, dVar2.f71414d);
    }

    public static v b(Class<? extends v> cls, i.a aVar) {
        try {
            return cls.getConstructor(i.a.class).newInstance(aVar);
        } catch (Exception e10) {
            throw new IllegalStateException(e10);
        }
    }

    public static v b(Class<? extends v> cls) {
        try {
            return cls.getConstructor(null).newInstance(null);
        } catch (Exception e10) {
            throw new IllegalStateException(e10);
        }
    }
}
