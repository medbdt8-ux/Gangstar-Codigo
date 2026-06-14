package com.ironsource.mediationsdk.logger;

import com.applovin.sdk.AppLovinEventTypes;
import com.ironsource.C3633o4;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private IronSourceLogger.IronSourceTag f38127a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f38128b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f38129c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f38130d;

    public b(IronSourceLogger.IronSourceTag ironSourceTag, String str, String str2, int i10) {
        this.f38127a = ironSourceTag;
        this.f38128b = str;
        this.f38129c = str2;
        this.f38130d = i10;
    }

    public int a() {
        return this.f38130d;
    }

    public JSONObject b() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("timestamp", this.f38128b);
            jSONObject.put("tag", this.f38127a);
            jSONObject.put(AppLovinEventTypes.USER_COMPLETED_LEVEL, this.f38130d);
            jSONObject.put("message", this.f38129c);
        } catch (JSONException e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
        return jSONObject;
    }
}
