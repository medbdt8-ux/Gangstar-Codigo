package com.moloco.sdk.internal.mediators;

import kotlin.jvm.internal.Intrinsics;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class b {
    public static final long a(@Nullable String str) {
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != 76100) {
                if (iHashCode != 63085501) {
                    if (iHashCode == 347625656 && str.equals("LevelPlay")) {
                        return DurationKt.toDuration(8, DurationUnit.f78321e);
                    }
                } else if (str.equals("AdMob")) {
                    return DurationKt.toDuration(8, DurationUnit.f78321e);
                }
            } else if (str.equals("MAX")) {
                return DurationKt.toDuration(8, DurationUnit.f78321e);
            }
        }
        return DurationKt.toDuration(60, DurationUnit.f78321e);
    }

    public static final long b(@Nullable String str) {
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != 76100) {
                if (iHashCode != 63085501) {
                    if (iHashCode == 347625656 && str.equals("LevelPlay")) {
                        return DurationKt.toDuration(26, DurationUnit.f78321e);
                    }
                } else if (str.equals("AdMob")) {
                    return DurationKt.toDuration(26, DurationUnit.f78321e);
                }
            } else if (str.equals("MAX")) {
                return DurationKt.toDuration(26, DurationUnit.f78321e);
            }
        }
        return DurationKt.toDuration(60, DurationUnit.f78321e);
    }

    public static final long c(@Nullable String str) {
        return Intrinsics.areEqual(str, "MAX") ? DurationKt.toDuration(8, DurationUnit.f78321e) : Intrinsics.areEqual(str, "AdMob") ? DurationKt.toDuration(58, DurationUnit.f78321e) : DurationKt.toDuration(60, DurationUnit.f78321e);
    }
}
