package androidx.compose.ui.layout;

import androidx.compose.ui.geometry.Size;

/* JADX INFO: loaded from: classes.dex */
public final class ContentScaleKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: computeFillHeight-iLBOSCw, reason: not valid java name */
    public static final float m3323computeFillHeightiLBOSCw(long j10, long j11) {
        return Size.m1661getHeightimpl(j11) / Size.m1661getHeightimpl(j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: computeFillMaxDimension-iLBOSCw, reason: not valid java name */
    public static final float m3324computeFillMaxDimensioniLBOSCw(long j10, long j11) {
        return Math.max(m3326computeFillWidthiLBOSCw(j10, j11), m3323computeFillHeightiLBOSCw(j10, j11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: computeFillMinDimension-iLBOSCw, reason: not valid java name */
    public static final float m3325computeFillMinDimensioniLBOSCw(long j10, long j11) {
        return Math.min(m3326computeFillWidthiLBOSCw(j10, j11), m3323computeFillHeightiLBOSCw(j10, j11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: computeFillWidth-iLBOSCw, reason: not valid java name */
    public static final float m3326computeFillWidthiLBOSCw(long j10, long j11) {
        return Size.m1664getWidthimpl(j11) / Size.m1664getWidthimpl(j10);
    }
}
