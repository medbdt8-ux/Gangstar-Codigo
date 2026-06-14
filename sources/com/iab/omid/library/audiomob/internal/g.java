package com.iab.omid.library.audiomob.internal;

import android.annotation.SuppressLint;
import android.content.Context;

/* JADX INFO: loaded from: classes7.dex */
public class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SuppressLint({"StaticFieldLeak"})
    private static g f32690b = new g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f32691a;

    private g() {
    }

    public static g b() {
        return f32690b;
    }

    public Context a() {
        return this.f32691a;
    }

    public void a(Context context) {
        this.f32691a = context != null ? context.getApplicationContext() : null;
    }
}
