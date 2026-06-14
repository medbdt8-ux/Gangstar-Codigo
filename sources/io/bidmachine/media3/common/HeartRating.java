package io.bidmachine.media3.common;

import android.os.Bundle;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
public final class HeartRating extends Rating {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f57347d = Util.intToStringMaxRadix(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f57348e = Util.intToStringMaxRadix(2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f57349b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f57350c;

    public HeartRating() {
        this.f57349b = false;
        this.f57350c = false;
    }

    public static HeartRating fromBundle(Bundle bundle) {
        Assertions.checkArgument(bundle.getInt(Rating.f57623a, -1) == 0);
        return bundle.getBoolean(f57347d, false) ? new HeartRating(bundle.getBoolean(f57348e, false)) : new HeartRating();
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof HeartRating)) {
            return false;
        }
        HeartRating heartRating = (HeartRating) obj;
        return this.f57350c == heartRating.f57350c && this.f57349b == heartRating.f57349b;
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(this.f57349b), Boolean.valueOf(this.f57350c));
    }

    public boolean isHeart() {
        return this.f57350c;
    }

    @Override // io.bidmachine.media3.common.Rating
    public boolean isRated() {
        return this.f57349b;
    }

    @Override // io.bidmachine.media3.common.Rating
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(Rating.f57623a, 0);
        bundle.putBoolean(f57347d, this.f57349b);
        bundle.putBoolean(f57348e, this.f57350c);
        return bundle;
    }

    public HeartRating(boolean z10) {
        this.f57349b = true;
        this.f57350c = z10;
    }
}
