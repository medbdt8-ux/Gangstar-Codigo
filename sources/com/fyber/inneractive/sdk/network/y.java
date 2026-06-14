package com.fyber.inneractive.sdk.network;

import android.os.Build;
import android.text.TextUtils;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.ironsource.N6;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.security.InvalidParameterException;
import java.util.HashMap;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f16359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f16360b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f16361c;

    public y(String str, String str2, String str3, Long l10, String str4, String str5, String str6, String str7) {
        String str8;
        int i10 = com.fyber.inneractive.sdk.config.k.f15345a;
        String property = System.getProperty("ia.testEnvironmentConfiguration.name");
        if (TextUtils.isEmpty(property)) {
            str8 = "https://" + IAConfigManager.O.f15238i.f15351f;
        } else if (Pattern.compile("^([01]?\\d\\d?|2[0-4]\\d|25[0-5])\\.([01]?\\d\\d?|2[0-4]\\d|25[0-5])\\.([01]?\\d\\d?|2[0-4]\\d|25[0-5])\\.([01]?\\d\\d?|2[0-4]\\d|25[0-5])$").matcher(property).matches()) {
            str8 = "https://" + property + "/simpleM2M/Event";
        } else {
            str8 = "https://" + property + ".inner-active.mobi/simpleM2M/Event";
        }
        this.f16361c = null;
        if (TextUtils.isEmpty(str8)) {
            throw new InvalidParameterException();
        }
        this.f16360b = new HashMap();
        this.f16359a = str8;
        a(str7 == null ? "8.4.0" : str7, N6.V);
        a(com.fyber.inneractive.sdk.util.o.f18820a.getPackageName(), "pkgn");
        if (IAConfigManager.d()) {
            return;
        }
        a("Android", "osn");
        a(Build.VERSION.RELEASE, N6.G);
        a(com.fyber.inneractive.sdk.util.k.j(), "model");
        a(com.fyber.inneractive.sdk.util.k.l(), "pkgv");
        a(str, "appid");
        a(str2, "session");
        a(str3, "adnt");
        a(l10, "adnt_id");
        a(str4, CampaignEx.JSON_KEY_CREATIVE_ID);
        a(str5, "adomain");
        a(str6, "campaign_id");
    }

    public final void a(Object obj, String str) {
        if (TextUtils.isEmpty(str) || obj == null) {
            return;
        }
        this.f16360b.put(str, obj);
    }
}
