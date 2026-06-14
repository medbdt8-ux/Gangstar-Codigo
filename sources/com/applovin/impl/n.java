package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAdFormat;
import com.facebook.internal.AnalyticsEvents;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class n implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f8384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f8385b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final MaxAdFormat f8386c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final o f8387d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f8388e;

    public n(JSONObject jSONObject, Map map, com.applovin.impl.sdk.k kVar) {
        this.f8384a = JsonUtils.getString(jSONObject, "name", "");
        this.f8385b = JsonUtils.getString(jSONObject, "display_name", "");
        this.f8386c = MaxAdFormat.formatFromString(JsonUtils.getString(jSONObject, "format", null));
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, "waterfalls", new JSONArray());
        this.f8388e = new ArrayList(jSONArray.length());
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONArray, i10, (JSONObject) null);
            if (jSONObject2 != null) {
                this.f8388e.add(new o(jSONObject2, map, this.f8386c, kVar));
            }
        }
        this.f8387d = this.f8388e.isEmpty() ? null : (o) this.f8388e.get(0);
    }

    public MaxAdFormat a() {
        return this.f8386c;
    }

    public String b() {
        MaxAdFormat maxAdFormat = this.f8386c;
        return maxAdFormat != null ? maxAdFormat.getLabel() : AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN;
    }

    public String c() {
        return this.f8384a;
    }

    public String d() {
        return this.f8385b;
    }

    public String e() {
        return "\n---------- " + this.f8385b + " ----------\nIdentifier - " + this.f8384a + "\nFormat     - " + b();
    }

    public o f() {
        return this.f8387d;
    }

    public List g() {
        return this.f8388e;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(n nVar) {
        return this.f8385b.compareToIgnoreCase(nVar.f8385b);
    }
}
