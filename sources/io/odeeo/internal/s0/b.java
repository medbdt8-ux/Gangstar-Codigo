package io.odeeo.internal.s0;

import android.os.Bundle;
import android.os.IBinder;
import androidx.annotation.Nullable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes10.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public static Method f74858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public static Method f74859b;

    @Nullable
    public static IBinder a(Bundle bundle, @Nullable String str) {
        Method method = f74858a;
        if (method == null) {
            try {
                Method method2 = Bundle.class.getMethod("getIBinder", String.class);
                f74858a = method2;
                method2.setAccessible(true);
                method = f74858a;
            } catch (NoSuchMethodException e10) {
                p.i("BundleUtil", "Failed to retrieve getIBinder method", e10);
                return null;
            }
        }
        try {
            return (IBinder) method.invoke(bundle, str);
        } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e11) {
            p.i("BundleUtil", "Failed to invoke getIBinder via reflection", e11);
            return null;
        }
    }

    @Nullable
    public static IBinder getBinder(Bundle bundle, @Nullable String str) {
        return g0.f74881a >= 18 ? bundle.getBinder(str) : a(bundle, str);
    }

    public static void putBinder(Bundle bundle, @Nullable String str, @Nullable IBinder iBinder) {
        if (g0.f74881a >= 18) {
            bundle.putBinder(str, iBinder);
        } else {
            a(bundle, str, iBinder);
        }
    }

    public static void a(Bundle bundle, @Nullable String str, @Nullable IBinder iBinder) {
        Method method = f74859b;
        if (method == null) {
            try {
                Method method2 = Bundle.class.getMethod("putIBinder", String.class, IBinder.class);
                f74859b = method2;
                method2.setAccessible(true);
                method = f74859b;
            } catch (NoSuchMethodException e10) {
                p.i("BundleUtil", "Failed to retrieve putIBinder method", e10);
                return;
            }
        }
        try {
            method.invoke(bundle, str, iBinder);
        } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e11) {
            p.i("BundleUtil", "Failed to invoke putIBinder via reflection", e11);
        }
    }
}
