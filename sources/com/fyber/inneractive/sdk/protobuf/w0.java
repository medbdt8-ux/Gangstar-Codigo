package com.fyber.inneractive.sdk.protobuf;

/* JADX INFO: loaded from: classes5.dex */
public final class w0 implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e1 f18538a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f18539b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j4 f18540c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f18541d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f18542e;

    public w0(e1 e1Var, int i10, j4 j4Var, boolean z10, boolean z11) {
        this.f18538a = e1Var;
        this.f18539b = i10;
        this.f18540c = j4Var;
        this.f18541d = z10;
        this.f18542e = z11;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f18539b - ((w0) obj).f18539b;
    }
}
