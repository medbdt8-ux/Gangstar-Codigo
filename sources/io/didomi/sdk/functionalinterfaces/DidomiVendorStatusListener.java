package io.didomi.sdk.functionalinterfaces;

import androidx.annotation.Keep;
import io.didomi.sdk.models.CurrentUserStatus;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Keep
public interface DidomiVendorStatusListener {
    void onVendorStatusChanged(@NotNull CurrentUserStatus.VendorStatus vendorStatus);
}
