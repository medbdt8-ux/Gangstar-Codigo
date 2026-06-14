package io.bidmachine.util;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class AppUtilsKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f64789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f64790b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Boolean f64791c;

    @NotNull
    public static final String getAppName(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        String str = f64789a;
        if (str != null) {
            return str;
        }
        String string = context.getPackageManager().getApplicationLabel(context.getApplicationInfo()).toString();
        f64789a = string;
        return string;
    }

    @Nullable
    public static final String getAppVersion(@NotNull Context context) {
        String str;
        Intrinsics.checkNotNullParameter(context, "<this>");
        String str2 = f64790b;
        if (str2 != null) {
            return str2;
        }
        try {
            str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Throwable unused) {
            str = null;
        }
        if (str == null) {
            return null;
        }
        f64790b = str;
        return str;
    }

    public static final boolean isDebuggable(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return (context.getApplicationInfo().flags & 2) != 0;
    }

    public static final void resetAppUtils() {
        f64789a = null;
        f64790b = null;
        f64791c = null;
    }
}
