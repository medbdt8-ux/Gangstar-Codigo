package com.hyprmx.android.sdk.footer;

import java.io.Serializable;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements Serializable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final b f31780g = new b(null, null, 0, null, null, true, 31);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f31781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f31782b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f31783c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f31784d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f f31785e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f31786f;

    public b(String str, String str2, int i10, f fVar, f fVar2, boolean z10) {
        this.f31781a = str;
        this.f31782b = str2;
        this.f31783c = i10;
        this.f31784d = fVar;
        this.f31785e = fVar2;
        this.f31786f = z10;
    }

    public final String c() {
        return this.f31782b;
    }

    public final f d() {
        return this.f31784d;
    }

    public final f e() {
        return this.f31785e;
    }

    public final int f() {
        return this.f31783c;
    }

    public final boolean g() {
        return this.f31786f;
    }

    public final String h() {
        return this.f31781a;
    }

    public /* synthetic */ b(String str, String str2, int i10, f fVar, f fVar2, boolean z10, int i11) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? 0 : i10, (i11 & 8) != 0 ? null : fVar, (i11 & 16) == 0 ? fVar2 : null, (i11 & 32) != 0 ? false : z10);
    }
}
