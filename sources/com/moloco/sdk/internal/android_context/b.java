package com.moloco.sdk.internal.android_context;

import android.content.Context;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class b {
    public static /* synthetic */ Context a(Context context, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            context = null;
        }
        return a(context);
    }

    @NotNull
    public static final Context a(@Nullable Context context) {
        if (context != null) {
            a.f47884a.a(context);
        }
        return a.f47884a.a();
    }
}
