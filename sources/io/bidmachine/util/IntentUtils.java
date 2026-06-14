package io.bidmachine.util;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class IntentUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final IntentUtils f64799a = new IntentUtils();

    private IntentUtils() {
    }

    public static final boolean findAndSetIntentComponent(@NotNull Context context, @NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        return IntentUtilsKt.findAndSetIntentComponent(context, intent);
    }

    @Nullable
    public static final ComponentName findComponentName(@NotNull Context context, @NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        return IntentUtilsKt.findComponentName(context, intent);
    }

    public static final boolean findEndpointAndOpenUrl(@NotNull Context context, @Nullable String str, @Nullable f fVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        return IntentUtilsKt.findEndpointAndOpenUrl(context, str, fVar);
    }

    @Nullable
    public static final ComponentName findStoreComponentName(@NotNull List<? extends ResolveInfo> resolveInfoList) {
        Object next;
        Intrinsics.checkNotNullParameter(resolveInfoList, "resolveInfoList");
        Iterator<T> it = resolveInfoList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((ResolveInfo) next).activityInfo.packageName, "com.android.vending")) {
                break;
            }
        }
        ResolveInfo resolveInfo = (ResolveInfo) next;
        if (resolveInfo == null) {
            return null;
        }
        ActivityInfo activityInfo = resolveInfo.activityInfo;
        return new ComponentName(activityInfo.packageName, activityInfo.name);
    }

    public static final boolean openUrl(@NotNull Context context, @Nullable String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        return IntentUtilsKt.openUrl(context, str);
    }

    @NotNull
    public static final Intent uriToIntent(@NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return IntentUtilsKt.toIntent$default(uri, false, 1, null);
    }

    @NotNull
    public static final Intent urlToIntent(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        Uri uri = Uri.parse(url);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(url)");
        return uriToIntent(uri);
    }
}
