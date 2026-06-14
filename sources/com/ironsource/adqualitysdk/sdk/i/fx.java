package com.ironsource.adqualitysdk.sdk.i;

import java.util.HashMap;

/* JADX INFO: loaded from: classes7.dex */
public final class fx extends fo {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private fk f2113;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private en f2114;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private fk f2115;

    public fx(fk fkVar, fk fkVar2, en enVar) {
        this.f2113 = fkVar;
        this.f2115 = fkVar2;
        this.f2114 = enVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && fx.class == obj.getClass()) {
            fx fxVar = (fx) obj;
            fk fkVar = this.f2113;
            if (fkVar == null ? fxVar.f2113 != null : !fkVar.equals(fxVar.f2113)) {
                return false;
            }
            fk fkVar2 = this.f2115;
            if (fkVar2 == null ? fxVar.f2115 != null : !fkVar2.equals(fxVar.f2115)) {
                return false;
            }
            en enVar = this.f2114;
            en enVar2 = fxVar.f2114;
            if (enVar != null) {
                return enVar.equals(enVar2);
            }
            if (enVar2 == null) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        fk fkVar = this.f2113;
        int iHashCode = (fkVar != null ? fkVar.hashCode() : 0) * 31;
        fk fkVar2 = this.f2115;
        int iHashCode2 = (iHashCode + (fkVar2 != null ? fkVar2.hashCode() : 0)) * 31;
        en enVar = this.f2114;
        return iHashCode2 + (enVar != null ? enVar.hashCode() : 0);
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.fo
    /* JADX INFO: renamed from: ﻐ */
    public final dq mo6772(ds dsVar, cq cqVar) {
        try {
            fk fkVar = this.f2113;
            if (fkVar != null) {
                return fkVar.mo6772(new ds(dsVar), cqVar);
            }
        } catch (Throwable th) {
            if (this.f2115 != null) {
                HashMap map = new HashMap();
                en enVar = this.f2114;
                if (enVar != null) {
                    map.put(dy.m6705(enVar.m6756()), th);
                }
                return this.f2115.mo6772(new ds(map, dsVar), cqVar);
            }
        }
        return new dq(null);
    }
}
