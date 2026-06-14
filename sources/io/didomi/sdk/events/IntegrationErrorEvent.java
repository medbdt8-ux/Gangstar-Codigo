package io.didomi.sdk.events;

import androidx.annotation.Keep;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Keep
public final class IntegrationErrorEvent implements Event {

    @NotNull
    private final String integrationName;

    @NotNull
    private final String reason;

    public IntegrationErrorEvent(@NotNull String integrationName, @NotNull String reason) {
        Intrinsics.checkNotNullParameter(integrationName, "integrationName");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.integrationName = integrationName;
        this.reason = reason;
    }

    @NotNull
    public final String getIntegrationName() {
        return this.integrationName;
    }

    @NotNull
    public final String getReason() {
        return this.reason;
    }
}
