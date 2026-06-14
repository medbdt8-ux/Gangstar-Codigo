package com.ironsource.adqualitysdk.sdk.i;

import java.math.BigDecimal;

/* JADX INFO: loaded from: classes7.dex */
public abstract class el extends ef {
    public el(eb ebVar, eb ebVar2, dm dmVar) {
        super(ebVar, ebVar2, dmVar);
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    abstract boolean mo6751(int i10);

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    abstract boolean mo6752(String str, String str2);

    @Override // com.ironsource.adqualitysdk.sdk.i.eb
    /* JADX INFO: renamed from: ﾒ */
    public final dq mo6701(ds dsVar, cq cqVar) {
        Object objM6629 = m6741().m6731(dsVar, cqVar).m6629();
        Object objM66292 = m6742().m6731(dsVar, cqVar).m6629();
        try {
            return new dq(Boolean.valueOf(mo6751(new BigDecimal(objM6629.toString()).compareTo(new BigDecimal(objM66292.toString())))));
        } catch (Exception unused) {
            return ((objM6629 instanceof String) && (objM66292 instanceof String)) ? new dq(Boolean.valueOf(mo6752((String) objM6629, (String) objM66292))) : new dq(Boolean.valueOf(mo6753(objM6629, objM66292)));
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    abstract boolean mo6753(Object obj, Object obj2);
}
