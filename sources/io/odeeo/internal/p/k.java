package io.odeeo.internal.p;

import androidx.annotation.Nullable;
import io.odeeo.internal.d.t;

/* JADX INFO: loaded from: classes10.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f73752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f73753b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f73754c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f73755d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f73756e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final t f73757f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f73758g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public final long[] f73759h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public final long[] f73760i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f73761j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public final l[] f73762k;

    public k(int i10, int i11, long j10, long j11, long j12, t tVar, int i12, @Nullable l[] lVarArr, int i13, @Nullable long[] jArr, @Nullable long[] jArr2) {
        this.f73752a = i10;
        this.f73753b = i11;
        this.f73754c = j10;
        this.f73755d = j11;
        this.f73756e = j12;
        this.f73757f = tVar;
        this.f73758g = i12;
        this.f73762k = lVarArr;
        this.f73761j = i13;
        this.f73759h = jArr;
        this.f73760i = jArr2;
    }

    public k copyWithFormat(t tVar) {
        return new k(this.f73752a, this.f73753b, this.f73754c, this.f73755d, this.f73756e, tVar, this.f73758g, this.f73762k, this.f73761j, this.f73759h, this.f73760i);
    }

    @Nullable
    public l getSampleDescriptionEncryptionBox(int i10) {
        l[] lVarArr = this.f73762k;
        if (lVarArr == null) {
            return null;
        }
        return lVarArr[i10];
    }
}
