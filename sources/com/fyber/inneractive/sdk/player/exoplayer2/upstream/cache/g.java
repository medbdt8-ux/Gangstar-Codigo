package com.fyber.inneractive.sdk.player.exoplayer2.upstream.cache;

import java.io.File;

/* JADX INFO: loaded from: classes5.dex */
public abstract class g implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f17910a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f17911b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f17912c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f17913d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final File f17914e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f17915f;

    public g(String str, long j10, long j11, long j12, File file) {
        this.f17910a = str;
        this.f17911b = j10;
        this.f17912c = j11;
        this.f17913d = file != null;
        this.f17914e = file;
        this.f17915f = j12;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        g gVar = (g) obj;
        if (!this.f17910a.equals(gVar.f17910a)) {
            return this.f17910a.compareTo(gVar.f17910a);
        }
        long j10 = this.f17911b - gVar.f17911b;
        if (j10 == 0) {
            return 0;
        }
        return j10 < 0 ? -1 : 1;
    }
}
