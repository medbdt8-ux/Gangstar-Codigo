package io.odeeo.sdk;

import android.content.Context;
import io.odeeo.sdk.common.LogLevel;
import io.odeeo.sdk.common.SdkInitializationListener;
import io.odeeo.sdk.consent.ConsentType;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;

/* JADX INFO: loaded from: classes10.dex */
public final class OdeeoSDK {

    @NotNull
    public static final String SDK_VERSION = "v3.9.0+476-d1d678a7-release";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static kotlinx.coroutines.s f76650c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static u f76651d;

    @NotNull
    public static final OdeeoSDK INSTANCE = new OdeeoSDK();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static LogLevel f76648a = LogLevel.None;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final kotlin.f f76649b = kotlin.g.lazy(a.f76652a);

    public static final class a extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f76652a = new a();

        public a() {
            super(0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // oc.a
        @NotNull
        public final io.odeeo.internal.k2.p invoke() {
            return new io.odeeo.internal.k2.p(false, null, 2, 0 == true ? 1 : 0);
        }
    }

    static {
        kotlinx.coroutines.s sVarCoroutineScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO());
        f76650c = sVarCoroutineScope;
        f76651d = new u(sVarCoroutineScope);
    }

    public static final void addCustomAttribute(@Nullable String str, @Nullable String str2) {
        f76651d.addCustomAttribute(str, str2);
    }

    public static final void addOnInitializationListener(@Nullable SdkInitializationListener sdkInitializationListener) {
        f76651d.addOnInitializationListener(sdkInitializationListener);
    }

    public static final void clearCustomAttributes() {
        f76651d.clearCustomAttributes();
    }

    public static final void clearForceRegulationType() {
        f76651d.clearForceRegulationType();
    }

    public static final void forceRegulationType(@Nullable ConsentType consentType) {
        f76651d.forceRegulationType(consentType);
    }

    @NotNull
    public static final List<Map.Entry<String, String>> getCustomAttributes() {
        return f76651d.getCustomAttributes();
    }

    public static final float getDeviceVolumeLevel() {
        return f76651d.getDeviceVolumeLevel();
    }

    @NotNull
    public static final String getPublisherUserID() {
        return f76651d.getPublisherUserID();
    }

    public static final void initialize(@NotNull Context context, @NotNull String appKey) throws ExecutionException, JSONException, InterruptedException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appKey, "appKey");
        f76651d.initialize(context, appKey);
    }

    public static final boolean isInitialized() {
        return io.odeeo.internal.g1.a.f72168a.isInitialized();
    }

    public static final void onPause() {
        f76651d.onPause();
    }

    public static final void onResume() {
        f76651d.onResume();
    }

    public static final void removeCustomAttribute(@Nullable String str) {
        f76651d.removeCustomAttribute(str);
    }

    public static final void removeOnInitializationListener(@Nullable SdkInitializationListener sdkInitializationListener) {
        f76651d.removeOnInitializationListener(sdkInitializationListener);
    }

    public static final void setDoNotSell(boolean z10) {
        f76651d.setDoNotSell(z10);
    }

    public static final void setDoNotSellPrivacyString(@NotNull String privacyString) {
        Intrinsics.checkNotNullParameter(privacyString, "privacyString");
        f76651d.setDoNotSellPrivacyString(privacyString);
    }

    public static final void setEngineInformation(@NotNull String engineName, @NotNull String engineVersion) {
        Intrinsics.checkNotNullParameter(engineName, "engineName");
        Intrinsics.checkNotNullParameter(engineVersion, "engineVersion");
        io.odeeo.internal.h1.f.f72415a.setEngineInfo(engineName, engineVersion);
    }

    public static final void setExtendedUserId(@Nullable String str, @Nullable String str2) {
        f76651d.setExtendedUserId(str, str2);
    }

    public static final void setIsChildDirected(boolean z10) {
        f76651d.setIsChildDirected(z10);
    }

    public static final void setLogLevel(@NotNull LogLevel level) {
        Intrinsics.checkNotNullParameter(level, "level");
        io.odeeo.internal.w1.b.f76269a.d(Intrinsics.stringPlus("setLogLevel: ", level));
        f76648a = level;
    }

    public static final void setPublisherUserID(@Nullable String str) {
        f76651d.setPublisherUserID(str);
    }

    public final void addAdUnit$odeeoSdk_release(@NotNull AdUnit ad2) {
        Intrinsics.checkNotNullParameter(ad2, "ad");
        f76651d.addAdUnit(ad2);
    }

    @NotNull
    public final LogLevel getLevel$odeeoSdk_release() {
        return f76648a;
    }

    @NotNull
    public final kotlinx.coroutines.r0 getODEEO_MAIN_THREAD_DISPATCHER$odeeoSdk_release() {
        return (kotlinx.coroutines.r0) f76649b.getValue();
    }

    @NotNull
    public final u getOdeeoSDKCore$odeeoSdk_release() {
        return f76651d;
    }

    @NotNull
    public final kotlinx.coroutines.s getScope$odeeoSdk_release() {
        return f76650c;
    }

    @NotNull
    public final kotlinx.coroutines.flow.e isPausedFlow$odeeoSdk_release() {
        return f76651d.isPausedFlow();
    }

    public final boolean isSdkCurrenlyPaused$odeeoSdk_release() {
        return f76651d.isSdkCurrenlyPaused();
    }

    public final void removeAdUnit$odeeoSdk_release(@NotNull AdUnit ad2) {
        Intrinsics.checkNotNullParameter(ad2, "ad");
        f76651d.removeAdUnit(ad2);
    }

    public final void resetAllAdUnitsRequestTypeToStandard$odeeoSdk_release() {
        f76651d.resetAllAdUnitsRequestTypeToStandard();
    }

    public final void setLevel$odeeoSdk_release(@NotNull LogLevel logLevel) {
        Intrinsics.checkNotNullParameter(logLevel, "<set-?>");
        f76648a = logLevel;
    }

    public final void setOdeeoSDKCore$odeeoSdk_release(@NotNull u uVar) {
        Intrinsics.checkNotNullParameter(uVar, "<set-?>");
        f76651d = uVar;
    }

    public final void setScope$odeeoSdk_release(@NotNull kotlinx.coroutines.s sVar) {
        Intrinsics.checkNotNullParameter(sVar, "<set-?>");
        f76650c = sVar;
    }

    @NotNull
    public static final List<Map.Entry<String, String>> getCustomAttributes(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return f76651d.getCustomAttributes(key);
    }

    public static final void setDoNotSell(boolean z10, @Nullable String str) {
        f76651d.setDoNotSell(z10, str);
    }
}
