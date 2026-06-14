package io.didomi.sdk.events;

import androidx.annotation.Keep;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Keep
public final class SyncErrorEvent implements Event {

    @Nullable
    private String error;

    /* JADX WARN: Multi-variable type inference failed */
    public SyncErrorEvent() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Nullable
    public final String getError() {
        return this.error;
    }

    public final void setError(@Nullable String str) {
        this.error = str;
    }

    public SyncErrorEvent(@Nullable String str) {
        this.error = str;
    }

    public /* synthetic */ SyncErrorEvent(String str, int i10, l lVar) {
        this((i10 & 1) != 0 ? null : str);
    }
}
