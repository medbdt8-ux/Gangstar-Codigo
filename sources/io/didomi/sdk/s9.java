package io.didomi.sdk;

import com.mbridge.msdk.MBridgeConstans;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class s9 implements qa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final String f67606a = MBridgeConstans.DYNAMIC_VIEW_WX_APP;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final String f67607b = "sdk-mobile";

    @Override // io.didomi.sdk.qa
    @NotNull
    public String a() {
        return this.f67607b;
    }

    @Override // io.didomi.sdk.qa
    @NotNull
    public String getName() {
        return this.f67606a;
    }
}
