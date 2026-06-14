package io.didomi.sdk.events;

import androidx.annotation.Keep;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Keep
public final class PreferencesClickSPIPurposeDisagreeEvent implements Event {

    @NotNull
    private final String purposeId;

    public PreferencesClickSPIPurposeDisagreeEvent(@NotNull String purposeId) {
        Intrinsics.checkNotNullParameter(purposeId, "purposeId");
        this.purposeId = purposeId;
    }

    @NotNull
    public final String getPurposeId() {
        return this.purposeId;
    }
}
