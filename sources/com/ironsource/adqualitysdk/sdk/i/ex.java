package com.ironsource.adqualitysdk.sdk.i;

/* JADX INFO: loaded from: classes7.dex */
public final class ex extends eb {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private en f2016;

    public ex(en enVar, dm dmVar) {
        super(dmVar);
        this.f2016 = enVar;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.eb
    /* JADX INFO: renamed from: ﾒ */
    public final dq mo6701(ds dsVar, cq cqVar) {
        dq dqVarM6731 = this.f2016.m6731(dsVar, cqVar);
        dsVar.m6689(this.f2016.m6756(), Integer.valueOf(dqVarM6731.m6632().intValue() + 1));
        return dqVarM6731;
    }
}
