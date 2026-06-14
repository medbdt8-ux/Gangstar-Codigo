package io.bidmachine.media3.common;

import android.os.Bundle;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
public final class StarRating extends Rating {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f57625d = Util.intToStringMaxRadix(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f57626e = Util.intToStringMaxRadix(2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f57627b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f57628c;

    public StarRating(@IntRange(from = 1) int i10) {
        Assertions.checkArgument(i10 > 0, "maxStars must be a positive integer");
        this.f57627b = i10;
        this.f57628c = -1.0f;
    }

    public static StarRating fromBundle(Bundle bundle) {
        Assertions.checkArgument(bundle.getInt(Rating.f57623a, -1) == 2);
        int i10 = bundle.getInt(f57625d, 5);
        float f10 = bundle.getFloat(f57626e, -1.0f);
        return f10 == -1.0f ? new StarRating(i10) : new StarRating(i10, f10);
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof StarRating)) {
            return false;
        }
        StarRating starRating = (StarRating) obj;
        return this.f57627b == starRating.f57627b && this.f57628c == starRating.f57628c;
    }

    @IntRange(from = 1)
    public int getMaxStars() {
        return this.f57627b;
    }

    public float getStarRating() {
        return this.f57628c;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f57627b), Float.valueOf(this.f57628c));
    }

    @Override // io.bidmachine.media3.common.Rating
    public boolean isRated() {
        return this.f57628c != -1.0f;
    }

    @Override // io.bidmachine.media3.common.Rating
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(Rating.f57623a, 2);
        bundle.putInt(f57625d, this.f57627b);
        bundle.putFloat(f57626e, this.f57628c);
        return bundle;
    }

    public StarRating(@IntRange(from = 1) int i10, @FloatRange(from = 0.0d) float f10) {
        boolean z10 = false;
        Assertions.checkArgument(i10 > 0, "maxStars must be a positive integer");
        if (f10 >= 0.0f && f10 <= i10) {
            z10 = true;
        }
        Assertions.checkArgument(z10, "starRating is out of range [0, maxStars]");
        this.f57627b = i10;
        this.f57628c = f10;
    }
}
