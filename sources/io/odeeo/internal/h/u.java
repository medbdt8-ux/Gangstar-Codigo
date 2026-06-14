package io.odeeo.internal.h;

import android.util.Pair;
import androidx.annotation.Nullable;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public final class u {
    public static long a(Map<String, String> map, String str) {
        if (map == null) {
            return -9223372036854775807L;
        }
        try {
            String str2 = map.get(str);
            if (str2 != null) {
                return Long.parseLong(str2);
            }
            return -9223372036854775807L;
        } catch (NumberFormatException unused) {
            return -9223372036854775807L;
        }
    }

    @Nullable
    public static Pair<Long, Long> getLicenseDurationRemainingSec(f fVar) {
        Map<String, String> mapQueryKeyStatus = fVar.queryKeyStatus();
        if (mapQueryKeyStatus == null) {
            return null;
        }
        return new Pair<>(Long.valueOf(a(mapQueryKeyStatus, "LicenseDurationRemaining")), Long.valueOf(a(mapQueryKeyStatus, "PlaybackDurationRemaining")));
    }
}
