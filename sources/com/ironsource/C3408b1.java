package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.b1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public class C3408b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private NetworkSettings f36475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private JSONObject f36476b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private IronSource.a f36477c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f36478d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f36479e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f36480f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f36481g;

    public C3408b1(NetworkSettings networkSettings, JSONObject jSONObject, IronSource.a aVar) {
        this.f36475a = networkSettings;
        this.f36476b = jSONObject;
        int iOptInt = jSONObject.optInt("instanceType");
        this.f36480f = iOptInt;
        this.f36478d = iOptInt == 2;
        this.f36479e = jSONObject.optBoolean(IronSourceConstants.EARLY_INIT_FIELD);
        this.f36481g = jSONObject.optInt("maxAdsPerSession", 99);
        this.f36477c = aVar;
    }

    public String a() {
        return this.f36475a.getAdSourceNameForEvents();
    }

    public IronSource.a b() {
        return this.f36477c;
    }

    public JSONObject c() {
        return this.f36476b;
    }

    public int d() {
        return this.f36480f;
    }

    public int e() {
        return this.f36481g;
    }

    public String f() {
        return this.f36475a.getProviderName();
    }

    public String g() {
        return this.f36475a.getProviderTypeForReflection();
    }

    public NetworkSettings h() {
        return this.f36475a;
    }

    public String i() {
        return this.f36475a.getSubProviderId();
    }

    public boolean j() {
        return this.f36478d;
    }

    public boolean k() {
        return this.f36479e;
    }
}
