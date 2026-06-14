package com.fyber.inneractive.sdk.mraid;

/* JADX INFO: loaded from: classes5.dex */
public final class z extends y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f16203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f16204b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f16206d = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f16205c = 0;

    public z(int i10, int i11) {
        this.f16203a = i10;
        this.f16204b = i11;
    }

    @Override // com.fyber.inneractive.sdk.mraid.y
    public final String a() {
        return "currentPosition: { x: " + this.f16205c + ", y: " + this.f16206d + ", width: " + this.f16203a + ", height: " + this.f16204b + " }";
    }
}
