package com.tapjoy;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class TJStore {

    @NotNull
    public static final TJStore INSTANCE = new TJStore();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f53128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f53129b;

    static {
        Context context = TapjoyConnectCore.getInstance().getContext();
        if (context != null) {
            a(context);
        }
    }

    public static void a(Context context) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse("market://details"));
            Intent.createChooser(intent, "Google Play store in US");
            f53129b = intent.resolveActivity(context.getPackageManager()) != null;
        } catch (Exception e10) {
            TapjoyLog.w("Error trying to detect store intent on device: " + e10.getMessage());
        }
    }

    @Nullable
    public final String getStore() {
        return f53128a;
    }

    public final boolean getStoreView() {
        return f53129b;
    }

    public final void setStore(@Nullable String str) {
        f53128a = str;
    }

    public final void setStoreView(boolean z10) {
        f53129b = z10;
    }
}
