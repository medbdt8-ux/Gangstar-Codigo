package com.ironsource;

import android.app.Activity;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.b0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3407b0 implements InterfaceC3389a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final InterfaceC3793xc f36474a;

    public C3407b0(@NotNull InterfaceC3793xc networkShowApi) {
        Intrinsics.checkNotNullParameter(networkShowApi, "networkShowApi");
        this.f36474a = networkShowApi;
    }

    @Override // com.ironsource.InterfaceC3389a0
    public void a(@NotNull Activity activity, @NotNull L9 adInstance) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(adInstance, "adInstance");
        IronLog.ADAPTER_API.verbose("Show: networkInstanceId=" + adInstance.g() + " adInstanceId=" + adInstance.e());
        this.f36474a.a(activity, adInstance, new HashMap());
    }

    @Override // com.ironsource.InterfaceC3389a0
    public boolean a(@NotNull L9 adInstance) {
        Intrinsics.checkNotNullParameter(adInstance, "adInstance");
        return this.f36474a.a(adInstance);
    }
}
