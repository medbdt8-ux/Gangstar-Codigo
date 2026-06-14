package io.odeeo.internal.k2;

import android.media.AudioManager;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class b {
    public static final float getDeviceVolumePercent(@NotNull AudioManager audioManager, int i10) {
        Intrinsics.checkNotNullParameter(audioManager, "<this>");
        float streamMaxVolume = audioManager.getStreamMaxVolume(i10);
        Float fValueOf = Float.valueOf(streamMaxVolume);
        if (streamMaxVolume == 0.0f) {
            fValueOf = null;
        }
        if (fValueOf == null) {
            return 0.0f;
        }
        return (audioManager.getStreamVolume(i10) / fValueOf.floatValue()) * 100.0f;
    }

    public static /* synthetic */ float getDeviceVolumePercent$default(AudioManager audioManager, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 3;
        }
        return getDeviceVolumePercent(audioManager, i10);
    }

    @NotNull
    public static final String getDeviceVolumeStr(@NotNull AudioManager audioManager, int i10) {
        Intrinsics.checkNotNullParameter(audioManager, "<this>");
        kotlin.jvm.internal.r rVar = kotlin.jvm.internal.r.f77944a;
        String str = String.format(Locale.ENGLISH, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(getDeviceVolumePercent(audioManager, i10))}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(locale, format, *args)");
        return str;
    }

    public static /* synthetic */ String getDeviceVolumeStr$default(AudioManager audioManager, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 3;
        }
        return getDeviceVolumeStr(audioManager, i10);
    }
}
