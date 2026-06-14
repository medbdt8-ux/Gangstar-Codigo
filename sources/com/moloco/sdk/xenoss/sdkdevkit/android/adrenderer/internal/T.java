package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
public final class T {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final T f49867a = new T();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Map f49868b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f49869c = 8;

    public final void b(int i10) {
        f49868b.remove(Integer.valueOf(i10));
    }

    public final int a(@NotNull h0 wv) {
        Intrinsics.checkNotNullParameter(wv, "wv");
        int iHashCode = wv.hashCode();
        f49868b.put(Integer.valueOf(iHashCode), wv);
        return iHashCode;
    }

    public final /* synthetic */ <T> T a(int i10) {
        T t10 = (T) f49868b.get(Integer.valueOf(i10));
        Intrinsics.reifiedOperationMarker(2, "T");
        return t10;
    }
}
