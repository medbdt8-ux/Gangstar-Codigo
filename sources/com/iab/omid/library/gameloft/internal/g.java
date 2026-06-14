package com.iab.omid.library.gameloft.internal;

import android.annotation.SuppressLint;
import android.content.Context;

/* JADX INFO: loaded from: classes7.dex */
public class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SuppressLint({"StaticFieldLeak"})
    private static g f33090b = new g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f33091a;

    private g() {
    }

    public static g b() {
        return f33090b;
    }

    public Context a() {
        return this.f33091a;
    }

    public void a(Context context) {
        this.f33091a = context != null ? context.getApplicationContext() : null;
    }
}
