package com.ironsource;

import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.b6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3413b6 implements Hc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private InterfaceC3430c6 f36741a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private WeakReference<InterfaceC3447d6> f36742b = new WeakReference<>(null);

    /* JADX INFO: renamed from: com.ironsource.b6$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final a f36743a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final String f36744b = "impressions";

        private a() {
        }
    }

    public final void a(@NotNull InterfaceC3430c6 loadListener) {
        Intrinsics.checkNotNullParameter(loadListener, "loadListener");
        this.f36741a = loadListener;
    }

    @Override // com.ironsource.Hc
    public void onInterstitialAdRewarded(@Nullable String str, int i10) {
        InterfaceC3447d6 interfaceC3447d6 = this.f36742b.get();
        if (interfaceC3447d6 != null) {
            interfaceC3447d6.onAdInstanceDidReward(str, i10);
        }
    }

    @Override // com.ironsource.Hc
    public void onInterstitialClick() {
        InterfaceC3447d6 interfaceC3447d6 = this.f36742b.get();
        if (interfaceC3447d6 != null) {
            interfaceC3447d6.onAdInstanceDidClick();
        }
    }

    @Override // com.ironsource.Hc
    public void onInterstitialClose() {
        InterfaceC3447d6 interfaceC3447d6 = this.f36742b.get();
        if (interfaceC3447d6 != null) {
            interfaceC3447d6.onAdInstanceDidDismiss();
        }
    }

    @Override // com.ironsource.Hc
    public void onInterstitialEventNotificationReceived(@Nullable String str, @Nullable JSONObject jSONObject) {
        InterfaceC3447d6 interfaceC3447d6;
        if (!Intrinsics.areEqual(str, "impressions") || (interfaceC3447d6 = this.f36742b.get()) == null) {
            return;
        }
        interfaceC3447d6.onAdInstanceDidBecomeVisible();
    }

    @Override // com.ironsource.Hc
    public void onInterstitialInitFailed(@Nullable String str) {
    }

    @Override // com.ironsource.Hc
    public void onInterstitialInitSuccess() {
    }

    @Override // com.ironsource.Hc
    public void onInterstitialLoadFailed(@NotNull String description) {
        Intrinsics.checkNotNullParameter(description, "description");
        InterfaceC3430c6 interfaceC3430c6 = this.f36741a;
        if (interfaceC3430c6 != null) {
            interfaceC3430c6.a(description);
        }
    }

    @Override // com.ironsource.Hc
    public void onInterstitialLoadSuccess(@NotNull L9 adInstance) {
        Intrinsics.checkNotNullParameter(adInstance, "adInstance");
        InterfaceC3430c6 interfaceC3430c6 = this.f36741a;
        if (interfaceC3430c6 != null) {
            interfaceC3430c6.a(adInstance);
        }
    }

    @Override // com.ironsource.Hc
    public void onInterstitialOpen() {
        InterfaceC3447d6 interfaceC3447d6 = this.f36742b.get();
        if (interfaceC3447d6 != null) {
            interfaceC3447d6.onAdInstanceDidShow();
        }
    }

    @Override // com.ironsource.Hc
    public void onInterstitialShowFailed(@Nullable String str) {
        InterfaceC3447d6 interfaceC3447d6 = this.f36742b.get();
        if (interfaceC3447d6 != null) {
            interfaceC3447d6.a(str);
        }
    }

    @Override // com.ironsource.Hc
    public void onInterstitialShowSuccess() {
    }

    public final void a(@NotNull InterfaceC3447d6 showListener) {
        Intrinsics.checkNotNullParameter(showListener, "showListener");
        this.f36742b = new WeakReference<>(showListener);
    }
}
