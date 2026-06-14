package com.audiomob.sdk.data.responses;

import android.util.Log;
import com.google.gson.annotations.SerializedName;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class TimeValue {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    public static final String UNIT_HOUR = "h";

    @NotNull
    public static final String UNIT_MILLISECOND = "ms";

    @NotNull
    public static final String UNIT_MINUTE = "m";

    @NotNull
    public static final String UNIT_SECOND = "s";

    @SerializedName("time")
    private final long time;

    @SerializedName("unit")
    @NotNull
    private final String unit;

    public static final class Companion {
        public /* synthetic */ Companion(l lVar) {
            this();
        }

        private Companion() {
        }
    }

    public TimeValue(long j10, @NotNull String unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        this.time = j10;
        this.unit = unit;
    }

    public static /* synthetic */ TimeValue copy$default(TimeValue timeValue, long j10, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = timeValue.time;
        }
        if ((i10 & 2) != 0) {
            str = timeValue.unit;
        }
        return timeValue.copy(j10, str);
    }

    public final long component1() {
        return this.time;
    }

    @NotNull
    public final String component2() {
        return this.unit;
    }

    @NotNull
    public final TimeValue copy(long j10, @NotNull String unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        return new TimeValue(j10, unit);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TimeValue)) {
            return false;
        }
        TimeValue timeValue = (TimeValue) obj;
        return this.time == timeValue.time && Intrinsics.areEqual(this.unit, timeValue.unit);
    }

    public final long getTime() {
        return this.time;
    }

    @NotNull
    public final String getUnit() {
        return this.unit;
    }

    public int hashCode() {
        return (Long.hashCode(this.time) * 31) + this.unit.hashCode();
    }

    public final long toMilliseconds() {
        long j10;
        long j11;
        long j12;
        if (this.time < 0) {
            Log.w("Audiomob", "Invalid time: must be non-negative.");
            return 0L;
        }
        String lowerCase = this.unit.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        int iHashCode = lowerCase.hashCode();
        if (iHashCode == 104) {
            if (lowerCase.equals("h")) {
                j10 = 60;
                j11 = this.time * j10;
                j12 = j11 * j10;
            }
            Log.w("Audiomob", "Unsupported time unit: " + this.unit);
            return 0L;
        }
        if (iHashCode != 109) {
            if (iHashCode != 115) {
                if (iHashCode == 3494 && lowerCase.equals(UNIT_MILLISECOND)) {
                    return this.time;
                }
            } else if (lowerCase.equals("s")) {
                j12 = this.time;
            }
        } else if (lowerCase.equals("m")) {
            j11 = this.time;
            j10 = 60;
            j12 = j11 * j10;
        }
        Log.w("Audiomob", "Unsupported time unit: " + this.unit);
        return 0L;
        return j12 * 1000;
    }

    @NotNull
    public String toString() {
        return "TimeValue(time=" + this.time + ", unit=" + this.unit + ')';
    }
}
