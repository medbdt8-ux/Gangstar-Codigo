package com.pgl.ssdk;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.view.Display;

/* JADX INFO: loaded from: classes8.dex */
public class aa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile DisplayManager.DisplayListener f52794a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile boolean f52795b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f52796c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static String f52797d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static String f52798e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile boolean f52799f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile boolean f52800g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static DisplayManager f52801h;

    static class a implements DisplayManager.DisplayListener {
        a() {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int i10) {
            aa.b(i10, 1);
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i10) {
            aa.b(i10, 3);
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int i10) {
            aa.b(i10, 2);
        }
    }

    public static void b(Context context) {
        Handler handlerB;
        if (f52795b) {
            return;
        }
        if (f52794a == null) {
            f52794a = new a();
        }
        if (f52801h == null) {
            f52801h = (DisplayManager) context.getSystemService("display");
        }
        if (f52801h == null || (handlerB = ar.b()) == null) {
            return;
        }
        try {
            f52801h.registerDisplayListener(f52794a, handlerB);
            f52795b = true;
        } catch (Exception unused) {
        }
    }

    private static String a(Display display) {
        String name = display.getName();
        boolean z10 = false;
        Object objA = av.a(display, display.getClass(), "getType", new Class[0], new Object[0]);
        Object objA2 = av.a(display, display.getClass(), "getOwnerPackageName", new Class[0], new Object[0]);
        Object objA3 = av.a(null, display.getClass(), "TYPE_VIRTUAL", null);
        if (objA != null && objA3 != null && ((Integer) objA).intValue() == ((Integer) objA3).intValue()) {
            z10 = true;
        }
        return String.format("%s#%s#%b", objA2, name, Boolean.valueOf(z10));
    }

    private static String a(int i10) {
        Display display = f52801h.getDisplay(i10);
        return display != null ? a(display) : "pd";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(int i10, int i11) {
        if (i10 == 0) {
            return;
        }
        try {
            String strA = a(i10);
            if (i11 == 1) {
                if (strA.equals(f52796c)) {
                    return;
                }
                f52796c = strA;
            } else {
                if (i11 != 2) {
                    if (i11 != 3 || strA.equals(f52798e)) {
                        return;
                    }
                    f52798e = strA;
                    return;
                }
                if (strA.equals(f52797d)) {
                    return;
                }
                f52797d = strA;
            }
        } catch (Throwable unused) {
        }
    }

    public static boolean a(Context context) {
        Display[] displays;
        if (f52795b && (f52796c != null || f52797d != null || f52798e != null)) {
            return true;
        }
        if (f52795b && f52799f) {
            return f52800g;
        }
        int i10 = 0;
        if (context == null) {
            return false;
        }
        if (f52801h == null) {
            f52801h = (DisplayManager) context.getSystemService("display");
        }
        DisplayManager displayManager = f52801h;
        if (displayManager != null && (displays = displayManager.getDisplays()) != null) {
            int length = displays.length;
            while (true) {
                if (i10 < length) {
                    Display display = displays[i10];
                    if (display != null && display.getDisplayId() != 0) {
                        f52800g = true;
                        break;
                    }
                    i10++;
                } else {
                    break;
                }
            }
        }
        f52799f = true;
        return f52800g;
    }
}
