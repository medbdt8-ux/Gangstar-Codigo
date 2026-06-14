package com.audiomob.sdk.data.responses;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class Mute {

    @SerializedName("delay")
    @NotNull
    private final TimeValue _delay;

    public Mute(@NotNull TimeValue _delay) {
        Intrinsics.checkNotNullParameter(_delay, "_delay");
        this._delay = _delay;
    }

    private final TimeValue component1() {
        return this._delay;
    }

    public static /* synthetic */ Mute copy$default(Mute mute, TimeValue timeValue, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            timeValue = mute._delay;
        }
        return mute.copy(timeValue);
    }

    @NotNull
    public final Mute copy(@NotNull TimeValue _delay) {
        Intrinsics.checkNotNullParameter(_delay, "_delay");
        return new Mute(_delay);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Mute) && Intrinsics.areEqual(this._delay, ((Mute) obj)._delay);
    }

    public final long getDelay() {
        return this._delay.toMilliseconds();
    }

    public int hashCode() {
        return this._delay.hashCode();
    }

    @NotNull
    public String toString() {
        return "Mute(_delay=" + this._delay + ')';
    }
}
