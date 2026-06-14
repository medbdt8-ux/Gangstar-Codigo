package com.ironsource;

import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class Gc implements Fc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private InterfaceC3817z2 f34998a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private WeakReference<B2> f34999b = new WeakReference<>(null);

    public final void a(@NotNull InterfaceC3817z2 loadListener) {
        Intrinsics.checkNotNullParameter(loadListener, "loadListener");
        this.f34998a = loadListener;
    }

    @Override // com.ironsource.Fc
    public void onBannerClick() {
        B2 b22 = this.f34999b.get();
        if (b22 != null) {
            b22.onBannerClick();
        }
    }

    @Override // com.ironsource.Fc
    public void onBannerInitFailed(@Nullable String str) {
    }

    @Override // com.ironsource.Fc
    public void onBannerInitSuccess() {
    }

    @Override // com.ironsource.Fc
    public void onBannerLoadFail(@NotNull String description) {
        Intrinsics.checkNotNullParameter(description, "description");
        InterfaceC3817z2 interfaceC3817z2 = this.f34998a;
        if (interfaceC3817z2 != null) {
            interfaceC3817z2.onBannerLoadFail(description);
        }
    }

    @Override // com.ironsource.Fc
    public void onBannerLoadSuccess(@NotNull L9 adInstance, @NotNull C3517h8 adContainer) {
        Intrinsics.checkNotNullParameter(adInstance, "adInstance");
        Intrinsics.checkNotNullParameter(adContainer, "adContainer");
        InterfaceC3817z2 interfaceC3817z2 = this.f34998a;
        if (interfaceC3817z2 != null) {
            interfaceC3817z2.onBannerLoadSuccess(adInstance, adContainer);
        }
    }

    @Override // com.ironsource.Fc
    public void onBannerShowSuccess() {
        B2 b22 = this.f34999b.get();
        if (b22 != null) {
            b22.onBannerShowSuccess();
        }
    }

    public final void a(@NotNull B2 showListener) {
        Intrinsics.checkNotNullParameter(showListener, "showListener");
        this.f34999b = new WeakReference<>(showListener);
    }
}
