package io.didomi.sdk.events;

import androidx.annotation.Keep;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Keep
public final class PreferencesClickCategoryDisagreeEvent implements Event {

    @NotNull
    private final String categoryId;

    public PreferencesClickCategoryDisagreeEvent(@NotNull String categoryId) {
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        this.categoryId = categoryId;
    }

    @NotNull
    public final String getCategoryId() {
        return this.categoryId;
    }
}
