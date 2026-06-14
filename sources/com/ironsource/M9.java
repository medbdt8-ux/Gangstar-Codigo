package com.ironsource;

import androidx.annotation.Nullable;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sdk.utils.SDKUtils;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class M9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f35328a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f35332e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Map<String, String> f35333f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Ec f35334g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f35335h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f35329b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f35330c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private C3483f8 f35331d = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected boolean f35336i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected String f35337j = null;

    public M9(String str, Ec ec2) throws NullPointerException {
        this.f35328a = SDKUtils.requireNonEmptyOrNull(str, "Instance name can't be null");
        this.f35334g = (Ec) SDKUtils.requireNonNull(ec2, "AdListener name can't be null");
    }

    public M9 a(boolean z10) {
        this.f35330c = z10;
        return this;
    }

    public M9 b(boolean z10) {
        this.f35336i = z10;
        return this;
    }

    public M9 c() {
        this.f35329b = true;
        return this;
    }

    public M9 a(C3483f8 c3483f8) {
        this.f35331d = c3483f8;
        return this;
    }

    public M9 b(@Nullable String str) {
        this.f35337j = str;
        return this;
    }

    public M9 c(boolean z10) {
        this.f35335h = z10;
        return this;
    }

    public M9 a(String str) {
        this.f35332e = str;
        return this;
    }

    public String b() {
        String str = this.f35332e;
        if (str != null) {
            return str;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", this.f35328a);
            jSONObject.put("rewarded", this.f35329b);
        } catch (JSONException e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
        return (this.f35330c || this.f35335h) ? W9.a() : W9.a(jSONObject);
    }

    public M9 a(Map<String, String> map) {
        this.f35333f = map;
        return this;
    }

    public L9 a() {
        return new L9(b(), this.f35328a, this.f35329b, this.f35330c, this.f35335h, this.f35336i, this.f35337j, this.f35333f, this.f35334g, this.f35331d);
    }
}
