package io.odeeo.internal.c0;

import android.net.Uri;
import androidx.annotation.Nullable;
import io.odeeo.internal.c0.a0;
import io.odeeo.internal.c0.t;
import io.odeeo.internal.c0.y;
import io.odeeo.internal.c0.z;
import io.odeeo.internal.d.y0;
import io.odeeo.internal.d.z;
import io.odeeo.internal.r0.i;
import io.odeeo.internal.r0.t;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public final class a0 extends io.odeeo.internal.c0.a implements z.b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final io.odeeo.internal.d.z f70427g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final z.h f70428h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final i.a f70429i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final y.a f70430j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final io.odeeo.internal.h.h f70431k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final io.odeeo.internal.r0.v f70432l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f70433m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f70434n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f70435o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f70436p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f70437q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    public io.odeeo.internal.r0.b0 f70438r;

    public class a extends l {
        public a(y0 y0Var) {
            super(y0Var);
        }

        @Override // io.odeeo.internal.c0.l, io.odeeo.internal.d.y0
        public y0.b getPeriod(int i10, y0.b bVar, boolean z10) {
            super.getPeriod(i10, bVar, z10);
            bVar.f71357f = true;
            return bVar;
        }

        @Override // io.odeeo.internal.c0.l, io.odeeo.internal.d.y0
        public y0.d getWindow(int i10, y0.d dVar, long j10) {
            super.getWindow(i10, dVar, j10);
            dVar.f71378l = true;
            return dVar;
        }
    }

    public static final class b implements v {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final i.a f70440b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public y.a f70441c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f70442d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public io.odeeo.internal.h.i f70443e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public io.odeeo.internal.r0.v f70444f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f70445g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @Nullable
        public String f70446h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @Nullable
        public Object f70447i;

        public b(i.a aVar) {
            this(aVar, new io.odeeo.internal.i.f());
        }

        public static /* synthetic */ io.odeeo.internal.h.h a(io.odeeo.internal.h.h hVar, io.odeeo.internal.d.z zVar) {
            return hVar;
        }

        public static /* synthetic */ y b(io.odeeo.internal.i.l lVar) {
            if (lVar == null) {
                lVar = new io.odeeo.internal.i.f();
            }
            return new c(lVar);
        }

        @Override // io.odeeo.internal.c0.v
        public int[] getSupportedTypes() {
            return new int[]{4};
        }

        public b setContinueLoadingCheckIntervalBytes(int i10) {
            this.f70445g = i10;
            return this;
        }

        @Deprecated
        public b setCustomCacheKey(@Nullable String str) {
            this.f70446h = str;
            return this;
        }

        @Deprecated
        public b setExtractorsFactory(@Nullable final io.odeeo.internal.i.l lVar) {
            this.f70441c = new y.a() { // from class: ya.c
                @Override // io.odeeo.internal.c0.y.a
                public final y createProgressiveMediaExtractor() {
                    return a0.b.b(lVar);
                }
            };
            return this;
        }

        @Override // io.odeeo.internal.c0.v
        @Deprecated
        public /* bridge */ /* synthetic */ v setStreamKeys(@Nullable List list) {
            return super.setStreamKeys(list);
        }

        @Deprecated
        public b setTag(@Nullable Object obj) {
            this.f70447i = obj;
            return this;
        }

        public b(i.a aVar, final io.odeeo.internal.i.l lVar) {
            this(aVar, new y.a() { // from class: ya.a
                @Override // io.odeeo.internal.c0.y.a
                public final y createProgressiveMediaExtractor() {
                    return a0.b.a(lVar);
                }
            });
        }

        public static /* synthetic */ y a(io.odeeo.internal.i.l lVar) {
            return new c(lVar);
        }

        @Override // io.odeeo.internal.c0.v
        @Deprecated
        public b setDrmHttpDataSourceFactory(@Nullable t.b bVar) {
            if (!this.f70442d) {
                ((io.odeeo.internal.h.d) this.f70443e).setDrmHttpDataSourceFactory(bVar);
            }
            return this;
        }

        @Override // io.odeeo.internal.c0.v
        @Deprecated
        public b setDrmSessionManager(@Nullable final io.odeeo.internal.h.h hVar) {
            if (hVar == null) {
                setDrmSessionManagerProvider((io.odeeo.internal.h.i) null);
            } else {
                setDrmSessionManagerProvider(new io.odeeo.internal.h.i() { // from class: ya.b
                    @Override // io.odeeo.internal.h.i
                    public final io.odeeo.internal.h.h get(io.odeeo.internal.d.z zVar) {
                        return a0.b.a(hVar, zVar);
                    }
                });
            }
            return this;
        }

        @Override // io.odeeo.internal.c0.v
        public b setDrmSessionManagerProvider(@Nullable io.odeeo.internal.h.i iVar) {
            if (iVar != null) {
                this.f70443e = iVar;
                this.f70442d = true;
            } else {
                this.f70443e = new io.odeeo.internal.h.d();
                this.f70442d = false;
            }
            return this;
        }

        @Override // io.odeeo.internal.c0.v
        @Deprecated
        public b setDrmUserAgent(@Nullable String str) {
            if (!this.f70442d) {
                ((io.odeeo.internal.h.d) this.f70443e).setDrmUserAgent(str);
            }
            return this;
        }

        @Override // io.odeeo.internal.c0.v
        public b setLoadErrorHandlingPolicy(@Nullable io.odeeo.internal.r0.v vVar) {
            if (vVar == null) {
                vVar = new io.odeeo.internal.r0.r();
            }
            this.f70444f = vVar;
            return this;
        }

        public b(i.a aVar, y.a aVar2) {
            this.f70440b = aVar;
            this.f70441c = aVar2;
            this.f70443e = new io.odeeo.internal.h.d();
            this.f70444f = new io.odeeo.internal.r0.r();
            this.f70445g = 1048576;
        }

        @Override // io.odeeo.internal.c0.v
        @Deprecated
        public a0 createMediaSource(Uri uri) {
            return createMediaSource(new z.c().setUri(uri).build());
        }

        @Override // io.odeeo.internal.c0.v
        public a0 createMediaSource(io.odeeo.internal.d.z zVar) {
            io.odeeo.internal.s0.a.checkNotNull(zVar.f71387b);
            z.h hVar = zVar.f71387b;
            boolean z10 = false;
            boolean z11 = hVar.f71461i == null && this.f70447i != null;
            if (hVar.f71458f == null && this.f70446h != null) {
                z10 = true;
            }
            if (z11 && z10) {
                zVar = zVar.buildUpon().setTag(this.f70447i).setCustomCacheKey(this.f70446h).build();
            } else if (z11) {
                zVar = zVar.buildUpon().setTag(this.f70447i).build();
            } else if (z10) {
                zVar = zVar.buildUpon().setCustomCacheKey(this.f70446h).build();
            }
            io.odeeo.internal.d.z zVar2 = zVar;
            return new a0(zVar2, this.f70440b, this.f70441c, this.f70443e.get(zVar2), this.f70444f, this.f70445g, null);
        }
    }

    public /* synthetic */ a0(io.odeeo.internal.d.z zVar, i.a aVar, y.a aVar2, io.odeeo.internal.h.h hVar, io.odeeo.internal.r0.v vVar, int i10, a aVar3) {
        this(zVar, aVar, aVar2, hVar, vVar, i10);
    }

    @Override // io.odeeo.internal.c0.a, io.odeeo.internal.c0.t
    public r createPeriod(t.a aVar, io.odeeo.internal.r0.b bVar, long j10) {
        io.odeeo.internal.r0.i iVarCreateDataSource = this.f70429i.createDataSource();
        io.odeeo.internal.r0.b0 b0Var = this.f70438r;
        if (b0Var != null) {
            iVarCreateDataSource.addTransferListener(b0Var);
        }
        return new z(this.f70428h.f71453a, iVarCreateDataSource, this.f70430j.createProgressiveMediaExtractor(), this.f70431k, a(aVar), this.f70432l, b(aVar), this, bVar, this.f70428h.f71458f, this.f70433m);
    }

    public final void d() {
        y0 g0Var = new g0(this.f70435o, this.f70436p, false, this.f70437q, (Object) null, this.f70427g);
        if (this.f70434n) {
            g0Var = new a(g0Var);
        }
        a(g0Var);
    }

    @Override // io.odeeo.internal.c0.a, io.odeeo.internal.c0.t
    public io.odeeo.internal.d.z getMediaItem() {
        return this.f70427g;
    }

    @Override // io.odeeo.internal.c0.a, io.odeeo.internal.c0.t
    public void maybeThrowSourceInfoRefreshError() {
    }

    @Override // io.odeeo.internal.c0.z.b
    public void onSourceInfoRefreshed(long j10, boolean z10, boolean z11) {
        if (j10 == -9223372036854775807L) {
            j10 = this.f70435o;
        }
        if (!this.f70434n && this.f70435o == j10 && this.f70436p == z10 && this.f70437q == z11) {
            return;
        }
        this.f70435o = j10;
        this.f70436p = z10;
        this.f70437q = z11;
        this.f70434n = false;
        d();
    }

    @Override // io.odeeo.internal.c0.a
    public void prepareSourceInternal(@Nullable io.odeeo.internal.r0.b0 b0Var) {
        this.f70438r = b0Var;
        this.f70431k.prepare();
        d();
    }

    @Override // io.odeeo.internal.c0.a, io.odeeo.internal.c0.t
    public void releasePeriod(r rVar) {
        ((z) rVar).release();
    }

    @Override // io.odeeo.internal.c0.a
    public void releaseSourceInternal() {
        this.f70431k.release();
    }

    public a0(io.odeeo.internal.d.z zVar, i.a aVar, y.a aVar2, io.odeeo.internal.h.h hVar, io.odeeo.internal.r0.v vVar, int i10) {
        this.f70428h = (z.h) io.odeeo.internal.s0.a.checkNotNull(zVar.f71387b);
        this.f70427g = zVar;
        this.f70429i = aVar;
        this.f70430j = aVar2;
        this.f70431k = hVar;
        this.f70432l = vVar;
        this.f70433m = i10;
        this.f70434n = true;
        this.f70435o = -9223372036854775807L;
    }
}
