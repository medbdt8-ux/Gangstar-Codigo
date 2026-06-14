package io.bidmachine.media3.common;

import android.os.Bundle;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
public final class ThumbRating extends Rating {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f57635d = Util.intToStringMaxRadix(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f57636e = Util.intToStringMaxRadix(2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f57637b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f57638c;

    public ThumbRating() {
        this.f57637b = false;
        this.f57638c = false;
    }

    public static ThumbRating fromBundle(Bundle bundle) {
        Assertions.checkArgument(bundle.getInt(Rating.f57623a, -1) == 3);
        return bundle.getBoolean(f57635d, false) ? new ThumbRating(bundle.getBoolean(f57636e, false)) : new ThumbRating();
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof ThumbRating)) {
            return false;
        }
        ThumbRating thumbRating = (ThumbRating) obj;
        return this.f57638c == thumbRating.f57638c && this.f57637b == thumbRating.f57637b;
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(this.f57637b), Boolean.valueOf(this.f57638c));
    }

    @Override // io.bidmachine.media3.common.Rating
    public boolean isRated() {
        return this.f57637b;
    }

    public boolean isThumbsUp() {
        return this.f57638c;
    }

    @Override // io.bidmachine.media3.common.Rating
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(Rating.f57623a, 3);
        bundle.putBoolean(f57635d, this.f57637b);
        bundle.putBoolean(f57636e, this.f57638c);
        return bundle;
    }

    public ThumbRating(boolean z10) {
        this.f57637b = true;
        this.f57638c = z10;
    }
}
