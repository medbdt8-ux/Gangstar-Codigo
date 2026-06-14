package com.ironsource;

/* JADX INFO: renamed from: com.ironsource.f8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public class C3483f8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f37137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f37138b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f37139c;

    public C3483f8() {
        this.f37137a = 0;
        this.f37138b = 0;
        this.f37139c = "";
    }

    public int a() {
        return this.f37138b;
    }

    public String b() {
        return this.f37139c;
    }

    public int c() {
        return this.f37137a;
    }

    public boolean d() {
        return this.f37138b > 0 && this.f37137a > 0;
    }

    public boolean e() {
        return this.f37138b == 0 && this.f37137a == 0;
    }

    public String toString() {
        return this.f37139c;
    }

    public C3483f8(int i10, int i11, String str) {
        this.f37137a = i10;
        this.f37138b = i11;
        this.f37139c = str;
    }
}
