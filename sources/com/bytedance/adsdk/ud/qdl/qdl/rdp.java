package com.bytedance.adsdk.ud.qdl.qdl;

import android.graphics.Path;
import android.graphics.PointF;
import com.bytedance.adsdk.ud.lnr.ud.exc;
import com.bytedance.adsdk.ud.lnr.ud.to;
import com.bytedance.adsdk.ud.qdl.ud.qdl;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class rdp implements exu, rq, qdl.InterfaceC0171qdl {
    private boolean bjy;
    private final com.bytedance.adsdk.ud.qdl.ud.qdl<?, Float> exu;
    private final com.bytedance.adsdk.ud.qdl.ud.qdl<?, Float> fs;
    private final com.bytedance.adsdk.ud.qdl.ud.qdl<?, PointF> jpc;
    private final com.bytedance.adsdk.ud.tvp lnr;
    private final to.qdl mml;
    private final boolean mo;
    private final boolean mzz;
    private final Path qdl = new Path();
    private final ud rdp = new ud();
    private final com.bytedance.adsdk.ud.qdl.ud.qdl<?, Float> rq;
    private final com.bytedance.adsdk.ud.qdl.ud.qdl<?, Float> to;
    private final com.bytedance.adsdk.ud.qdl.ud.qdl<?, Float> tvp;

    /* JADX INFO: renamed from: ud, reason: collision with root package name */
    private final String f11754ud;

    /* JADX INFO: renamed from: wd, reason: collision with root package name */
    private final com.bytedance.adsdk.ud.qdl.ud.qdl<?, Float> f11755wd;

    /* JADX INFO: renamed from: com.bytedance.adsdk.ud.qdl.qdl.rdp$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] qdl;

        static {
            int[] iArr = new int[to.qdl.values().length];
            qdl = iArr;
            try {
                iArr[to.qdl.STAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                qdl[to.qdl.POLYGON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public rdp(com.bytedance.adsdk.ud.tvp tvpVar, com.bytedance.adsdk.ud.lnr.lnr.qdl qdlVar, com.bytedance.adsdk.ud.lnr.ud.to toVar) {
        this.lnr = tvpVar;
        this.f11754ud = toVar.qdl();
        to.qdl qdlVarUd = toVar.ud();
        this.mml = qdlVarUd;
        this.mzz = toVar.to();
        this.mo = toVar.rq();
        com.bytedance.adsdk.ud.qdl.ud.qdl<Float, Float> qdlVarQdl = toVar.lnr().qdl();
        this.f11755wd = qdlVarQdl;
        com.bytedance.adsdk.ud.qdl.ud.qdl<PointF, PointF> qdlVarQdl2 = toVar.mml().qdl();
        this.jpc = qdlVarQdl2;
        com.bytedance.adsdk.ud.qdl.ud.qdl<Float, Float> qdlVarQdl3 = toVar.mzz().qdl();
        this.tvp = qdlVarQdl3;
        com.bytedance.adsdk.ud.qdl.ud.qdl<Float, Float> qdlVarQdl4 = toVar.wd().qdl();
        this.rq = qdlVarQdl4;
        com.bytedance.adsdk.ud.qdl.ud.qdl<Float, Float> qdlVarQdl5 = toVar.tvp().qdl();
        this.exu = qdlVarQdl5;
        to.qdl qdlVar2 = to.qdl.STAR;
        if (qdlVarUd == qdlVar2) {
            this.to = toVar.mo().qdl();
            this.fs = toVar.jpc().qdl();
        } else {
            this.to = null;
            this.fs = null;
        }
        qdlVar.qdl(qdlVarQdl);
        qdlVar.qdl(qdlVarQdl2);
        qdlVar.qdl(qdlVarQdl3);
        qdlVar.qdl(qdlVarQdl4);
        qdlVar.qdl(qdlVarQdl5);
        if (qdlVarUd == qdlVar2) {
            qdlVar.qdl(this.to);
            qdlVar.qdl(this.fs);
        }
        qdlVarQdl.qdl(this);
        qdlVarQdl2.qdl(this);
        qdlVarQdl3.qdl(this);
        qdlVarQdl4.qdl(this);
        qdlVarQdl5.qdl(this);
        if (qdlVarUd == qdlVar2) {
            this.to.qdl(this);
            this.fs.qdl(this);
        }
    }

    private void lnr() {
        int i10;
        float f10;
        float f11;
        double d10;
        float fSin;
        float f12;
        float f13;
        float f14;
        double d11;
        float f15;
        float f16;
        float f17;
        double d12;
        float fFloatValue = this.f11755wd.wd().floatValue();
        double radians = Math.toRadians((this.tvp == null ? 0.0d : r2.wd().floatValue()) - 90.0d);
        double d13 = fFloatValue;
        float f18 = (float) (6.283185307179586d / d13);
        if (this.mo) {
            f18 *= -1.0f;
        }
        float f19 = f18 / 2.0f;
        float f20 = fFloatValue - ((int) fFloatValue);
        int i11 = (f20 > 0.0f ? 1 : (f20 == 0.0f ? 0 : -1));
        if (i11 != 0) {
            radians += (double) ((1.0f - f20) * f19);
        }
        float fFloatValue2 = this.rq.wd().floatValue();
        float fFloatValue3 = this.to.wd().floatValue();
        com.bytedance.adsdk.ud.qdl.ud.qdl<?, Float> qdlVar = this.fs;
        float fFloatValue4 = qdlVar != null ? qdlVar.wd().floatValue() / 100.0f : 0.0f;
        com.bytedance.adsdk.ud.qdl.ud.qdl<?, Float> qdlVar2 = this.exu;
        float fFloatValue5 = qdlVar2 != null ? qdlVar2.wd().floatValue() / 100.0f : 0.0f;
        if (i11 != 0) {
            f12 = ((fFloatValue2 - fFloatValue3) * f20) + fFloatValue3;
            i10 = i11;
            double d14 = f12;
            float fCos = (float) (d14 * Math.cos(radians));
            fSin = (float) (d14 * Math.sin(radians));
            this.qdl.moveTo(fCos, fSin);
            d10 = radians + ((double) ((f18 * f20) / 2.0f));
            f10 = fCos;
            f11 = f19;
        } else {
            i10 = i11;
            double d15 = fFloatValue2;
            float fCos2 = (float) (Math.cos(radians) * d15);
            float fSin2 = (float) (d15 * Math.sin(radians));
            this.qdl.moveTo(fCos2, fSin2);
            f10 = fCos2;
            f11 = f19;
            d10 = radians + ((double) f11);
            fSin = fSin2;
            f12 = 0.0f;
        }
        double dCeil = Math.ceil(d13) * 2.0d;
        int i12 = 0;
        float f21 = f11;
        float f22 = f10;
        boolean z10 = false;
        while (true) {
            double d16 = i12;
            if (d16 >= dCeil) {
                PointF pointFWd = this.jpc.wd();
                this.qdl.offset(pointFWd.x, pointFWd.y);
                this.qdl.close();
                return;
            }
            float f23 = z10 ? fFloatValue2 : fFloatValue3;
            if (f12 == 0.0f || d16 != dCeil - 2.0d) {
                f13 = f18;
                f14 = f21;
            } else {
                f13 = f18;
                f14 = (f18 * f20) / 2.0f;
            }
            if (f12 == 0.0f || d16 != dCeil - 1.0d) {
                d11 = d16;
                f15 = f12;
                f12 = f23;
            } else {
                d11 = d16;
                f15 = f12;
            }
            double d17 = f12;
            double d18 = dCeil;
            float fCos3 = (float) (d17 * Math.cos(d10));
            float fSin3 = (float) (d17 * Math.sin(d10));
            if (fFloatValue4 == 0.0f && fFloatValue5 == 0.0f) {
                this.qdl.lineTo(fCos3, fSin3);
                d12 = d10;
                f16 = fFloatValue4;
                f17 = fFloatValue5;
            } else {
                f16 = fFloatValue4;
                double dAtan2 = (float) (Math.atan2(fSin, f22) - 1.5707963267948966d);
                float fCos4 = (float) Math.cos(dAtan2);
                float fSin4 = (float) Math.sin(dAtan2);
                f17 = fFloatValue5;
                d12 = d10;
                double dAtan22 = (float) (Math.atan2(fSin3, fCos3) - 1.5707963267948966d);
                float fCos5 = (float) Math.cos(dAtan22);
                float fSin5 = (float) Math.sin(dAtan22);
                float f24 = z10 ? f16 : f17;
                float f25 = z10 ? f17 : f16;
                float f26 = (z10 ? fFloatValue3 : fFloatValue2) * f24 * 0.47829f;
                float f27 = fCos4 * f26;
                float f28 = f26 * fSin4;
                float f29 = (z10 ? fFloatValue2 : fFloatValue3) * f25 * 0.47829f;
                float f30 = fCos5 * f29;
                float f31 = f29 * fSin5;
                if (i10 != 0) {
                    if (i12 == 0) {
                        f27 *= f20;
                        f28 *= f20;
                    } else if (d11 == d18 - 1.0d) {
                        f30 *= f20;
                        f31 *= f20;
                    }
                }
                this.qdl.cubicTo(f22 - f27, fSin - f28, fCos3 + f30, fSin3 + f31, fCos3, fSin3);
            }
            d10 = d12 + ((double) f14);
            z10 = !z10;
            i12++;
            f22 = fCos3;
            fSin = fSin3;
            fFloatValue5 = f17;
            fFloatValue4 = f16;
            f12 = f15;
            f18 = f13;
            dCeil = d18;
        }
    }

    private void mzz() {
        int i10;
        double d10;
        double d11;
        double d12;
        int iFloor = (int) Math.floor(this.f11755wd.wd().floatValue());
        double radians = Math.toRadians((this.tvp == null ? 0.0d : r2.wd().floatValue()) - 90.0d);
        double d13 = iFloor;
        float fFloatValue = this.exu.wd().floatValue() / 100.0f;
        float fFloatValue2 = this.rq.wd().floatValue();
        double d14 = fFloatValue2;
        float fCos = (float) (Math.cos(radians) * d14);
        float fSin = (float) (Math.sin(radians) * d14);
        this.qdl.moveTo(fCos, fSin);
        double d15 = (float) (6.283185307179586d / d13);
        double d16 = radians + d15;
        double dCeil = Math.ceil(d13);
        int i11 = 0;
        while (i11 < dCeil) {
            float fCos2 = (float) (Math.cos(d16) * d14);
            double d17 = dCeil;
            float fSin2 = (float) (d14 * Math.sin(d16));
            if (fFloatValue != 0.0f) {
                d11 = d14;
                i10 = i11;
                d10 = d16;
                double dAtan2 = (float) (Math.atan2(fSin, fCos) - 1.5707963267948966d);
                float fCos3 = (float) Math.cos(dAtan2);
                float fSin3 = (float) Math.sin(dAtan2);
                d12 = d15;
                double dAtan22 = (float) (Math.atan2(fSin2, fCos2) - 1.5707963267948966d);
                float f10 = fFloatValue2 * fFloatValue * 0.25f;
                this.qdl.cubicTo(fCos - (fCos3 * f10), fSin - (fSin3 * f10), fCos2 + (((float) Math.cos(dAtan22)) * f10), fSin2 + (f10 * ((float) Math.sin(dAtan22))), fCos2, fSin2);
            } else {
                i10 = i11;
                d10 = d16;
                d11 = d14;
                d12 = d15;
                this.qdl.lineTo(fCos2, fSin2);
            }
            d16 = d10 + d12;
            i11 = i10 + 1;
            fSin = fSin2;
            fCos = fCos2;
            dCeil = d17;
            d14 = d11;
            d15 = d12;
        }
        PointF pointFWd = this.jpc.wd();
        this.qdl.offset(pointFWd.x, pointFWd.y);
        this.qdl.close();
    }

    private void ud() {
        this.bjy = false;
        this.lnr.invalidateSelf();
    }

    @Override // com.bytedance.adsdk.ud.qdl.qdl.exu
    public Path mml() {
        if (this.bjy) {
            return this.qdl;
        }
        this.qdl.reset();
        if (this.mzz) {
            this.bjy = true;
            return this.qdl;
        }
        int i10 = AnonymousClass1.qdl[this.mml.ordinal()];
        if (i10 == 1) {
            lnr();
        } else if (i10 == 2) {
            mzz();
        }
        this.qdl.close();
        this.rdp.qdl(this.qdl);
        this.bjy = true;
        return this.qdl;
    }

    @Override // com.bytedance.adsdk.ud.qdl.ud.qdl.InterfaceC0171qdl
    public void qdl() {
        ud();
    }

    @Override // com.bytedance.adsdk.ud.qdl.qdl.lnr
    public void qdl(List<lnr> list, List<lnr> list2) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            lnr lnrVar = list.get(i10);
            if (lnrVar instanceof jyq) {
                jyq jyqVar = (jyq) lnrVar;
                if (jyqVar.ud() == exc.qdl.SIMULTANEOUSLY) {
                    this.rdp.qdl(jyqVar);
                    jyqVar.qdl(this);
                }
            }
        }
    }
}
