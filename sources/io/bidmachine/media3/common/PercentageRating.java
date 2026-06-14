package io.bidmachine.media3.common;

import android.os.Bundle;
import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import androidx.compose.foundation.text.selection.TextSelectionMouseDetectorKt;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
public final class PercentageRating extends Rating {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f57583c = Util.intToStringMaxRadix(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f57584b;

    public PercentageRating() {
        this.f57584b = -1.0f;
    }

    public static PercentageRating fromBundle(Bundle bundle) {
        Assertions.checkArgument(bundle.getInt(Rating.f57623a, -1) == 1);
        float f10 = bundle.getFloat(f57583c, -1.0f);
        return f10 == -1.0f ? new PercentageRating() : new PercentageRating(f10);
    }

    public boolean equals(@Nullable Object obj) {
        return (obj instanceof PercentageRating) && this.f57584b == ((PercentageRating) obj).f57584b;
    }

    public float getPercent() {
        return this.f57584b;
    }

    public int hashCode() {
        return Objects.hash(Float.valueOf(this.f57584b));
    }

    @Override // io.bidmachine.media3.common.Rating
    public boolean isRated() {
        return this.f57584b != -1.0f;
    }

    @Override // io.bidmachine.media3.common.Rating
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(Rating.f57623a, 1);
        bundle.putFloat(f57583c, this.f57584b);
        return bundle;
    }

    public PercentageRating(@FloatRange(from = 0.0d, to = TextSelectionMouseDetectorKt.ClicksSlop) float f10) {
        Assertions.checkArgument(f10 >= 0.0f && f10 <= 100.0f, "percent must be in the range of [0, 100]");
        this.f57584b = f10;
    }
}
