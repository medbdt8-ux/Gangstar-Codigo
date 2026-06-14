package io.bidmachine.util;

import android.content.Context;
import android.security.NetworkSecurityPolicy;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class AppUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AppUtils f64788a = new AppUtils();

    private AppUtils() {
    }

    public static final boolean canUseCleartextTraffic() {
        Boolean bool = AppUtilsKt.f64791c;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean zIsCleartextTrafficPermitted = NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted();
        AppUtilsKt.f64791c = Boolean.valueOf(zIsCleartextTrafficPermitted);
        return zIsCleartextTrafficPermitted;
    }

    @NotNull
    public static final String getAppName(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return AppUtilsKt.getAppName(context);
    }

    @Nullable
    public static final String getAppVersion(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return AppUtilsKt.getAppVersion(context);
    }

    public static final boolean isDebuggable(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return AppUtilsKt.isDebuggable(context);
    }
}
