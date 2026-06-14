package com.applovin.impl;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public class p4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f8625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f8626b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f8627c;

    p4(String str, String str2, Context context) {
        this.f8625a = str.replace("android.permission.", "");
        this.f8626b = str2;
        this.f8627c = o0.a(str, context);
    }

    public String a() {
        return this.f8626b;
    }

    public String b() {
        return this.f8625a;
    }

    public boolean c() {
        return this.f8627c;
    }
}
