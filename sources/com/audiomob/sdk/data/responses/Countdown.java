package com.audiomob.sdk.data.responses;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class Countdown {

    @SerializedName("initial_value")
    @NotNull
    private final TimeValue _initialValue;

    public Countdown(@NotNull TimeValue _initialValue) {
        Intrinsics.checkNotNullParameter(_initialValue, "_initialValue");
        this._initialValue = _initialValue;
    }

    private final TimeValue component1() {
        return this._initialValue;
    }

    public static /* synthetic */ Countdown copy$default(Countdown countdown, TimeValue timeValue, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            timeValue = countdown._initialValue;
        }
        return countdown.copy(timeValue);
    }

    @NotNull
    public final Countdown copy(@NotNull TimeValue _initialValue) {
        Intrinsics.checkNotNullParameter(_initialValue, "_initialValue");
        return new Countdown(_initialValue);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Countdown) && Intrinsics.areEqual(this._initialValue, ((Countdown) obj)._initialValue);
    }

    public final long getInitialValue() {
        return this._initialValue.toMilliseconds();
    }

    public int hashCode() {
        return this._initialValue.hashCode();
    }

    @NotNull
    public String toString() {
        return "Countdown(_initialValue=" + this._initialValue + ')';
    }
}
