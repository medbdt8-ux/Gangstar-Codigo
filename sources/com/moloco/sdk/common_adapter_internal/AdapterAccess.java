package com.moloco.sdk.common_adapter_internal;

import android.content.Context;
import androidx.annotation.RestrictTo;
import androidx.compose.runtime.internal.StabilityInferred;
import com.moloco.sdk.Init;
import com.moloco.sdk.internal.android_context.b;
import com.moloco.sdk.internal.n;
import com.moloco.sdk.publisher.MediationInfo;
import com.moloco.sdk.service_locator.a;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.s;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.d;
import io.ktor.client.HttpClient;
import kotlin.jvm.internal.Intrinsics;
import na.x;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 1)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class AdapterAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AdapterAccess f47860a = new AdapterAccess();

    public static /* synthetic */ Context ApplicationContext$default(AdapterAccess adapterAccess, Context context, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            context = null;
        }
        return adapterAccess.ApplicationContext(context);
    }

    public static /* synthetic */ ScreenData screenData$default(AdapterAccess adapterAccess, Context context, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            context = ApplicationContext$default(adapterAccess, null, 1, null);
        }
        return adapterAccess.screenData(context);
    }

    @Nullable
    public static final AdapterSessionData sessionData(@NotNull String adUnitId) {
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Init.SDKInitResponse sDKInitResponseA = a.f.f49601a.b().a();
        if (sDKInitResponseA != null) {
            return AdapterAccessKt.a(sDKInitResponseA, adUnitId);
        }
        return null;
    }

    @NotNull
    public final Context ApplicationContext(@Nullable Context context) {
        return b.a(context);
    }

    @NotNull
    public final com.moloco.sdk.internal.scheduling.a DispatcherProvider() {
        return com.moloco.sdk.internal.scheduling.b.a();
    }

    @NotNull
    public final HttpClient HttpClient() {
        return a.i.f49618a.a();
    }

    @NotNull
    public final d UserAgentService() {
        return com.moloco.sdk.xenoss.sdkdevkit.android.core.b.b();
    }

    public final void appendMolocoUserAgent(@NotNull x xVar, @Nullable String str, @Nullable String str2, @Nullable MediationInfo mediationInfo) {
        Intrinsics.checkNotNullParameter(xVar, "<this>");
        n.a(xVar, str, str2, mediationInfo);
    }

    public final void httpRequestTimeoutMillis(@NotNull io.ktor.client.request.a aVar, long j10) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        com.moloco.sdk.xenoss.sdkdevkit.android.core.a.a(aVar, j10);
    }

    @NotNull
    public final ScreenData screenData(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return s.a(context).invoke();
    }
}
