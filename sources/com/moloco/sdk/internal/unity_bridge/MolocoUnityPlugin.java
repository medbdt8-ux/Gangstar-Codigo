package com.moloco.sdk.internal.unity_bridge;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import com.ironsource.C3411b4;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.publisher.Initialization;
import com.moloco.sdk.publisher.MediationInfo;
import com.moloco.sdk.publisher.Moloco;
import com.moloco.sdk.publisher.MolocoInitStatus;
import com.moloco.sdk.publisher.MolocoInitializationListener;
import com.moloco.sdk.publisher.init.MolocoInitParams;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.j;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.flow.m;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
public final class MolocoUnityPlugin {

    @NotNull
    private static final String TAG = "MolocoUnityPlugin";

    @NotNull
    public static final MolocoUnityPlugin INSTANCE = new MolocoUnityPlugin();

    @NotNull
    private static final m initState = StateFlowKt.MutableStateFlow(Boolean.FALSE);

    @NotNull
    private static final f context$delegate = g.lazy(new oc.a() { // from class: com.moloco.sdk.internal.unity_bridge.b
        @Override // oc.a
        public final Object invoke() {
            return MolocoUnityPlugin.context_delegate$lambda$0();
        }
    });

    @NotNull
    private static final f adManager$delegate = g.lazy(new oc.a() { // from class: com.moloco.sdk.internal.unity_bridge.c
        @Override // oc.a
        public final Object invoke() {
            return MolocoUnityPlugin.adManager_delegate$lambda$1();
        }
    });
    public static final int $stable = 8;

    private MolocoUnityPlugin() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.moloco.sdk.internal.unity_bridge.internal.a adManager_delegate$lambda$1() {
        return new com.moloco.sdk.internal.unity_bridge.internal.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Context context_delegate$lambda$0() {
        return com.moloco.sdk.internal.android_context.b.a(null, 1, null);
    }

    private final com.moloco.sdk.internal.unity_bridge.internal.a getAdManager() {
        return (com.moloco.sdk.internal.unity_bridge.internal.a) adManager$delegate.getValue();
    }

    private final Context getContext() {
        return (Context) context$delegate.getValue();
    }

    public static final void initializeSdk(@NotNull final String appKey, @NotNull final String mediationName, @NotNull final MolocoUnityInitCallback callback) {
        Intrinsics.checkNotNullParameter(appKey, "appKey");
        Intrinsics.checkNotNullParameter(mediationName, "mediationName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Moloco.initialize(new MolocoInitParams(INSTANCE.getContext(), appKey, new MediationInfo(mediationName)), new MolocoInitializationListener() { // from class: com.moloco.sdk.internal.unity_bridge.a
            @Override // com.moloco.sdk.publisher.MolocoInitializationListener
            public final void onMolocoInitializationStatus(MolocoInitStatus molocoInitStatus) {
                MolocoUnityPlugin.initializeSdk$lambda$3(appKey, mediationName, callback, molocoInitStatus);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initializeSdk$lambda$3(String str, String str2, MolocoUnityInitCallback molocoUnityInitCallback, MolocoInitStatus initStatus) {
        Intrinsics.checkNotNullParameter(initStatus, "initStatus");
        MolocoLogger.info$default(MolocoLogger.INSTANCE, TAG, "initialized " + str + ' ' + str2 + ' ' + initStatus.getInitialization(), null, false, 12, null);
        boolean z10 = initStatus.getInitialization() == Initialization.SUCCESS;
        initState.setValue(Boolean.valueOf(z10));
        molocoUnityInitCallback.onInitialized(z10);
    }

    public static final void loadInterstitial(@NotNull String mediation, @NotNull String adUnitId, @NotNull String bidResponse, @NotNull MolocoUnityLoadCallback callback) {
        Intrinsics.checkNotNullParameter(mediation, "mediation");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(bidResponse, "bidResponse");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (((Boolean) initState.getValue()).booleanValue()) {
            INSTANCE.getAdManager().a(j.trim(mediation).toString(), j.trim(adUnitId).toString(), bidResponse, callback);
        } else {
            INSTANCE.logUninitializedAccessError(C3411b4.h.E);
        }
    }

    private final void logUninitializedAccessError(String str) {
        MolocoLogger.error$default(MolocoLogger.INSTANCE, TAG, "ERROR: Failed to execute " + str + "() - please ensure the Moloco Unity Plugin has been initialized by calling 'MolocoSdk.InitializeSdk();'!", null, false, 12, null);
    }

    public static final void showInterstitial(@NotNull String adUnitId, @NotNull MolocoUnityShowCallback callback) {
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (((Boolean) initState.getValue()).booleanValue()) {
            INSTANCE.getAdManager().a(j.trim(adUnitId).toString(), callback);
        } else {
            INSTANCE.logUninitializedAccessError(C3411b4.h.H);
        }
    }
}
