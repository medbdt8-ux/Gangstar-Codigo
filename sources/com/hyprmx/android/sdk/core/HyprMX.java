package com.hyprmx.android.sdk.core;

import android.content.Context;
import androidx.annotation.Keep;
import com.hyprmx.android.sdk.consent.ConsentStatus;
import com.hyprmx.android.sdk.core.HyprMXIf;
import com.hyprmx.android.sdk.placement.Placement;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Keep
public final class HyprMX implements HyprMXIf {

    @NotNull
    public static final HyprMX INSTANCE = new HyprMX();
    private final /* synthetic */ c0 $$delegate_0 = n0.a();

    private HyprMX() {
    }

    @Override // com.hyprmx.android.sdk.core.HyprMXIf
    public void enableTestMode() {
        this.$$delegate_0.enableTestMode();
    }

    @Override // com.hyprmx.android.sdk.core.HyprMXIf
    @NotNull
    public HyprMXState getInitializationState() {
        return this.$$delegate_0.getInitializationState();
    }

    @Override // com.hyprmx.android.sdk.core.HyprMXIf
    @NotNull
    public Placement getPlacement(@NotNull String placementName) {
        Intrinsics.checkNotNullParameter(placementName, "placementName");
        return this.$$delegate_0.getPlacement(placementName);
    }

    @Override // com.hyprmx.android.sdk.core.HyprMXIf
    @NotNull
    public Set<Placement> getPlacements() {
        return this.$$delegate_0.getPlacements();
    }

    @Override // com.hyprmx.android.sdk.core.HyprMXIf
    @Nullable
    public Object initialize(@NotNull Context context, @NotNull String str, @NotNull jc.c<? super InitResult> cVar) {
        return this.$$delegate_0.initialize(context, str, cVar);
    }

    @Override // com.hyprmx.android.sdk.core.HyprMXIf
    @Nullable
    public String sessionToken() {
        return this.$$delegate_0.sessionToken();
    }

    @Override // com.hyprmx.android.sdk.core.HyprMXIf
    public void setAgeRestrictedUser(boolean z10) {
        this.$$delegate_0.f31659f = z10;
    }

    @Override // com.hyprmx.android.sdk.core.HyprMXIf
    public void setAudioAdListener(@Nullable HyprMXIf.HyprMXAudioAdListener hyprMXAudioAdListener) {
        this.$$delegate_0.f31663j = hyprMXAudioAdListener;
    }

    @Override // com.hyprmx.android.sdk.core.HyprMXIf
    public void setConsentStatus(@NotNull ConsentStatus consentStatus) {
        Intrinsics.checkNotNullParameter(consentStatus, "consentStatus");
        this.$$delegate_0.setConsentStatus(consentStatus);
    }

    @Override // com.hyprmx.android.sdk.core.HyprMXIf
    public void setMediationProvider(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        this.$$delegate_0.setMediationProvider(str, str2, str3);
    }

    @Override // com.hyprmx.android.sdk.core.HyprMXIf
    public void setUnityVersion(@Nullable String str) {
        this.$$delegate_0.f31657d.f31719a = str;
    }

    @Override // com.hyprmx.android.sdk.core.HyprMXIf
    public void setUserExtras(@NotNull String key, @Nullable String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.$$delegate_0.setUserExtras(key, str);
    }

    @Override // com.hyprmx.android.sdk.core.HyprMXIf
    public void initialize(@NotNull Context context, @NotNull String distributorId, @NotNull HyprMXIf.HyprMXInitializationListener listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(distributorId, "distributorId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.$$delegate_0.initialize(context, distributorId, listener);
    }

    @Override // com.hyprmx.android.sdk.core.HyprMXIf
    public void initialize(@NotNull Context context, @NotNull String distributorId, @NotNull oc.l listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(distributorId, "distributorId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.$$delegate_0.initialize(context, distributorId, listener);
    }
}
