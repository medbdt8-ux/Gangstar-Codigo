package io.bidmachine.rendering.ad.fullscreen;

import android.content.Context;
import io.bidmachine.rendering.internal.b;
import io.bidmachine.rendering.model.Error;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class FullScreenActivityKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static FullScreenAd f63552a;

    public static final void startActivity(@NotNull FullScreenAd fullScreenAd, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(fullScreenAd, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            f63552a = fullScreenAd;
            context.startActivity(b.a(context, FullScreenActivity.class));
        } catch (Throwable unused) {
            f63552a = null;
            fullScreenAd.notifyAdFailToShow(new Error("Ad is null"));
        }
    }
}
