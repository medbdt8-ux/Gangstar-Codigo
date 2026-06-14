package com.bytedance.adsdk.ugeno;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.bytedance.adsdk.ugeno.core.fs;
import com.bytedance.adsdk.ugeno.mml.mo;
import com.bytedance.adsdk.ugeno.mml.tvp;
import com.bytedance.adsdk.ugeno.wd.jpc;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class ud extends com.bytedance.adsdk.ugeno.ud.qdl<com.bytedance.adsdk.ugeno.mo.ud> implements com.bytedance.adsdk.ugeno.mo.lnr {
    private boolean auu;

    /* JADX INFO: renamed from: ca, reason: collision with root package name */
    private float f11901ca;
    private int dps;
    private int eta;
    private String fge;
    private float gsp;
    private boolean gsv;
    private float hcs;

    /* JADX INFO: renamed from: hd, reason: collision with root package name */
    private boolean f11902hd;
    private float hr;
    private boolean hvi;
    private boolean iw;
    private JSONArray kj;
    private float kr;
    private boolean lme;
    private float nts;

    /* JADX INFO: renamed from: od, reason: collision with root package name */
    private float f11903od;
    private int oz;
    private int se;
    private String syy;
    private String tdy;
    private boolean uvi;

    /* JADX INFO: renamed from: vc, reason: collision with root package name */
    private int f11904vc;
    private float vm;
    private int vr;
    private float xx;
    private float ygv;

    public ud(Context context) {
        super(context);
        this.dps = 0;
        this.iw = true;
        this.lme = true;
        this.kr = 500.0f;
        this.xx = 2000.0f;
        this.syy = "slide";
        this.tdy = TtmlNode.TEXT_EMPHASIS_MARK_DOT;
        this.f11901ca = 8.0f;
        this.gsp = 8.0f;
        this.ygv = 50.0f;
        this.hr = 90.0f;
        this.f11902hd = false;
        this.se = Color.parseColor("#666666");
        this.f11904vc = Color.parseColor("#ffffff");
        this.fge = "row";
        this.hcs = 1.0f;
        this.f11903od = 0.0f;
        this.vm = 0.0f;
        this.nts = 0.0f;
        this.eta = 0;
        this.vr = 0;
        this.auu = true;
        this.gsv = false;
        this.hvi = true;
        float fQdl = jpc.qdl(this.f11910ud, 8.0f);
        this.f11901ca = fQdl;
        this.gsp = fQdl;
    }

    private void jpc(int i10) {
        tvp tvpVar = this.xdk;
        if (tvpVar == null) {
            return;
        }
        tvpVar.qdl("SwiperView://slide", Integer.valueOf(this.oz), Integer.valueOf(i10), Integer.valueOf(!this.uvi ? 1 : 0));
    }

    private void taz() {
        for (int i10 = 0; i10 < ((com.bytedance.adsdk.ugeno.ud.qdl) this).qdl.size(); i10++) {
            com.bytedance.adsdk.ugeno.ud.lnr<View> lnrVar = ((com.bytedance.adsdk.ugeno.ud.qdl) this).qdl.get(i10);
            if (lnrVar != null) {
                fs fsVar = new fs(this.f11910ud);
                qdl(fsVar);
                fsVar.qdl(this.zvv);
                ((com.bytedance.adsdk.ugeno.mo.ud) this.mzz).qdl(fsVar.qdl(lnrVar.rc(), this.mml, (JSONObject) null));
            }
        }
    }

    private int tid() {
        if (this.eta == 1) {
            List<com.bytedance.adsdk.ugeno.ud.lnr<View>> list = ((com.bytedance.adsdk.ugeno.ud.qdl) this).qdl;
            if (list != null) {
                return list.size();
            }
            return 0;
        }
        JSONArray jSONArray = this.kj;
        if (jSONArray != null) {
            return jSONArray.length();
        }
        return 0;
    }

    private void wd(int i10) {
        if (this.xdk == null) {
            return;
        }
        if (this.oz == 0 && i10 == tid() - 1) {
            this.xdk.qdl("SwiperView://reloop", 1);
            Log.d("BaseSwiper", "onPageSelected: reloop monitor FIRST_TO_LAST");
        }
        if (this.oz == tid() - 1 && i10 == 0) {
            this.xdk.qdl("SwiperView://reloop", 0);
            Log.d("BaseSwiper", "onPageSelected: reloop monitor LAST_TO_FIRST");
        }
    }

    private void zlt() {
        List<com.bytedance.adsdk.ugeno.ud.lnr<View>> list = ((com.bytedance.adsdk.ugeno.ud.qdl) this).qdl;
        if (list == null || list.isEmpty()) {
            return;
        }
        com.bytedance.adsdk.ugeno.ud.lnr<View> lnrVar = ((com.bytedance.adsdk.ugeno.ud.qdl) this).qdl.get(0);
        if (this.kj == null) {
            return;
        }
        for (int i10 = 0; i10 < this.kj.length(); i10++) {
            fs fsVar = new fs(this.f11910ud);
            qdl(fsVar);
            fsVar.qdl(this.zvv);
            try {
                JSONObject jSONObjectOptJSONObject = this.kj.optJSONObject(i10);
                if (jSONObjectOptJSONObject != null) {
                    if (jSONObjectOptJSONObject.has("$chunk")) {
                        this.mml.put("$item", jSONObjectOptJSONObject.optJSONArray("$chunk"));
                    } else {
                        this.mml.put("$item", jSONObjectOptJSONObject);
                    }
                    ((com.bytedance.adsdk.ugeno.mo.ud) this.mzz).qdl(fsVar.qdl(lnrVar.rc(), this.mml, (JSONObject) null));
                }
            } catch (Throwable unused) {
            }
        }
    }

    public void lnr() {
        ((com.bytedance.adsdk.ugeno.mo.ud) this.mzz).exu(((com.bytedance.adsdk.ugeno.mo.ud) this.mzz).getCurrentItem() + 1);
    }

    public void mml() {
        ((com.bytedance.adsdk.ugeno.mo.ud) this.mzz).exu(((com.bytedance.adsdk.ugeno.mo.ud) this.mzz).getCurrentItem() - 1);
    }

    @Override // com.bytedance.adsdk.ugeno.ud.lnr
    public View qdl() {
        com.bytedance.adsdk.ugeno.mo.ud udVar = new com.bytedance.adsdk.ugeno.mo.ud(this.f11910ud);
        this.mzz = udVar;
        udVar.qdl((mml) this);
        return this.mzz;
    }

    @Override // com.bytedance.adsdk.ugeno.ud.qdl, com.bytedance.adsdk.ugeno.ud.lnr
    public void ud() {
        super.ud();
        ((com.bytedance.adsdk.ugeno.mo.ud) this.mzz).lnr((int) this.kr).mzz(this.gsv).qdl(this.tdy).qdl(this.f11901ca).ud(this.gsp).lnr(this.ygv).mml(this.hr).ud(this.fge).qdl(this.dps).ud().mml(this.iw).qdl(this.lme).ud((int) this.kr).mml((int) this.xx).ud(this.auu).lnr(this.f11902hd).mo(this.se).mzz(this.f11904vc).jpc((int) this.vm).tvp((int) this.nts).wd((int) this.f11903od).mzz(this.hcs).lnr(this.syy).exu(this.vr);
        ((com.bytedance.adsdk.ugeno.mo.ud) this.mzz).setOnPageChangeListener(this);
        if (this.eta == 1) {
            taz();
        } else {
            zlt();
        }
        ((com.bytedance.adsdk.ugeno.mo.ud) this.mzz).lnr();
    }

    @Override // com.bytedance.adsdk.ugeno.ud.qdl
    public void qdl(com.bytedance.adsdk.ugeno.ud.lnr lnrVar) {
        if (lnrVar == null) {
            return;
        }
        ((com.bytedance.adsdk.ugeno.ud.qdl) this).qdl.add(lnrVar);
    }

    @Override // com.bytedance.adsdk.ugeno.ud.qdl
    public void qdl(com.bytedance.adsdk.ugeno.ud.lnr lnrVar, ViewGroup.LayoutParams layoutParams) {
        if (lnrVar == null) {
            return;
        }
        ((com.bytedance.adsdk.ugeno.ud.qdl) this).qdl.add(lnrVar);
    }

    @Override // com.bytedance.adsdk.ugeno.ud.lnr
    public void qdl(String str, String str2) {
        super.qdl(str, str2);
        if (TextUtils.isEmpty(str)) {
        }
        str.hashCode();
        switch (str) {
            case "startIndex":
                this.vr = com.bytedance.adsdk.ugeno.wd.lnr.qdl(str2, 0);
                break;
            case "indicatorColor":
                this.se = com.bytedance.adsdk.ugeno.wd.qdl.qdl(str2, this.se);
                break;
            case "indicatorStyle":
                this.tdy = str2;
                break;
            case "indicatorWidth":
                this.f11901ca = jpc.qdl(this.f11910ud, com.bytedance.adsdk.ugeno.wd.lnr.qdl(str2, 8.0f));
                break;
            case "indicatorHeight":
                this.gsp = jpc.qdl(this.f11910ud, com.bytedance.adsdk.ugeno.wd.lnr.qdl(str2, 8.0f));
                break;
            case "nextMargin":
                this.nts = jpc.qdl(this.f11910ud, com.bytedance.adsdk.ugeno.wd.lnr.qdl(str2, 0.0f));
                break;
            case "driveMode":
                this.eta = com.bytedance.adsdk.ugeno.wd.lnr.qdl(str2, 0);
                break;
            case "effect":
                this.syy = str2;
                break;
            case "direction":
                if (TextUtils.equals(str2, "vertical")) {
                    this.dps = 1;
                    break;
                } else {
                    this.dps = 0;
                    break;
                }
                break;
            case "disableOnInteraction":
                this.gsv = com.bytedance.adsdk.ugeno.wd.lnr.qdl(str2, false);
                break;
            case "indicator":
                this.f11902hd = com.bytedance.adsdk.ugeno.wd.lnr.qdl(str2, false);
                break;
            case "indicatorX":
                this.ygv = com.bytedance.adsdk.ugeno.wd.lnr.qdl(str2, 50.0f);
                break;
            case "indicatorY":
                this.hr = com.bytedance.adsdk.ugeno.wd.lnr.qdl(str2, 90.0f);
                break;
            case "previousMargin":
                this.vm = jpc.qdl(this.f11910ud, com.bytedance.adsdk.ugeno.wd.lnr.qdl(str2, 0.0f));
                break;
            case "loop":
                this.iw = com.bytedance.adsdk.ugeno.wd.lnr.qdl(str2, true);
                break;
            case "delay":
                this.xx = com.bytedance.adsdk.ugeno.wd.lnr.qdl(str2, 2000.0f);
                break;
            case "speed":
                this.kr = com.bytedance.adsdk.ugeno.wd.lnr.qdl(str2, 500.0f);
                break;
            case "indicatorDirection":
                this.fge = str2;
                break;
            case "allowTouchMove":
                this.auu = com.bytedance.adsdk.ugeno.wd.lnr.qdl(str2, true);
                break;
            case "pageCount":
                this.hcs = com.bytedance.adsdk.ugeno.wd.lnr.qdl(str2, 1.0f);
                break;
            case "pageMargin":
                this.f11903od = jpc.qdl(this.f11910ud, com.bytedance.adsdk.ugeno.wd.lnr.qdl(str2, 0.0f));
                break;
            case "indicatorSelectedColor":
                this.f11904vc = com.bytedance.adsdk.ugeno.wd.qdl.qdl(str2, this.f11904vc);
                break;
            case "autoplay":
                this.lme = com.bytedance.adsdk.ugeno.wd.lnr.qdl(str2, true);
                break;
            case "dataList":
                this.kj = com.bytedance.adsdk.ugeno.wd.ud.qdl(str2, (JSONArray) null);
                break;
        }
    }

    public void qdl(int i10) {
        if (((com.bytedance.adsdk.ugeno.mo.ud) this.mzz).getCurrentItem() != i10) {
            ((com.bytedance.adsdk.ugeno.mo.ud) this.mzz).exu(i10);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.mo.lnr
    public void qdl(boolean z10, int i10, float f10, int i11) {
        Log.d("BaseSwiper", "onPageScrolled: loop=" + z10 + "; position=" + i10 + "; positionOffset=" + f10 + "; positionOffsetPixels=" + i11);
        qdl(z10, i10, f10);
    }

    @Override // com.bytedance.adsdk.ugeno.mo.lnr
    public void qdl(boolean z10, int i10, int i11, boolean z11, boolean z12) {
        if (this.oz != i10) {
            wd(i10);
            jpc(i10);
            this.oz = i10;
        }
        Log.d("BaseSwiper", "onPageSelected: loop=" + z10 + "; position=" + i10 + "; loopPosition=" + i11 + "; isFirst=" + z11 + "; isLast=" + z12);
    }

    @Override // com.bytedance.adsdk.ugeno.mo.lnr
    public void qdl(boolean z10, int i10) {
        if (i10 == 0) {
            if (!z10) {
                this.hvi = true;
            }
            this.uvi = false;
        } else if (i10 == 1) {
            this.uvi = true;
        }
        Log.d("BaseSwiper", "onPageScrollStateChanged: loop=" + z10 + "; state=" + i10);
    }

    private void qdl(boolean z10, int i10, float f10) {
        if (this.xdk != null && !z10 && i10 == tid() - 1 && f10 == 0.0f && this.hvi) {
            this.xdk.qdl("SwiperView://finish", new Object[0]);
            Log.d("BaseSwiper", "onPageScrolled: finish monitor");
            this.hvi = false;
        }
    }

    private void qdl(fs fsVar) {
        if (this.gsv) {
            fsVar.qdl(new com.bytedance.adsdk.ugeno.core.mzz() { // from class: com.bytedance.adsdk.ugeno.ud.1
                @Override // com.bytedance.adsdk.ugeno.core.mzz
                public void qdl(com.bytedance.adsdk.ugeno.ud.lnr lnrVar, String str, List<mo.qdl> list) {
                    if ((TextUtils.equals(str, "tap") || TextUtils.equals(str, "slide") || TextUtils.equals(str, "touchStart") || TextUtils.equals(str, "touchEnd")) && ((com.bytedance.adsdk.ugeno.ud.lnr) ud.this).mzz != null) {
                        ((com.bytedance.adsdk.ugeno.mo.ud) ((com.bytedance.adsdk.ugeno.ud.lnr) ud.this).mzz).mo();
                    }
                }
            });
        }
    }
}
