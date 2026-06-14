package com.bytedance.adsdk.ud.qdl.qdl;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;

/* JADX INFO: loaded from: classes4.dex */
public class aaj extends qdl {
    private com.bytedance.adsdk.ud.qdl.ud.qdl<ColorFilter, ColorFilter> jpc;
    private final com.bytedance.adsdk.ud.lnr.lnr.qdl mml;
    private final boolean mo;
    private final String mzz;

    /* JADX INFO: renamed from: wd, reason: collision with root package name */
    private final com.bytedance.adsdk.ud.qdl.ud.qdl<Integer, Integer> f11735wd;

    public aaj(com.bytedance.adsdk.ud.tvp tvpVar, com.bytedance.adsdk.ud.lnr.lnr.qdl qdlVar, com.bytedance.adsdk.ud.lnr.ud.jl jlVar) {
        super(tvpVar, qdlVar, jlVar.wd().qdl(), jlVar.jpc().qdl(), jlVar.tvp(), jlVar.lnr(), jlVar.mml(), jlVar.mzz(), jlVar.mo());
        this.mml = qdlVar;
        this.mzz = jlVar.qdl();
        this.mo = jlVar.to();
        com.bytedance.adsdk.ud.qdl.ud.qdl<Integer, Integer> qdlVarQdl = jlVar.ud().qdl();
        this.f11735wd = qdlVarQdl;
        qdlVarQdl.qdl(this);
        qdlVar.qdl(qdlVarQdl);
    }

    @Override // com.bytedance.adsdk.ud.qdl.qdl.qdl, com.bytedance.adsdk.ud.qdl.qdl.mzz
    public void qdl(Canvas canvas, Matrix matrix, int i10) {
        if (this.mo) {
            return;
        }
        this.f11751ud.setColor(((com.bytedance.adsdk.ud.qdl.ud.ud) this.f11735wd).tvp());
        com.bytedance.adsdk.ud.qdl.ud.qdl<ColorFilter, ColorFilter> qdlVar = this.jpc;
        if (qdlVar != null) {
            this.f11751ud.setColorFilter(qdlVar.wd());
        }
        super.qdl(canvas, matrix, i10);
    }
}
