package com.mbridge.msdk.advanced.request;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes7.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f40258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f40259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f40260c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f40261d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f40262e;

    public void a(String str) {
        this.f40259b = str;
    }

    public int b() {
        return this.f40261d;
    }

    public int c() {
        return this.f40260c;
    }

    public int d() {
        return this.f40258a;
    }

    public String e() {
        return this.f40259b;
    }

    @NonNull
    public String toString() {
        return "NativeAdvancedV3ParamsEntity{reqType=" + this.f40258a + ", session_id='" + this.f40259b + "', offset=" + this.f40260c + ", expectWidth=" + this.f40261d + ", expectHeight=" + this.f40262e + '}';
    }

    public int a() {
        return this.f40262e;
    }

    public void b(int i10) {
        this.f40261d = i10;
    }

    public void c(int i10) {
        this.f40260c = i10;
    }

    public void d(int i10) {
        this.f40258a = i10;
    }

    public void a(int i10) {
        this.f40262e = i10;
    }
}
