package androidx.compose.ui.text;

import androidx.compose.runtime.Immutable;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Immutable
public final class TextRange {

    @NotNull
    public static final Companion Companion = new Companion(null);
    private static final long Zero = TextRangeKt.TextRange(0);
    private final long packedValue;

    public static final class Companion {
        public /* synthetic */ Companion(l lVar) {
            this();
        }

        /* JADX INFO: renamed from: getZero-d9O1mEE, reason: not valid java name */
        public final long m3718getZerod9O1mEE() {
            return TextRange.Zero;
        }

        private Companion() {
        }
    }

    private /* synthetic */ TextRange(long j10) {
        this.packedValue = j10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ TextRange m3701boximpl(long j10) {
        return new TextRange(j10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m3702constructorimpl(long j10) {
        return j10;
    }

    /* JADX INFO: renamed from: contains-5zc-tL8, reason: not valid java name */
    public static final boolean m3703contains5zctL8(long j10, long j11) {
        return m3711getMinimpl(j10) <= m3711getMinimpl(j11) && m3710getMaximpl(j11) <= m3710getMaximpl(j10);
    }

    /* JADX INFO: renamed from: contains-impl, reason: not valid java name */
    public static final boolean m3704containsimpl(long j10, int i10) {
        return i10 < m3710getMaximpl(j10) && m3711getMinimpl(j10) <= i10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m3705equalsimpl(long j10, Object obj) {
        return (obj instanceof TextRange) && j10 == ((TextRange) obj).m3717unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m3706equalsimpl0(long j10, long j11) {
        return j10 == j11;
    }

    /* JADX INFO: renamed from: getCollapsed-impl, reason: not valid java name */
    public static final boolean m3707getCollapsedimpl(long j10) {
        return m3713getStartimpl(j10) == m3708getEndimpl(j10);
    }

    /* JADX INFO: renamed from: getEnd-impl, reason: not valid java name */
    public static final int m3708getEndimpl(long j10) {
        return (int) (j10 & 4294967295L);
    }

    /* JADX INFO: renamed from: getLength-impl, reason: not valid java name */
    public static final int m3709getLengthimpl(long j10) {
        return m3710getMaximpl(j10) - m3711getMinimpl(j10);
    }

    /* JADX INFO: renamed from: getMax-impl, reason: not valid java name */
    public static final int m3710getMaximpl(long j10) {
        return m3713getStartimpl(j10) > m3708getEndimpl(j10) ? m3713getStartimpl(j10) : m3708getEndimpl(j10);
    }

    /* JADX INFO: renamed from: getMin-impl, reason: not valid java name */
    public static final int m3711getMinimpl(long j10) {
        return m3713getStartimpl(j10) > m3708getEndimpl(j10) ? m3708getEndimpl(j10) : m3713getStartimpl(j10);
    }

    /* JADX INFO: renamed from: getReversed-impl, reason: not valid java name */
    public static final boolean m3712getReversedimpl(long j10) {
        return m3713getStartimpl(j10) > m3708getEndimpl(j10);
    }

    /* JADX INFO: renamed from: getStart-impl, reason: not valid java name */
    public static final int m3713getStartimpl(long j10) {
        return (int) (j10 >> 32);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m3714hashCodeimpl(long j10) {
        return Long.hashCode(j10);
    }

    /* JADX INFO: renamed from: intersects-5zc-tL8, reason: not valid java name */
    public static final boolean m3715intersects5zctL8(long j10, long j11) {
        return m3711getMinimpl(j10) < m3710getMaximpl(j11) && m3711getMinimpl(j11) < m3710getMaximpl(j10);
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m3716toStringimpl(long j10) {
        return "TextRange(" + m3713getStartimpl(j10) + ", " + m3708getEndimpl(j10) + ')';
    }

    public boolean equals(Object obj) {
        return m3705equalsimpl(this.packedValue, obj);
    }

    public int hashCode() {
        return m3714hashCodeimpl(this.packedValue);
    }

    @NotNull
    public String toString() {
        return m3716toStringimpl(this.packedValue);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m3717unboximpl() {
        return this.packedValue;
    }
}
