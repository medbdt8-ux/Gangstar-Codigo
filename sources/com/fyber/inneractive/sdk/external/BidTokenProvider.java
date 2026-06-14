package com.fyber.inneractive.sdk.external;

import android.text.TextUtils;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.config.o;
import com.fyber.inneractive.sdk.network.t;
import com.fyber.inneractive.sdk.network.w;
import com.fyber.inneractive.sdk.util.IAlog;
import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class BidTokenProvider {
    public static String getBidderToken() {
        if (!InneractiveAdManager.wasInitialized()) {
            IAlog.b("BidTokenProvider: Cannot generate token. Please init Fyber Marketplace SDK.", new Object[0]);
            return null;
        }
        com.fyber.inneractive.sdk.bidder.b bVar = com.fyber.inneractive.sdk.bidder.b.f15107h;
        bVar.getClass();
        if (IAConfigManager.d()) {
            IAlog.a("%sTCF purpose 1 disabled, returning null", IAlog.a(bVar));
            return null;
        }
        if (bVar.f15112e.get() == null) {
            IAConfigManager.b();
            synchronized (bVar.f15114g) {
                bVar.b();
            }
        } else {
            bVar.d();
        }
        String str = (String) bVar.f15112e.get();
        IAConfigManager iAConfigManager = IAConfigManager.O;
        String str2 = iAConfigManager.f15241l;
        o oVar = iAConfigManager.f15250u.f15418b;
        String str3 = "token_size_limit";
        int iA = oVar.a("token_size_limit", 4000, 1);
        if (!TextUtils.isEmpty(str2)) {
            str3 = "token_size_limit_" + str2.toLowerCase(Locale.US);
        }
        int iA2 = oVar.a(str3, iA, 1);
        if (str == null || str.getBytes().length <= iA2) {
            IAlog.c("token = %s", str);
            return str;
        }
        w wVar = new w(t.TOKEN_EXCEEDS_LIMIT);
        JSONObject jSONObject = new JSONObject();
        if (TextUtils.isEmpty(str2)) {
            str2 = "unknown";
        }
        try {
            jSONObject.put("mediator", str2);
        } catch (Exception unused) {
            IAlog.f("Got exception adding param to json object: %s, %s", "mediator", str2);
        }
        Integer numValueOf = Integer.valueOf(str.getBytes().length);
        try {
            jSONObject.put("token_size", numValueOf);
        } catch (Exception unused2) {
            IAlog.f("Got exception adding param to json object: %s, %s", "token_size", numValueOf);
        }
        Integer numValueOf2 = Integer.valueOf(iA2);
        try {
            jSONObject.put("token_limit", numValueOf2);
        } catch (Exception unused3) {
            IAlog.f("Got exception adding param to json object: %s, %s", "token_limit", numValueOf2);
        }
        wVar.f16353f.put(jSONObject);
        wVar.a((String) null);
        IAlog.c("token exceeds the limit, returning null", new Object[0]);
        return null;
    }
}
