package com.bytedance.adsdk.ugeno;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.adsdk.ugeno.core.fs;
import com.bytedance.adsdk.ugeno.wd.jpc;
import com.singular.sdk.internal.Constants;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class lnr extends com.bytedance.adsdk.ugeno.ud.qdl<com.bytedance.adsdk.ugeno.mo.ud> {

    /* JADX INFO: renamed from: ca, reason: collision with root package name */
    private int f11838ca;
    private String dps;
    private float fge;
    private int gsp;

    /* JADX INFO: renamed from: hd, reason: collision with root package name */
    private com.bytedance.adsdk.ugeno.ud.lnr f11839hd;
    private JSONArray hr;
    private boolean iw;
    private float kr;
    private boolean lme;
    private float se;
    private String syy;
    private boolean tdy;

    /* JADX INFO: renamed from: vc, reason: collision with root package name */
    private float f11840vc;
    private float xx;
    private float ygv;

    public lnr(Context context) {
        super(context);
        this.iw = true;
        this.lme = true;
        this.kr = 0.0f;
        this.xx = 2000.0f;
        this.syy = Constants.NORMAL;
        this.tdy = true;
        this.f11838ca = Color.parseColor("#666666");
        this.gsp = Color.parseColor("#ffffff");
    }

    @Override // com.bytedance.adsdk.ugeno.ud.lnr
    public void qdl(JSONObject jSONObject) {
    }

    @Override // com.bytedance.adsdk.ugeno.ud.qdl, com.bytedance.adsdk.ugeno.ud.lnr
    public void ud() {
        super.ud();
        JSONArray jSONArray = this.hr;
        if (jSONArray == null || jSONArray.length() <= 0) {
            return;
        }
        ((com.bytedance.adsdk.ugeno.mo.ud) this.mzz).wd((int) this.se).jpc((int) this.f11840vc).tvp((int) this.fge).lnr(this.tdy).mzz(this.gsp).mo(this.f11838ca).lnr(this.syy).mml(this.iw).mzz(this.ygv).qdl(this.lme).mml((int) this.xx).lnr(this.tdy);
        for (int i10 = 0; i10 < this.hr.length(); i10++) {
            fs fsVar = new fs(this.f11910ud);
            fsVar.qdl(this.zvv);
            com.bytedance.adsdk.ugeno.ud.lnr<View> lnrVarUd = fsVar.ud(this.f11839hd.rc(), (com.bytedance.adsdk.ugeno.ud.lnr<View>) null);
            fsVar.ud(this.hr.optJSONObject(i10));
            ((com.bytedance.adsdk.ugeno.mo.ud) this.mzz).qdl(lnrVarUd);
        }
        if (this.lme) {
            ((com.bytedance.adsdk.ugeno.mo.ud) this.mzz).lnr();
        }
    }

    @Override // com.bytedance.adsdk.ugeno.ud.lnr
    public View qdl() {
        com.bytedance.adsdk.ugeno.mo.ud udVar = new com.bytedance.adsdk.ugeno.mo.ud(this.f11910ud);
        this.mzz = udVar;
        udVar.qdl((mml) this);
        return this.mzz;
    }

    public void qdl(com.bytedance.adsdk.ugeno.mo.lnr lnrVar) {
        T t10 = this.mzz;
        if (t10 != 0) {
            ((com.bytedance.adsdk.ugeno.mo.ud) t10).setOnPageChangeListener(lnrVar);
        }
    }

    public void qdl(int i10) {
        T t10 = this.mzz;
        if (t10 != 0) {
            ((com.bytedance.adsdk.ugeno.mo.ud) t10).exu(i10);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.ud.qdl
    public void qdl(com.bytedance.adsdk.ugeno.ud.lnr lnrVar) {
        this.f11839hd = lnrVar;
    }

    @Override // com.bytedance.adsdk.ugeno.ud.lnr
    public void qdl(String str, String str2) {
        super.qdl(str, str2);
        if (TextUtils.isEmpty(str)) {
        }
        str.hashCode();
        switch (str) {
            case "delayStart":
                this.kr = com.bytedance.adsdk.ugeno.wd.lnr.qdl(str2, 0.0f);
                break;
            case "indicatorColor":
                this.f11838ca = com.bytedance.adsdk.ugeno.wd.qdl.qdl(str2);
                break;
            case "nextMargin":
                this.fge = jpc.qdl(this.f11910ud, com.bytedance.adsdk.ugeno.wd.lnr.qdl(str2, 0.0f));
                break;
            case "effect":
                this.syy = str2;
                break;
            case "direction":
                this.dps = str2;
                break;
            case "indicator":
                this.tdy = com.bytedance.adsdk.ugeno.wd.lnr.qdl(str2, true);
                break;
            case "previousMargin":
                this.f11840vc = jpc.qdl(this.f11910ud, com.bytedance.adsdk.ugeno.wd.lnr.qdl(str2, 0.0f));
                break;
            case "loop":
                this.iw = com.bytedance.adsdk.ugeno.wd.lnr.qdl(str2, true);
                break;
            case "speed":
                this.xx = com.bytedance.adsdk.ugeno.wd.lnr.qdl(str2, 500.0f);
                break;
            case "pageCount":
                this.ygv = com.bytedance.adsdk.ugeno.wd.lnr.qdl(str2, 1.0f);
                break;
            case "pageMargin":
                this.se = jpc.qdl(this.f11910ud, com.bytedance.adsdk.ugeno.wd.lnr.qdl(str2, 0.0f));
                break;
            case "indicatorSelectedColor":
                this.gsp = com.bytedance.adsdk.ugeno.wd.qdl.qdl(str2);
                break;
            case "autoplay":
                this.lme = com.bytedance.adsdk.ugeno.wd.lnr.qdl(str2, true);
                break;
            case "dataList":
                this.hr = com.bytedance.adsdk.ugeno.wd.ud.qdl(str2, (JSONArray) null);
                break;
        }
    }
}
