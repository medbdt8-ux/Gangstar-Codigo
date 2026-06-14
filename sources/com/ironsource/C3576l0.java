package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.model.NetworkSettings;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.l0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public class C3576l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private IronSource.a f37536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f37537b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private NetworkSettings f37538c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f37539d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f37540e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private JSONObject f37541f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f37542g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f37543h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f37544i;

    public C3576l0(IronSource.a aVar, String str, int i10, JSONObject jSONObject, String str2, int i11, String str3, NetworkSettings networkSettings, int i12) {
        this.f37536a = aVar;
        this.f37537b = str;
        this.f37540e = i10;
        this.f37541f = jSONObject;
        this.f37542g = str2;
        this.f37543h = i11;
        this.f37544i = str3;
        this.f37538c = networkSettings;
        this.f37539d = i12;
    }

    public IronSource.a a() {
        return this.f37536a;
    }

    public String b() {
        return this.f37544i;
    }

    public String c() {
        return this.f37542g;
    }

    public int d() {
        return this.f37543h;
    }

    public JSONObject e() {
        return this.f37541f;
    }

    public int f() {
        return this.f37539d;
    }

    public NetworkSettings g() {
        return this.f37538c;
    }

    public int h() {
        return this.f37540e;
    }

    public String i() {
        return this.f37537b;
    }
}
