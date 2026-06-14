package io.odeeo.internal.e0;

import android.net.Uri;
import androidx.annotation.Nullable;
import io.odeeo.internal.c0.n;
import io.odeeo.internal.d.t;
import io.odeeo.internal.r0.a0;
import io.odeeo.internal.r0.i;
import io.odeeo.internal.r0.m;
import io.odeeo.internal.r0.w;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public abstract class a implements w.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f71585a = n.getNewId();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m f71586b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f71587c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t f71588d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f71589e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final Object f71590f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f71591g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f71592h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a0 f71593i;

    public a(i iVar, m mVar, int i10, t tVar, int i11, @Nullable Object obj, long j10, long j11) {
        this.f71593i = new a0(iVar);
        this.f71586b = (m) io.odeeo.internal.s0.a.checkNotNull(mVar);
        this.f71587c = i10;
        this.f71588d = tVar;
        this.f71589e = i11;
        this.f71590f = obj;
        this.f71591g = j10;
        this.f71592h = j11;
    }

    public final long bytesLoaded() {
        return this.f71593i.getBytesRead();
    }

    @Override // io.odeeo.internal.r0.w.e
    public abstract /* synthetic */ void cancelLoad();

    public final long getDurationUs() {
        return this.f71592h - this.f71591g;
    }

    public final Map<String, List<String>> getResponseHeaders() {
        return this.f71593i.getLastResponseHeaders();
    }

    public final Uri getUri() {
        return this.f71593i.getLastOpenedUri();
    }

    @Override // io.odeeo.internal.r0.w.e
    public abstract /* synthetic */ void load() throws IOException;
}
