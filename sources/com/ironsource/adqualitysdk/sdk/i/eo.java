package com.ironsource.adqualitysdk.sdk.i;

/* JADX INFO: loaded from: classes7.dex */
public abstract class eo extends ef {
    public eo(eb ebVar, eb ebVar2, dm dmVar) {
        super(ebVar, ebVar2, dmVar);
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public abstract Number mo6757(Number number, Number number2);

    @Override // com.ironsource.adqualitysdk.sdk.i.eb
    /* JADX INFO: renamed from: ﾒ */
    public final dq mo6701(ds dsVar, cq cqVar) {
        return new dq(mo6757(m6741().m6731(dsVar, cqVar).m6632(), m6742().m6731(dsVar, cqVar).m6632()));
    }
}
