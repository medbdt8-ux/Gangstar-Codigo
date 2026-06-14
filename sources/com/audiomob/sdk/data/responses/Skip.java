package com.audiomob.sdk.data.responses;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class Skip {

    @SerializedName("delay")
    @NotNull
    private final TimeValue _delay;

    public Skip(@NotNull TimeValue _delay) {
        Intrinsics.checkNotNullParameter(_delay, "_delay");
        this._delay = _delay;
    }

    private final TimeValue component1() {
        return this._delay;
    }

    public static /* synthetic */ Skip copy$default(Skip skip, TimeValue timeValue, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            timeValue = skip._delay;
        }
        return skip.copy(timeValue);
    }

    @NotNull
    public final Skip copy(@NotNull TimeValue _delay) {
        Intrinsics.checkNotNullParameter(_delay, "_delay");
        return new Skip(_delay);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Skip) && Intrinsics.areEqual(this._delay, ((Skip) obj)._delay);
    }

    public final long getDelay() {
        return this._delay.toMilliseconds();
    }

    public int hashCode() {
        return this._delay.hashCode();
    }

    @NotNull
    public String toString() {
        return "Skip(_delay=" + this._delay + ')';
    }
}
