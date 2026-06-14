package com.iab.omid.library.appodeal.internal;

import android.annotation.SuppressLint;
import android.content.Context;

/* JADX INFO: loaded from: classes7.dex */
public class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SuppressLint({"StaticFieldLeak"})
    private static g f32555b = new g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f32556a;

    private g() {
    }

    public static g b() {
        return f32555b;
    }

    public Context a() {
        return this.f32556a;
    }

    public void a(Context context) {
        this.f32556a = context != null ? context.getApplicationContext() : null;
    }
}
