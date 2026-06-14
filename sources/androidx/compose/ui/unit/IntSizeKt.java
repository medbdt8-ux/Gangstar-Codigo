package androidx.compose.ui.unit;

import androidx.compose.runtime.Stable;
import androidx.compose.ui.geometry.SizeKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class IntSizeKt {
    @Stable
    public static final long IntSize(int i10, int i11) {
        return IntSize.m4220constructorimpl((((long) i11) & 4294967295L) | (((long) i10) << 32));
    }

    /* JADX INFO: renamed from: getCenter-ozmzZPI, reason: not valid java name */
    public static final long m4231getCenterozmzZPI(long j10) {
        return IntOffsetKt.IntOffset(IntSize.m4225getWidthimpl(j10) / 2, IntSize.m4224getHeightimpl(j10) / 2);
    }

    @Stable
    /* JADX INFO: renamed from: getCenter-ozmzZPI$annotations, reason: not valid java name */
    public static /* synthetic */ void m4232getCenterozmzZPI$annotations(long j10) {
    }

    @Stable
    /* JADX INFO: renamed from: times-O0kMr_c, reason: not valid java name */
    public static final long m4233timesO0kMr_c(int i10, long j10) {
        return IntSize.m4227timesYEO4UFw(j10, i10);
    }

    @Stable
    @NotNull
    /* JADX INFO: renamed from: toIntRect-ozmzZPI, reason: not valid java name */
    public static final IntRect m4234toIntRectozmzZPI(long j10) {
        return IntRectKt.m4215IntRectVbeCjmY(IntOffset.Companion.m4193getZeronOccac(), j10);
    }

    @Stable
    /* JADX INFO: renamed from: toSize-ozmzZPI, reason: not valid java name */
    public static final long m4235toSizeozmzZPI(long j10) {
        return SizeKt.Size(IntSize.m4225getWidthimpl(j10), IntSize.m4224getHeightimpl(j10));
    }
}
