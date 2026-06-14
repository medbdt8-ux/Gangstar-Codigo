package com.iab.omid.library.mmadbridge.internal;

import android.annotation.SuppressLint;
import android.content.Context;

/* JADX INFO: loaded from: classes7.dex */
public class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SuppressLint({"StaticFieldLeak"})
    private static g f33620b = new g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f33621a;

    private g() {
    }

    public static g b() {
        return f33620b;
    }

    public Context a() {
        return this.f33621a;
    }

    public void a(Context context) {
        this.f33621a = context != null ? context.getApplicationContext() : null;
    }
}
