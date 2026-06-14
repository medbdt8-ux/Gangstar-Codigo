package com.iab.omid.library.odeeoio.internal;

import android.annotation.SuppressLint;
import android.content.Context;

/* JADX INFO: loaded from: classes7.dex */
public class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SuppressLint({"StaticFieldLeak"})
    private static g f33755b = new g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f33756a;

    private g() {
    }

    public static g b() {
        return f33755b;
    }

    public Context a() {
        return this.f33756a;
    }

    public void a(Context context) {
        this.f33756a = context != null ? context.getApplicationContext() : null;
    }
}
