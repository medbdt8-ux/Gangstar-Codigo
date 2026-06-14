package com.ironsource;

import android.text.TextUtils;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
abstract class AbstractC3457e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f36979a = "eventId";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f36980b = "timestamp";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f36981c = "InterstitialEvents";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f36982d = "events";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f36983e = "events";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    JSONObject f36984f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f36985g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f36986h;

    AbstractC3457e() {
    }

    private String a(int i10) {
        return i10 != 2 ? "events" : "InterstitialEvents";
    }

    protected abstract String a();

    public abstract String a(ArrayList<C3820z5> arrayList, JSONObject jSONObject);

    String b() {
        return TextUtils.isEmpty(this.f36986h) ? a() : this.f36986h;
    }

    public abstract String c();

    JSONObject a(C3820z5 c3820z5) {
        JSONObject jSONObject;
        try {
            String strA = c3820z5.a();
            if (!TextUtils.isEmpty(strA)) {
                jSONObject = new JSONObject(strA);
            } else {
                jSONObject = new JSONObject();
            }
            jSONObject.put("eventId", c3820z5.c());
            jSONObject.put("timestamp", c3820z5.d());
            return jSONObject;
        } catch (JSONException e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
            return null;
        }
    }

    String a(JSONArray jSONArray) {
        try {
            if (this.f36984f != null) {
                JSONObject jSONObject = new JSONObject(this.f36984f.toString());
                jSONObject.put("timestamp", IronSourceUtils.e());
                jSONObject.put(a(this.f36985g), jSONArray);
                return jSONObject.toString();
            }
        } catch (Exception e10) {
            C3633o4.d().a(e10);
        }
        return "";
    }

    void a(String str) {
        this.f36986h = str;
    }
}
