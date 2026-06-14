package com.tiktok.appevents.base;

import com.singular.sdk.internal.Constants;
import com.tiktok.appevents.base.TTBaseEvent;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class TTAdRevenueEvent extends TTBaseEvent {
    public TTAdRevenueEvent(String str, JSONObject jSONObject, String str2) {
        super(str, jSONObject, str2);
    }

    public static TTBaseEvent.a newBuilder(JSONObject jSONObject) {
        TTBaseEvent.a aVar = new TTBaseEvent.a(EventName.IMPRESSION_LEVEL_AD_REVENUE.toString());
        aVar.addProperty(Constants.ADMON_REVENUE, jSONObject);
        return aVar;
    }

    public static TTBaseEvent.a newBuilder(JSONObject jSONObject, String str) {
        TTBaseEvent.a aVar = new TTBaseEvent.a(EventName.IMPRESSION_LEVEL_AD_REVENUE.toString(), str);
        aVar.addProperty(Constants.ADMON_REVENUE, jSONObject);
        return aVar;
    }
}
