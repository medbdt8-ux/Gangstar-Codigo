package io.didomi.sdk.events;

import androidx.annotation.Keep;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Keep
public final class LanguageUpdatedEvent implements Event {

    @NotNull
    private final String languageCode;

    public LanguageUpdatedEvent(@NotNull String languageCode) {
        Intrinsics.checkNotNullParameter(languageCode, "languageCode");
        this.languageCode = languageCode;
    }

    @NotNull
    public final String getLanguageCode() {
        return this.languageCode;
    }
}
