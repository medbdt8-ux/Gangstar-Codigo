package io.odeeo.internal.c0;

import android.net.Uri;
import androidx.annotation.Nullable;
import androidx.media3.common.MimeTypes;
import io.odeeo.internal.c0.t;
import io.odeeo.internal.d.t;
import io.odeeo.internal.d.y0;
import io.odeeo.internal.d.z;
import io.odeeo.internal.r0.i;
import io.odeeo.internal.r0.m;
import io.odeeo.internal.w0.h1;

/* JADX INFO: loaded from: classes10.dex */
public final class i0 extends io.odeeo.internal.c0.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final io.odeeo.internal.r0.m f70571g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final i.a f70572h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final io.odeeo.internal.d.t f70573i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f70574j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final io.odeeo.internal.r0.v f70575k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f70576l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final y0 f70577m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final io.odeeo.internal.d.z f70578n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    public io.odeeo.internal.r0.b0 f70579o;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final i.a f70580a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public io.odeeo.internal.r0.v f70581b = new io.odeeo.internal.r0.r();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f70582c = true;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        public Object f70583d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Nullable
        public String f70584e;

        public b(i.a aVar) {
            this.f70580a = (i.a) io.odeeo.internal.s0.a.checkNotNull(aVar);
        }

        public i0 createMediaSource(z.k kVar, long j10) {
            return new i0(this.f70584e, kVar, this.f70580a, j10, this.f70581b, this.f70582c, this.f70583d);
        }

        public b setLoadErrorHandlingPolicy(@Nullable io.odeeo.internal.r0.v vVar) {
            if (vVar == null) {
                vVar = new io.odeeo.internal.r0.r();
            }
            this.f70581b = vVar;
            return this;
        }

        public b setTag(@Nullable Object obj) {
            this.f70583d = obj;
            return this;
        }

        public b setTrackId(@Nullable String str) {
            this.f70584e = str;
            return this;
        }

        public b setTreatLoadErrorsAsEndOfStream(boolean z10) {
            this.f70582c = z10;
            return this;
        }
    }

    @Override // io.odeeo.internal.c0.a, io.odeeo.internal.c0.t
    public r createPeriod(t.a aVar, io.odeeo.internal.r0.b bVar, long j10) {
        return new h0(this.f70571g, this.f70572h, this.f70579o, this.f70573i, this.f70574j, this.f70575k, b(aVar), this.f70576l);
    }

    @Override // io.odeeo.internal.c0.a, io.odeeo.internal.c0.t
    public io.odeeo.internal.d.z getMediaItem() {
        return this.f70578n;
    }

    @Override // io.odeeo.internal.c0.a, io.odeeo.internal.c0.t
    public void maybeThrowSourceInfoRefreshError() {
    }

    @Override // io.odeeo.internal.c0.a
    public void prepareSourceInternal(@Nullable io.odeeo.internal.r0.b0 b0Var) {
        this.f70579o = b0Var;
        a(this.f70577m);
    }

    @Override // io.odeeo.internal.c0.a, io.odeeo.internal.c0.t
    public void releasePeriod(r rVar) {
        ((h0) rVar).release();
    }

    @Override // io.odeeo.internal.c0.a
    public void releaseSourceInternal() {
    }

    public i0(@Nullable String str, z.k kVar, i.a aVar, long j10, io.odeeo.internal.r0.v vVar, boolean z10, @Nullable Object obj) {
        this.f70572h = aVar;
        this.f70574j = j10;
        this.f70575k = vVar;
        this.f70576l = z10;
        io.odeeo.internal.d.z zVarBuild = new z.c().setUri(Uri.EMPTY).setMediaId(kVar.f71462a.toString()).setSubtitleConfigurations(h1.of(kVar)).setTag(obj).build();
        this.f70578n = zVarBuild;
        this.f70573i = new t.b().setId(str).setSampleMimeType((String) io.odeeo.internal.v0.o.firstNonNull(kVar.f71463b, MimeTypes.TEXT_UNKNOWN)).setLanguage(kVar.f71464c).setSelectionFlags(kVar.f71465d).setRoleFlags(kVar.f71466e).setLabel(kVar.f71467f).build();
        this.f70571g = new m.b().setUri(kVar.f71462a).setFlags(1).build();
        this.f70577m = new g0(j10, true, false, false, (Object) null, zVarBuild);
    }
}
