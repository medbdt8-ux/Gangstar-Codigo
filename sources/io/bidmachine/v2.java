package io.bidmachine;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes9.dex */
class v2 implements b9.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b9.d f65053a;

    v2(b9.d dVar) {
        this.f65053a = dVar;
    }

    @Override // b9.e
    @Nullable
    public String getHttpAgent(@NonNull Context context) {
        if (this.f65053a.canSendDeviceInfo()) {
            return UserAgentManager.getUserAgent(context);
        }
        return null;
    }

    @Override // b9.e
    @Nullable
    public String getIfa(@NonNull Context context) {
        return AdvertisingDataManager.a(context, !this.f65053a.canSendIfa());
    }

    @Override // b9.e
    public boolean isLimitAdTrackingEnabled() {
        return AdvertisingDataManager.b();
    }
}
