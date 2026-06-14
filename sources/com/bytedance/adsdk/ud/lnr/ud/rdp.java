package com.bytedance.adsdk.ud.lnr.ud;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class rdp {
    private boolean lnr;
    private final List<com.bytedance.adsdk.ud.lnr.qdl> qdl;

    /* JADX INFO: renamed from: ud, reason: collision with root package name */
    private PointF f11697ud;

    public rdp(PointF pointF, boolean z10, List<com.bytedance.adsdk.ud.lnr.qdl> list) {
        this.f11697ud = pointF;
        this.lnr = z10;
        this.qdl = new ArrayList(list);
    }

    public List<com.bytedance.adsdk.ud.lnr.qdl> lnr() {
        return this.qdl;
    }

    public void qdl(float f10, float f11) {
        if (this.f11697ud == null) {
            this.f11697ud = new PointF();
        }
        this.f11697ud.set(f10, f11);
    }

    public String toString() {
        return "ShapeData{numCurves=" + this.qdl.size() + "closed=" + this.lnr + '}';
    }

    public boolean ud() {
        return this.lnr;
    }

    public PointF qdl() {
        return this.f11697ud;
    }

    public rdp() {
        this.qdl = new ArrayList();
    }

    public void qdl(boolean z10) {
        this.lnr = z10;
    }

    public void qdl(rdp rdpVar, rdp rdpVar2, float f10) {
        if (this.f11697ud == null) {
            this.f11697ud = new PointF();
        }
        this.lnr = rdpVar.ud() || rdpVar2.ud();
        if (rdpVar.lnr().size() != rdpVar2.lnr().size()) {
            rdpVar.lnr().size();
            rdpVar2.lnr().size();
        }
        int iMin = Math.min(rdpVar.lnr().size(), rdpVar2.lnr().size());
        if (this.qdl.size() < iMin) {
            for (int size = this.qdl.size(); size < iMin; size++) {
                this.qdl.add(new com.bytedance.adsdk.ud.lnr.qdl());
            }
        } else if (this.qdl.size() > iMin) {
            for (int size2 = this.qdl.size() - 1; size2 >= iMin; size2--) {
                List<com.bytedance.adsdk.ud.lnr.qdl> list = this.qdl;
                list.remove(list.size() - 1);
            }
        }
        PointF pointFQdl = rdpVar.qdl();
        PointF pointFQdl2 = rdpVar2.qdl();
        qdl(com.bytedance.adsdk.ud.mo.mzz.qdl(pointFQdl.x, pointFQdl2.x, f10), com.bytedance.adsdk.ud.mo.mzz.qdl(pointFQdl.y, pointFQdl2.y, f10));
        for (int size3 = this.qdl.size() - 1; size3 >= 0; size3--) {
            com.bytedance.adsdk.ud.lnr.qdl qdlVar = rdpVar.lnr().get(size3);
            com.bytedance.adsdk.ud.lnr.qdl qdlVar2 = rdpVar2.lnr().get(size3);
            PointF pointFQdl3 = qdlVar.qdl();
            PointF pointFUd = qdlVar.ud();
            PointF pointFLnr = qdlVar.lnr();
            PointF pointFQdl4 = qdlVar2.qdl();
            PointF pointFUd2 = qdlVar2.ud();
            PointF pointFLnr2 = qdlVar2.lnr();
            this.qdl.get(size3).qdl(com.bytedance.adsdk.ud.mo.mzz.qdl(pointFQdl3.x, pointFQdl4.x, f10), com.bytedance.adsdk.ud.mo.mzz.qdl(pointFQdl3.y, pointFQdl4.y, f10));
            this.qdl.get(size3).ud(com.bytedance.adsdk.ud.mo.mzz.qdl(pointFUd.x, pointFUd2.x, f10), com.bytedance.adsdk.ud.mo.mzz.qdl(pointFUd.y, pointFUd2.y, f10));
            this.qdl.get(size3).lnr(com.bytedance.adsdk.ud.mo.mzz.qdl(pointFLnr.x, pointFLnr2.x, f10), com.bytedance.adsdk.ud.mo.mzz.qdl(pointFLnr.y, pointFLnr2.y, f10));
        }
    }
}
