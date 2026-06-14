package com.pgl.ssdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.hardware.input.InputManager;
import android.os.Build;
import android.text.TextUtils;
import android.view.InputDevice;

/* JADX INFO: loaded from: classes8.dex */
public class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f52938a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f52939b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f52940c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int f52941d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static int f52942e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static int f52943f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static volatile boolean f52944g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static boolean f52945h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static InputManager f52946i;

    static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f52947a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f52948b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f52949c;

        a(String str, Context context, int i10) {
            this.f52947a = str;
            this.f52948b = context;
            this.f52949c = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (y.f52944g) {
                com.pgl.ssdk.ces.a.meta(171, null, this.f52947a);
            }
            InputManager inputManagerB = y.b(this.f52948b);
            if (inputManagerB == null) {
                return;
            }
            InputDevice inputDevice = inputManagerB.getInputDevice(this.f52949c);
            y.h();
            if (inputDevice == null) {
                y.b();
                y.c();
                y.c("nihc");
            } else if (inputDevice.isVirtual()) {
                y.d();
                y.e();
                y.c("vihc");
            } else {
                if (Build.VERSION.SDK_INT < 29 || !inputDevice.isExternal()) {
                    return;
                }
                y.f();
                y.g();
                y.c("eihc");
            }
        }
    }

    static /* synthetic */ int b() {
        int i10 = f52940c;
        f52940c = i10 + 1;
        return i10;
    }

    static /* synthetic */ int c() {
        int i10 = f52943f;
        f52943f = i10 + 1;
        return i10;
    }

    static /* synthetic */ int d() {
        int i10 = f52938a;
        f52938a = i10 + 1;
        return i10;
    }

    static /* synthetic */ int e() {
        int i10 = f52941d;
        f52941d = i10 + 1;
        return i10;
    }

    static /* synthetic */ int f() {
        int i10 = f52939b;
        f52939b = i10 + 1;
        return i10;
    }

    static /* synthetic */ int g() {
        int i10 = f52942e;
        f52942e = i10 + 1;
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void h() {
        if (f52945h) {
            return;
        }
        try {
            SharedPreferences sharedPreferencesA = ax.a(z.a());
            if (sharedPreferencesA != null) {
                f52943f = sharedPreferencesA.getInt("nihc", 0);
                f52942e = sharedPreferencesA.getInt("eihc", 0);
                f52941d = sharedPreferencesA.getInt("vihc", 0);
                f52945h = true;
            }
        } catch (Throwable unused) {
        }
    }

    public static int b(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        h();
        str.hashCode();
        switch (str) {
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(String str) {
        try {
            SharedPreferences sharedPreferencesA = ax.a(z.a());
            if (sharedPreferencesA != null) {
                sharedPreferencesA.edit().putInt(str, sharedPreferencesA.getInt(str, 0) + 1).apply();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void a(android.view.MotionEvent r2, android.content.Context r3) {
        /*
            if (r2 == 0) goto L4f
            if (r3 == 0) goto L4f
            boolean r0 = com.pgl.ssdk.y.f52944g
            if (r0 == 0) goto L42
            r0 = 0
            int r0 = r2.getToolType(r0)     // Catch: java.lang.Throwable -> L42
            if (r0 == 0) goto L1c
            int r0 = r2.getSource()     // Catch: java.lang.Throwable -> L42
            if (r0 == 0) goto L1c
            int r0 = r2.getSource()     // Catch: java.lang.Throwable -> L42
            r1 = 2
            if (r0 != r1) goto L42
        L1c:
            java.lang.Exception r0 = new java.lang.Exception     // Catch: java.lang.Throwable -> L42
            r0.<init>()     // Catch: java.lang.Throwable -> L42
            java.lang.StackTraceElement[] r0 = r0.getStackTrace()     // Catch: java.lang.Throwable -> L42
            java.lang.String r0 = java.util.Arrays.toString(r0)     // Catch: java.lang.Throwable -> L42
            java.lang.String r1 = "android.view.InputEventReceiver"
            boolean r1 = r0.contains(r1)     // Catch: java.lang.Throwable -> L42
            if (r1 != 0) goto L42
            java.lang.String r1 = "android.view.ViewRootImpl$WindowInputEventReceiver"
            boolean r1 = r0.contains(r1)     // Catch: java.lang.Throwable -> L42
            if (r1 != 0) goto L42
            java.lang.String r1 = "android.view.ViewRootImpl$InputStage"
            boolean r1 = r0.contains(r1)     // Catch: java.lang.Throwable -> L42
            if (r1 != 0) goto L42
            goto L43
        L42:
            r0 = 0
        L43:
            int r2 = r2.getDeviceId()
            com.pgl.ssdk.y$a r1 = new com.pgl.ssdk.y$a
            r1.<init>(r0, r3, r2)
            com.pgl.ssdk.ar.b(r1)
        L4f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pgl.ssdk.y.a(android.view.MotionEvent, android.content.Context):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static InputManager b(Context context) {
        if (f52946i == null) {
            f52946i = (InputManager) context.getSystemService("input");
        }
        return f52946i;
    }
}
