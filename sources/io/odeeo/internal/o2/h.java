package io.odeeo.internal.o2;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes10.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SuppressLint({"StaticFieldLeak"})
    public static Context f73627a;

    public static Context a() {
        if (f73627a == null) {
            try {
                f73627a = (Context) Class.forName("android.app.ActivityThread").getDeclaredMethod("currentApplication", null).invoke(null, null);
            } catch (Exception e10) {
                throw new IllegalStateException("LibraryLoader not initialized. Call LibraryLoader.initialize() before using library classes.", e10);
            }
        }
        return f73627a;
    }

    public static void b() {
        try {
            System.loadLibrary("pl_droidsonroids_gif");
        } catch (UnsatisfiedLinkError unused) {
            io.odeeo.internal.a.c.loadLibrary(a(), "pl_droidsonroids_gif");
        }
    }

    public static void initialize(@NonNull Context context) {
        f73627a = context.getApplicationContext();
    }
}
