package io.bidmachine.media3.common;

import android.util.Pair;

/* JADX INFO: loaded from: classes9.dex */
public interface s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pair f57906a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Pair f57907b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pair f57908c;

    static {
        Float fValueOf = Float.valueOf(0.0f);
        f57906a = Pair.create(fValueOf, fValueOf);
        f57907b = Pair.create(fValueOf, fValueOf);
        Float fValueOf2 = Float.valueOf(1.0f);
        f57908c = Pair.create(fValueOf2, fValueOf2);
    }

    default float getAlphaScale() {
        return 1.0f;
    }

    default Pair<Float, Float> getBackgroundFrameAnchor() {
        return f57906a;
    }

    default float getHdrLuminanceMultiplier() {
        return 1.0f;
    }

    default Pair<Float, Float> getOverlayFrameAnchor() {
        return f57907b;
    }

    default float getRotationDegrees() {
        return 0.0f;
    }

    default Pair<Float, Float> getScale() {
        return f57908c;
    }
}
