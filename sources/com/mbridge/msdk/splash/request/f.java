package com.mbridge.msdk.splash.request;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes8.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f44726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f44727b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f44728c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f44729d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f44730e;

    public void a(String str) {
        this.f44727b = str;
    }

    public int b() {
        return this.f44729d;
    }

    public int c() {
        return this.f44728c;
    }

    public int d() {
        return this.f44726a;
    }

    public String e() {
        return this.f44727b;
    }

    @NonNull
    public String toString() {
        return "NativeAdvancedV3ParamsEntity{reqType=" + this.f44726a + ", session_id='" + this.f44727b + "', offset=" + this.f44728c + ", expectWidth=" + this.f44729d + ", expectHeight=" + this.f44730e + '}';
    }

    public int a() {
        return this.f44730e;
    }

    public void b(int i10) {
        this.f44729d = i10;
    }

    public void c(int i10) {
        this.f44728c = i10;
    }

    public void d(int i10) {
        this.f44726a = i10;
    }

    public void a(int i10) {
        this.f44730e = i10;
    }
}
