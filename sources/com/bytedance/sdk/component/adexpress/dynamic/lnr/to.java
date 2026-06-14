package com.bytedance.sdk.component.adexpress.dynamic.lnr;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes4.dex */
public class to {
    public static wd qdl(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.mzz mzzVar, com.bytedance.sdk.component.adexpress.dynamic.mml.wd wdVar, com.bytedance.sdk.component.adexpress.dynamic.mml.to toVar, com.bytedance.sdk.component.adexpress.ud.exu exuVar) {
        String strWc;
        String strBch;
        wd excVar;
        String str = null;
        if (context == null || mzzVar == null || wdVar == null) {
            return null;
        }
        strWc = wdVar.wc();
        strBch = exuVar.bch();
        strWc.hashCode();
        switch (strWc) {
            case "0":
                return new mzz(context, mzzVar, wdVar);
            case "1":
                return new lnr(context, mzzVar, wdVar);
            case "2":
                return new ud(context, mzzVar, wdVar);
            case "5":
                return wdVar.cx() == 1 ? new yt(context, mzzVar, wdVar, wdVar.mlb()) : new jtx(context, mzzVar, wdVar);
            case "6":
            case "11":
                return new rdp(context, mzzVar, wdVar);
            case "7":
            case "14":
                return new fs(context, mzzVar, wdVar);
            case "8":
                return new exu(context, mzzVar, wdVar);
            case "9":
            case "16":
                return new bjy(context, mzzVar, wdVar, strWc, toVar.qdl(), toVar.ud(), toVar.mml(), toVar.wd());
            case "10":
                return new mml(context, mzzVar, wdVar);
            case "12":
                return new jtx(context, mzzVar, wdVar);
            case "13":
                return new yt(context, mzzVar, wdVar);
            case "17":
            case "18":
                excVar = new exc(context, mzzVar, wdVar, strWc, toVar);
                break;
            case "20":
                if (!com.bytedance.sdk.component.adexpress.mml.ud()) {
                    if (!TextUtils.isEmpty(strBch)) {
                        str = strBch + "brush_mask.json";
                    }
                    excVar = new rq(context, mzzVar, wdVar, str, "20");
                    break;
                } else {
                    excVar = new rq(context, mzzVar, wdVar, strBch + "static/lotties/glass-swipe/glass-swipe.json", "20");
                    break;
                }
                break;
            case "22":
                if (!com.bytedance.sdk.component.adexpress.mml.ud()) {
                    return new jl(context, mzzVar, wdVar);
                }
                excVar = new rq(context, mzzVar, wdVar, strBch + "static/lotties/202327swiper-up-star/index.json", "22");
                break;
                break;
            case "23":
                if (!com.bytedance.sdk.component.adexpress.mml.ud()) {
                    return null;
                }
                excVar = new rq(context, mzzVar, wdVar, strBch + "static/lotties/202327swiper-up-star/click.json", "23");
                break;
                break;
            case "24":
                if (!com.bytedance.sdk.component.adexpress.mml.ud()) {
                    if (!TextUtils.isEmpty(strBch)) {
                        str = strBch + "swiper_up_star.json";
                    }
                    excVar = new rq(context, mzzVar, wdVar, str, "24");
                    break;
                } else {
                    return new qdl(context, mzzVar, wdVar);
                }
                break;
            case "25":
                if (!com.bytedance.sdk.component.adexpress.mml.ud()) {
                    return null;
                }
                excVar = new rq(context, mzzVar, wdVar, strBch + "static/lotties/gesture-slide.json", "25");
                break;
                break;
            case "29":
                return new mo(context, mzzVar, wdVar, toVar.qdl(), toVar.ud(), toVar.mml(), toVar.wd());
            default:
                return null;
        }
        return excVar;
    }
}
