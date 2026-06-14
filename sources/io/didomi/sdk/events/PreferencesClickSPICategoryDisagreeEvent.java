package io.didomi.sdk.events;

import androidx.annotation.Keep;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Keep
public final class PreferencesClickSPICategoryDisagreeEvent implements Event {

    @NotNull
    private final String categoryId;

    public PreferencesClickSPICategoryDisagreeEvent(@NotNull String categoryId) {
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        this.categoryId = categoryId;
    }

    @NotNull
    public final String getCategoryId() {
        return this.categoryId;
    }
}
