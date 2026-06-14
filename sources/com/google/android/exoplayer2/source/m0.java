package com.google.android.exoplayer2.source;

import android.os.Looper;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.drm.DrmSessionManager;
import com.google.android.exoplayer2.s3;
import com.google.android.exoplayer2.source.g0;
import com.google.android.exoplayer2.source.l0;
import com.google.android.exoplayer2.source.m0;
import com.google.android.exoplayer2.source.w;
import com.google.android.exoplayer2.upstream.c;
import com.google.android.exoplayer2.util.Assertions;
import i2.u1;

/* JADX INFO: loaded from: classes5.dex */
public final class m0 extends com.google.android.exoplayer2.source.a implements l0.b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final MediaItem f23811h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final MediaItem.h f23812i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final c.a f23813j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final g0.a f23814k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final DrmSessionManager f23815l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final com.google.android.exoplayer2.upstream.i f23816m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final int f23817n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f23818o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f23819p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f23820q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f23821r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private f3.r f23822s;

    class a extends q {
        a(m0 m0Var, s3 s3Var) {
            super(s3Var);
        }

        @Override // com.google.android.exoplayer2.source.q, com.google.android.exoplayer2.s3
        public s3.b getPeriod(int i10, s3.b bVar, boolean z10) {
            super.getPeriod(i10, bVar, z10);
            bVar.f23552g = true;
            return bVar;
        }

        @Override // com.google.android.exoplayer2.source.q, com.google.android.exoplayer2.s3
        public s3.d getWindow(int i10, s3.d dVar, long j10) {
            super.getWindow(i10, dVar, j10);
            dVar.f23573m = true;
            return dVar;
        }
    }

    public static final class b implements e0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c.a f23823a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private g0.a f23824b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private com.google.android.exoplayer2.drm.r f23825c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private com.google.android.exoplayer2.upstream.i f23826d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f23827e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f23828f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Object f23829g;

        public b(c.a aVar) {
            this(aVar, new l2.d());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ g0 b(l2.j jVar, u1 u1Var) {
            return new com.google.android.exoplayer2.source.b(jVar);
        }

        @Override // com.google.android.exoplayer2.source.e0, com.google.android.exoplayer2.source.w.a
        public int[] getSupportedTypes() {
            return new int[]{4};
        }

        public b setContinueLoadingCheckIntervalBytes(int i10) {
            this.f23827e = i10;
            return this;
        }

        public b(c.a aVar, final l2.j jVar) {
            this(aVar, new g0.a() { // from class: com.google.android.exoplayer2.source.n0
                @Override // com.google.android.exoplayer2.source.g0.a
                public final g0 createProgressiveMediaExtractor(u1 u1Var) {
                    return m0.b.b(jVar, u1Var);
                }
            });
        }

        @Override // com.google.android.exoplayer2.source.e0, com.google.android.exoplayer2.source.w.a
        public m0 createMediaSource(MediaItem mediaItem) {
            Assertions.checkNotNull(mediaItem.f21141b);
            MediaItem.h hVar = mediaItem.f21141b;
            boolean z10 = false;
            boolean z11 = hVar.f21217i == null && this.f23829g != null;
            if (hVar.f21214f == null && this.f23828f != null) {
                z10 = true;
            }
            if (z11 && z10) {
                mediaItem = mediaItem.buildUpon().setTag(this.f23829g).setCustomCacheKey(this.f23828f).build();
            } else if (z11) {
                mediaItem = mediaItem.buildUpon().setTag(this.f23829g).build();
            } else if (z10) {
                mediaItem = mediaItem.buildUpon().setCustomCacheKey(this.f23828f).build();
            }
            MediaItem mediaItem2 = mediaItem;
            return new m0(mediaItem2, this.f23823a, this.f23824b, this.f23825c.get(mediaItem2), this.f23826d, this.f23827e, null);
        }

        @Override // com.google.android.exoplayer2.source.e0, com.google.android.exoplayer2.source.w.a
        public b setDrmSessionManagerProvider(com.google.android.exoplayer2.drm.r rVar) {
            this.f23825c = (com.google.android.exoplayer2.drm.r) Assertions.checkNotNull(rVar, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        @Override // com.google.android.exoplayer2.source.e0, com.google.android.exoplayer2.source.w.a
        public b setLoadErrorHandlingPolicy(com.google.android.exoplayer2.upstream.i iVar) {
            this.f23826d = (com.google.android.exoplayer2.upstream.i) Assertions.checkNotNull(iVar, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        public b(c.a aVar, g0.a aVar2) {
            this(aVar, aVar2, new com.google.android.exoplayer2.drm.i(), new com.google.android.exoplayer2.upstream.h(), 1048576);
        }

        public b(c.a aVar, g0.a aVar2, com.google.android.exoplayer2.drm.r rVar, com.google.android.exoplayer2.upstream.i iVar, int i10) {
            this.f23823a = aVar;
            this.f23824b = aVar2;
            this.f23825c = rVar;
            this.f23826d = iVar;
            this.f23827e = i10;
        }
    }

    /* synthetic */ m0(MediaItem mediaItem, c.a aVar, g0.a aVar2, DrmSessionManager drmSessionManager, com.google.android.exoplayer2.upstream.i iVar, int i10, a aVar3) {
        this(mediaItem, aVar, aVar2, drmSessionManager, iVar, i10);
    }

    private void k() {
        s3 t0Var = new t0(this.f23819p, this.f23820q, false, this.f23821r, (Object) null, this.f23811h);
        if (this.f23818o) {
            t0Var = new a(this, t0Var);
        }
        j(t0Var);
    }

    @Override // com.google.android.exoplayer2.source.a, com.google.android.exoplayer2.source.w
    public u createPeriod(w.b bVar, f3.b bVar2, long j10) {
        com.google.android.exoplayer2.upstream.c cVarCreateDataSource = this.f23813j.createDataSource();
        f3.r rVar = this.f23822s;
        if (rVar != null) {
            cVarCreateDataSource.addTransferListener(rVar);
        }
        return new l0(this.f23812i.f21209a, cVarCreateDataSource, this.f23814k.createProgressiveMediaExtractor(g()), this.f23815l, b(bVar), this.f23816m, d(bVar), this, bVar2, this.f23812i.f21214f, this.f23817n);
    }

    @Override // com.google.android.exoplayer2.source.a, com.google.android.exoplayer2.source.w
    @Nullable
    public /* bridge */ /* synthetic */ s3 getInitialTimeline() {
        return super.getInitialTimeline();
    }

    @Override // com.google.android.exoplayer2.source.a, com.google.android.exoplayer2.source.w
    public MediaItem getMediaItem() {
        return this.f23811h;
    }

    @Override // com.google.android.exoplayer2.source.a
    protected void i(f3.r rVar) {
        this.f23822s = rVar;
        this.f23815l.prepare();
        this.f23815l.setPlayer((Looper) Assertions.checkNotNull(Looper.myLooper()), g());
        k();
    }

    @Override // com.google.android.exoplayer2.source.a, com.google.android.exoplayer2.source.w
    public /* bridge */ /* synthetic */ boolean isSingleWindow() {
        return super.isSingleWindow();
    }

    @Override // com.google.android.exoplayer2.source.a, com.google.android.exoplayer2.source.w
    public void maybeThrowSourceInfoRefreshError() {
    }

    @Override // com.google.android.exoplayer2.source.l0.b
    public void onSourceInfoRefreshed(long j10, boolean z10, boolean z11) {
        if (j10 == -9223372036854775807L) {
            j10 = this.f23819p;
        }
        if (!this.f23818o && this.f23819p == j10 && this.f23820q == z10 && this.f23821r == z11) {
            return;
        }
        this.f23819p = j10;
        this.f23820q = z10;
        this.f23821r = z11;
        this.f23818o = false;
        k();
    }

    @Override // com.google.android.exoplayer2.source.a, com.google.android.exoplayer2.source.w
    public void releasePeriod(u uVar) {
        ((l0) uVar).release();
    }

    @Override // com.google.android.exoplayer2.source.a
    protected void releaseSourceInternal() {
        this.f23815l.release();
    }

    private m0(MediaItem mediaItem, c.a aVar, g0.a aVar2, DrmSessionManager drmSessionManager, com.google.android.exoplayer2.upstream.i iVar, int i10) {
        this.f23812i = (MediaItem.h) Assertions.checkNotNull(mediaItem.f21141b);
        this.f23811h = mediaItem;
        this.f23813j = aVar;
        this.f23814k = aVar2;
        this.f23815l = drmSessionManager;
        this.f23816m = iVar;
        this.f23817n = i10;
        this.f23818o = true;
        this.f23819p = -9223372036854775807L;
    }
}
