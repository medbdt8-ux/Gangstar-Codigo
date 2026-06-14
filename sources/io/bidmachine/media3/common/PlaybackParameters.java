package io.bidmachine.media3.common;

import android.os.Bundle;
import androidx.annotation.CheckResult;
import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import com.ironsource.mediationsdk.logger.IronSourceError;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;

/* JADX INFO: loaded from: classes9.dex */
public final class PlaybackParameters {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final PlaybackParameters f57591d = new PlaybackParameters(1.0f);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f57592e = Util.intToStringMaxRadix(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f57593f = Util.intToStringMaxRadix(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f57594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f57595b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f57596c;

    public PlaybackParameters(@FloatRange(from = 0.0d, fromInclusive = false) float f10) {
        this(f10, 1.0f);
    }

    public static PlaybackParameters fromBundle(Bundle bundle) {
        return new PlaybackParameters(bundle.getFloat(f57592e, 1.0f), bundle.getFloat(f57593f, 1.0f));
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || PlaybackParameters.class != obj.getClass()) {
            return false;
        }
        PlaybackParameters playbackParameters = (PlaybackParameters) obj;
        return this.f57594a == playbackParameters.f57594a && this.f57595b == playbackParameters.f57595b;
    }

    public long getMediaTimeUsForPlayoutTimeMs(long j10) {
        return j10 * ((long) this.f57596c);
    }

    public int hashCode() {
        return ((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + Float.floatToRawIntBits(this.f57594a)) * 31) + Float.floatToRawIntBits(this.f57595b);
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putFloat(f57592e, this.f57594a);
        bundle.putFloat(f57593f, this.f57595b);
        return bundle;
    }

    public String toString() {
        return Util.formatInvariant("PlaybackParameters(speed=%.2f, pitch=%.2f)", Float.valueOf(this.f57594a), Float.valueOf(this.f57595b));
    }

    @CheckResult
    public PlaybackParameters withPitch(@FloatRange(from = 0.0d, fromInclusive = false) float f10) {
        return new PlaybackParameters(this.f57594a, f10);
    }

    @CheckResult
    public PlaybackParameters withSpeed(@FloatRange(from = 0.0d, fromInclusive = false) float f10) {
        return new PlaybackParameters(f10, this.f57595b);
    }

    public PlaybackParameters(@FloatRange(from = 0.0d, fromInclusive = false) float f10, @FloatRange(from = 0.0d, fromInclusive = false) float f11) {
        Assertions.checkArgument(f10 > 0.0f);
        Assertions.checkArgument(f11 > 0.0f);
        this.f57594a = f10;
        this.f57595b = f11;
        this.f57596c = Math.round(f10 * 1000.0f);
    }
}
