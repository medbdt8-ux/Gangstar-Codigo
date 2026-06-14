package io.odeeo.internal.k2;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.widget.PopupWindow;
import androidx.core.content.ContextCompat;
import java.lang.reflect.Method;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final r f72921a = new r();

    public final float convertPixelsToDp(float f10) {
        return f10 / Resources.getSystem().getDisplayMetrics().density;
    }

    public final int densityPixelsToPixels(float f10, int i10) {
        return (int) ((i10 * f10) + 0.5f);
    }

    public final float getDeviceDensityPixelScale(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getResources().getDisplayMetrics().density;
    }

    public final boolean isNetworkConnected(@NotNull Context context) {
        NetworkCapabilities networkCapabilities;
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("connectivity");
        if (systemService == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.net.ConnectivityManager");
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
        Network activeNetwork = connectivityManager.getActiveNetwork();
        if (activeNetwork == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null) {
            return false;
        }
        return networkCapabilities.hasCapability(12);
    }

    public final boolean isPermissionGranted(@NotNull Context context, @NotNull String permission) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(permission, "permission");
        t tVar = t.f72922a;
        tVar.checkNotNull(context);
        tVar.checkNotNull(permission);
        return ContextCompat.checkSelfPermission(context, permission) == 0;
    }

    public final float lerp(float f10, float f11, float f12) {
        return f10 + ((f11 - f10) * f12);
    }

    public final int manipulateColor(int i10, float f10) {
        return Color.argb(Color.alpha(i10), Math.min(Math.round(Color.red(i10) * f10), 255), Math.min(Math.round(Color.green(i10) * f10), 255), Math.min(Math.round(Color.blue(i10) * f10), 255));
    }

    public final void setPopUpWindowLayoutType(@Nullable PopupWindow popupWindow, int i10) {
        try {
            Method declaredMethod = PopupWindow.class.getDeclaredMethod("setWindowLayoutType", Integer.TYPE);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(popupWindow, Integer.valueOf(i10));
        } catch (Exception e10) {
            io.odeeo.internal.w1.b bVar = io.odeeo.internal.w1.b.f76269a;
            kotlin.jvm.internal.r rVar = kotlin.jvm.internal.r.f77944a;
            String str = String.format("Unable to set popUpWindow window layout type: %s", Arrays.copyOf(new Object[]{e10.getLocalizedMessage()}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
            bVar.w(e10, str);
        }
    }
}
