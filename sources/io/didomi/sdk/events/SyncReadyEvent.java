package io.didomi.sdk.events;

import androidx.annotation.Keep;
import kotlin.jvm.internal.Intrinsics;
import oc.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Keep
public final class SyncReadyEvent implements Event {

    @Nullable
    private String organizationUserId;
    private final boolean statusApplied;

    @NotNull
    private final a syncAcknowledged;

    public SyncReadyEvent(@Nullable String str, boolean z10, @NotNull a syncAcknowledged) {
        Intrinsics.checkNotNullParameter(syncAcknowledged, "syncAcknowledged");
        this.organizationUserId = str;
        this.statusApplied = z10;
        this.syncAcknowledged = syncAcknowledged;
    }

    @Nullable
    public final String getOrganizationUserId() {
        return this.organizationUserId;
    }

    public final boolean getStatusApplied() {
        return this.statusApplied;
    }

    @NotNull
    public final a getSyncAcknowledged() {
        return this.syncAcknowledged;
    }

    public final void setOrganizationUserId(@Nullable String str) {
        this.organizationUserId = str;
    }
}
