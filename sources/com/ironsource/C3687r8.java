package com.ironsource;

/* JADX INFO: renamed from: com.ironsource.r8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public class C3687r8 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f38851c = 1001;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f38852a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f38853b;

    public C3687r8(int i10, String str) {
        this.f38853b = i10;
        this.f38852a = str == null ? "" : str;
    }

    public int a() {
        return this.f38853b;
    }

    public String b() {
        return this.f38852a;
    }

    public String toString() {
        return "error - code:" + this.f38853b + ", message:" + this.f38852a;
    }
}
