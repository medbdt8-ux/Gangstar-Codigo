package com.google.android.exoplayer2.util;

import android.os.Bundle;
import android.os.IBinder;
import androidx.annotation.Nullable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes5.dex */
public final class BundleUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Method f25197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Method f25198b;

    private static IBinder a(Bundle bundle, String str) {
        Method method = f25197a;
        if (method == null) {
            try {
                Method method2 = Bundle.class.getMethod("getIBinder", String.class);
                f25197a = method2;
                method2.setAccessible(true);
                method = f25197a;
            } catch (NoSuchMethodException e10) {
                Log.i("BundleUtil", "Failed to retrieve getIBinder method", e10);
                return null;
            }
        }
        try {
            return (IBinder) method.invoke(bundle, str);
        } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e11) {
            Log.i("BundleUtil", "Failed to invoke getIBinder via reflection", e11);
            return null;
        }
    }

    private static void b(Bundle bundle, String str, IBinder iBinder) {
        Method method = f25198b;
        if (method == null) {
            try {
                Method method2 = Bundle.class.getMethod("putIBinder", String.class, IBinder.class);
                f25198b = method2;
                method2.setAccessible(true);
                method = f25198b;
            } catch (NoSuchMethodException e10) {
                Log.i("BundleUtil", "Failed to retrieve putIBinder method", e10);
                return;
            }
        }
        try {
            method.invoke(bundle, str, iBinder);
        } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e11) {
            Log.i("BundleUtil", "Failed to invoke putIBinder via reflection", e11);
        }
    }

    @Nullable
    public static IBinder getBinder(Bundle bundle, @Nullable String str) {
        return Util.f25287a >= 18 ? bundle.getBinder(str) : a(bundle, str);
    }

    public static void putBinder(Bundle bundle, @Nullable String str, @Nullable IBinder iBinder) {
        if (Util.f25287a >= 18) {
            bundle.putBinder(str, iBinder);
        } else {
            b(bundle, str, iBinder);
        }
    }
}
