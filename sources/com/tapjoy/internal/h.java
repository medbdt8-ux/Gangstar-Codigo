package com.tapjoy.internal;

import android.app.Application;
import android.content.Context;

/* JADX INFO: loaded from: classes8.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Context f53323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f53324b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final h2 f53325c = new h2();

    public static synchronized void a(Context context) {
        if (context instanceof Application) {
            f53323a = context;
        } else {
            f53323a = context.getApplicationContext();
        }
    }
}
