package io.bidmachine.media3.common;

import android.os.Bundle;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.media3.common.util.Util;

/* JADX INFO: loaded from: classes9.dex */
public final class VideoSize {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final VideoSize f57785e = new VideoSize(0, 0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f57786f = Util.intToStringMaxRadix(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f57787g = Util.intToStringMaxRadix(1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f57788h = Util.intToStringMaxRadix(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f57789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f57790b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f57791c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f57792d;

    public VideoSize(@IntRange(from = 0) int i10, @IntRange(from = 0) int i11) {
        this(i10, i11, 1.0f);
    }

    public static VideoSize fromBundle(Bundle bundle) {
        return new VideoSize(bundle.getInt(f57786f, 0), bundle.getInt(f57787g, 0), bundle.getFloat(f57788h, 1.0f));
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoSize)) {
            return false;
        }
        VideoSize videoSize = (VideoSize) obj;
        return this.f57789a == videoSize.f57789a && this.f57790b == videoSize.f57790b && this.f57792d == videoSize.f57792d;
    }

    public int hashCode() {
        return ((((Sdk.SDKError.Reason.AD_RESPONSE_TIMED_OUT_VALUE + this.f57789a) * 31) + this.f57790b) * 31) + Float.floatToRawIntBits(this.f57792d);
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        int i10 = this.f57789a;
        if (i10 != 0) {
            bundle.putInt(f57786f, i10);
        }
        int i11 = this.f57790b;
        if (i11 != 0) {
            bundle.putInt(f57787g, i11);
        }
        float f10 = this.f57792d;
        if (f10 != 1.0f) {
            bundle.putFloat(f57788h, f10);
        }
        return bundle;
    }

    public VideoSize(@IntRange(from = 0) int i10, @IntRange(from = 0) int i11, @FloatRange(from = 0.0d, fromInclusive = false) float f10) {
        this.f57789a = i10;
        this.f57790b = i11;
        this.f57791c = 0;
        this.f57792d = f10;
    }

    @Deprecated
    public VideoSize(@IntRange(from = 0) int i10, @IntRange(from = 0) int i11, @IntRange(from = 0, to = 359) int i12, @FloatRange(from = 0.0d, fromInclusive = false) float f10) {
        this(i10, i11, f10);
    }
}
