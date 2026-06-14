package io.bidmachine.media3.common;

import android.os.Bundle;
import io.bidmachine.media3.common.util.Util;

/* JADX INFO: loaded from: classes9.dex */
public abstract class Rating {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final String f57623a = Util.intToStringMaxRadix(0);

    Rating() {
    }

    public static Rating fromBundle(Bundle bundle) {
        int i10 = bundle.getInt(f57623a, -1);
        if (i10 == 0) {
            return HeartRating.fromBundle(bundle);
        }
        if (i10 == 1) {
            return PercentageRating.fromBundle(bundle);
        }
        if (i10 == 2) {
            return StarRating.fromBundle(bundle);
        }
        if (i10 == 3) {
            return ThumbRating.fromBundle(bundle);
        }
        throw new IllegalArgumentException("Unknown RatingType: " + i10);
    }

    public abstract boolean isRated();

    public abstract Bundle toBundle();
}
