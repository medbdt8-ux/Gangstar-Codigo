package com.iab.omid.library.fyber.internal;

import android.annotation.SuppressLint;
import android.content.Context;

/* JADX INFO: loaded from: classes7.dex */
public class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SuppressLint({"StaticFieldLeak"})
    private static g f32955b = new g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f32956a;

    private g() {
    }

    public static g b() {
        return f32955b;
    }

    public Context a() {
        return this.f32956a;
    }

    public void a(Context context) {
        this.f32956a = context != null ? context.getApplicationContext() : null;
    }
}
