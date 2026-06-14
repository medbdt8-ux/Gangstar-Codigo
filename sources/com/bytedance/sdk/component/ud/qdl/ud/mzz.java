package com.bytedance.sdk.component.ud.qdl.ud;

/* JADX INFO: loaded from: classes4.dex */
final class mzz {
    int lnr;
    boolean mml;
    mzz mo;
    boolean mzz;
    final byte[] qdl;

    /* JADX INFO: renamed from: ud, reason: collision with root package name */
    int f12351ud;

    /* JADX INFO: renamed from: wd, reason: collision with root package name */
    mzz f12352wd;

    mzz() {
        this.qdl = new byte[8192];
        this.mzz = true;
        this.mml = false;
    }

    final mzz qdl() {
        this.mml = true;
        return new mzz(this.qdl, this.f12351ud, this.lnr, true, false);
    }

    public final mzz ud() {
        mzz mzzVar = this.mo;
        mzz mzzVar2 = mzzVar != this ? mzzVar : null;
        mzz mzzVar3 = this.f12352wd;
        if (mzzVar3 != null) {
            mzzVar3.mo = mzzVar;
        }
        mzz mzzVar4 = this.mo;
        if (mzzVar4 != null) {
            mzzVar4.f12352wd = mzzVar3;
        }
        this.mo = null;
        this.f12352wd = null;
        return mzzVar2;
    }

    public final mzz qdl(mzz mzzVar) {
        mzzVar.f12352wd = this;
        mzzVar.mo = this.mo;
        this.mo.f12352wd = mzzVar;
        this.mo = mzzVar;
        return mzzVar;
    }

    mzz(byte[] bArr, int i10, int i11, boolean z10, boolean z11) {
        this.qdl = bArr;
        this.f12351ud = i10;
        this.lnr = i11;
        this.mml = z10;
        this.mzz = z11;
    }
}
