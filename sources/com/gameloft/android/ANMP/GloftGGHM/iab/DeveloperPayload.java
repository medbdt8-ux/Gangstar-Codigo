package com.gameloft.android.ANMP.GloftGGHM.iab;

import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class DeveloperPayload {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19730a = "InAppBilling";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f19731b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f19732c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f19733d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f19734e;

    public DeveloperPayload(String str, String str2, String str3) {
        this.f19731b = a(str);
        this.f19732c = a(str2);
        this.f19733d = a(str3);
    }

    private String a(String str) {
        return !TextUtils.isEmpty(str) ? str : "";
    }

    private static void dbg_exception(Exception exc) {
    }

    public String getManaged() {
        return this.f19732c;
    }

    public String getReplacedSku() {
        return this.f19731b;
    }

    public String getSubscription() {
        return this.f19733d;
    }

    public String toString() {
        if (!TextUtils.isEmpty(this.f19734e)) {
            return this.f19734e;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("R", this.f19731b);
            jSONObject.put("M", this.f19732c);
            jSONObject.put(ExifInterface.LATITUDE_SOUTH, this.f19733d);
            return jSONObject.toString();
        } catch (JSONException e10) {
            dbg_exception(e10);
            return "";
        }
    }

    public DeveloperPayload(String str) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        try {
            jSONObject = new JSONObject(str);
            try {
                this.f19734e = str;
            } catch (JSONException unused) {
                this.f19734e = null;
                try {
                    jSONObject2 = new JSONObject();
                } catch (JSONException e10) {
                    e = e10;
                }
                try {
                    jSONObject2.put("I", str);
                    jSONObject = jSONObject2;
                } catch (JSONException e11) {
                    e = e11;
                    jSONObject = jSONObject2;
                    dbg_exception(e);
                }
            }
        } catch (JSONException unused2) {
            jSONObject = null;
        }
        this.f19731b = a(jSONObject.optString("R"));
        this.f19732c = a(jSONObject.optString("M"));
        this.f19733d = a(jSONObject.optString(ExifInterface.LATITUDE_SOUTH));
    }
}
