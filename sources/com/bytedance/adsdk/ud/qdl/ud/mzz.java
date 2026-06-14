package com.bytedance.adsdk.ud.qdl.ud;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class mzz extends wd<com.bytedance.adsdk.ud.lnr.ud.mml> {
    private final com.bytedance.adsdk.ud.lnr.ud.mml mml;

    public mzz(List<com.bytedance.adsdk.ud.wd.qdl<com.bytedance.adsdk.ud.lnr.ud.mml>> list) {
        super(list);
        com.bytedance.adsdk.ud.lnr.ud.mml mmlVar = list.get(0).qdl;
        int iLnr = mmlVar != null ? mmlVar.lnr() : 0;
        this.mml = new com.bytedance.adsdk.ud.lnr.ud.mml(new float[iLnr], new int[iLnr]);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.bytedance.adsdk.ud.qdl.ud.qdl
    /* JADX INFO: renamed from: ud, reason: merged with bridge method [inline-methods] */
    public com.bytedance.adsdk.ud.lnr.ud.mml qdl(com.bytedance.adsdk.ud.wd.qdl<com.bytedance.adsdk.ud.lnr.ud.mml> qdlVar, float f10) {
        this.mml.qdl(qdlVar.qdl, qdlVar.f11803ud, f10);
        return this.mml;
    }
}
