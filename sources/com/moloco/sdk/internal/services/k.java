package com.moloco.sdk.internal.services;

import android.content.Context;
import com.moloco.sdk.common_adapter_internal.ScreenData;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class k implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f49445a;

    public k(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f49445a = context;
    }

    @Override // com.moloco.sdk.internal.services.j
    @NotNull
    public E a() {
        ScreenData screenDataInvoke = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.s.a(this.f49445a).invoke();
        float widthDp = screenDataInvoke.getWidthDp();
        return new E(screenDataInvoke.getWidthPx(), widthDp, screenDataInvoke.getHeightPx(), screenDataInvoke.getHeightDp(), screenDataInvoke.getPxRatio(), screenDataInvoke.getDpi(), this.f49445a.getResources().getDisplayMetrics().xdpi, this.f49445a.getResources().getDisplayMetrics().ydpi);
    }

    @Override // com.moloco.sdk.internal.services.j
    @NotNull
    public H b() {
        int i10 = this.f49445a.getResources().getConfiguration().orientation;
        return i10 != 1 ? i10 != 2 ? H.f49039a : H.f49041c : H.f49040b;
    }

    @NotNull
    public final Context c() {
        return this.f49445a;
    }

    @Override // com.moloco.sdk.internal.services.j
    @NotNull
    public E invoke() {
        return a();
    }
}
