package io.didomi.sdk.events;

import androidx.annotation.Keep;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Keep
public final class PreferencesClickVendorDisagreeEvent implements Event {

    @NotNull
    private final String vendorId;

    public PreferencesClickVendorDisagreeEvent(@NotNull String vendorId) {
        Intrinsics.checkNotNullParameter(vendorId, "vendorId");
        this.vendorId = vendorId;
    }

    @NotNull
    public final String getVendorId() {
        return this.vendorId;
    }
}
