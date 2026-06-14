package io.bidmachine.iab.mraid;

import java.util.Locale;

/* JADX INFO: loaded from: classes9.dex */
public enum MraidPlacementType {
    INLINE,
    INTERSTITIAL;

    String g() {
        return toString().toLowerCase(Locale.US);
    }
}
