package io.didomi.sdk.events;

import androidx.annotation.Keep;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Keep
public final class PreferencesClickVendorAgreeEvent implements Event {

    @NotNull
    private final String vendorId;

    public PreferencesClickVendorAgreeEvent(@NotNull String vendorId) {
        Intrinsics.checkNotNullParameter(vendorId, "vendorId");
        this.vendorId = vendorId;
    }

    @NotNull
    public final String getVendorId() {
        return this.vendorId;
    }
}
