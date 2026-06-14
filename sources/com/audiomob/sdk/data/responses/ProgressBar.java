package com.audiomob.sdk.data.responses;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class ProgressBar {

    @SerializedName("duration")
    @NotNull
    private final TimeValue _duration;

    @SerializedName("initial_value")
    @NotNull
    private final TimeValue _initialValue;

    public ProgressBar(@NotNull TimeValue _duration, @NotNull TimeValue _initialValue) {
        Intrinsics.checkNotNullParameter(_duration, "_duration");
        Intrinsics.checkNotNullParameter(_initialValue, "_initialValue");
        this._duration = _duration;
        this._initialValue = _initialValue;
    }

    private final TimeValue component1() {
        return this._duration;
    }

    private final TimeValue component2() {
        return this._initialValue;
    }

    public static /* synthetic */ ProgressBar copy$default(ProgressBar progressBar, TimeValue timeValue, TimeValue timeValue2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            timeValue = progressBar._duration;
        }
        if ((i10 & 2) != 0) {
            timeValue2 = progressBar._initialValue;
        }
        return progressBar.copy(timeValue, timeValue2);
    }

    @NotNull
    public final ProgressBar copy(@NotNull TimeValue _duration, @NotNull TimeValue _initialValue) {
        Intrinsics.checkNotNullParameter(_duration, "_duration");
        Intrinsics.checkNotNullParameter(_initialValue, "_initialValue");
        return new ProgressBar(_duration, _initialValue);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProgressBar)) {
            return false;
        }
        ProgressBar progressBar = (ProgressBar) obj;
        return Intrinsics.areEqual(this._duration, progressBar._duration) && Intrinsics.areEqual(this._initialValue, progressBar._initialValue);
    }

    public final long getDuration() {
        return this._duration.toMilliseconds();
    }

    public final long getInitialValue() {
        return this._initialValue.toMilliseconds();
    }

    public int hashCode() {
        return (this._duration.hashCode() * 31) + this._initialValue.hashCode();
    }

    @NotNull
    public String toString() {
        return "ProgressBar(_duration=" + this._duration + ", _initialValue=" + this._initialValue + ')';
    }
}
