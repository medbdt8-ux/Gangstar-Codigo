package com.mbridge.msdk.tracker;

import java.io.Serializable;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class e implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f45666a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private JSONObject f45669d;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private h f45674i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f45667b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f45668c = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f45672g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f45673h = 604800000;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f45675j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f45676k = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f45671f = System.currentTimeMillis();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f45670e = UUID.randomUUID().toString();

    public e(String str) {
        this.f45666a = str;
    }

    public void a(int i10) {
        this.f45668c = i10;
    }

    public void b(int i10) {
        this.f45667b = i10;
    }

    public void c(long j10) {
        this.f45671f = j10;
    }

    public long d() {
        return this.f45672g;
    }

    public String g() {
        return this.f45666a;
    }

    public int h() {
        return this.f45668c;
    }

    public JSONObject i() {
        JSONObject jSONObject = this.f45669d;
        if (jSONObject != null) {
            return jSONObject;
        }
        JSONObject jSONObject2 = new JSONObject();
        this.f45669d = jSONObject2;
        return jSONObject2;
    }

    public h j() {
        return this.f45674i;
    }

    public long k() {
        return this.f45673h;
    }

    public long l() {
        return this.f45671f;
    }

    public int m() {
        return this.f45667b;
    }

    public String n() {
        return this.f45670e;
    }

    public boolean o() {
        return this.f45676k;
    }

    public boolean p() {
        return this.f45675j;
    }

    public void a(JSONObject jSONObject) {
        this.f45669d = jSONObject;
    }

    void b(long j10) {
        this.f45673h = j10;
    }

    void a(String str) {
        this.f45670e = str;
    }

    public void a(long j10) {
        this.f45672g = j10;
    }

    public void a(h hVar) {
        this.f45674i = hVar;
    }

    public void a(boolean z10) {
        this.f45676k = z10;
    }
}
