package com.iab.omid.library.vungle.internal;

import android.annotation.SuppressLint;
import android.content.Context;

/* JADX INFO: loaded from: classes7.dex */
public class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SuppressLint({"StaticFieldLeak"})
    private static g f34024b = new g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f34025a;

    private g() {
    }

    public static g b() {
        return f34024b;
    }

    public Context a() {
        return this.f34025a;
    }

    public void a(Context context) {
        this.f34025a = context != null ? context.getApplicationContext() : null;
    }
}
