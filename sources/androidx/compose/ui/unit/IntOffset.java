package androidx.compose.ui.unit;

import androidx.compose.runtime.Immutable;
import androidx.compose.runtime.Stable;
import kotlin.jvm.internal.l;
import kotlin.math.b;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Immutable
public final class IntOffset {

    @NotNull
    public static final Companion Companion = new Companion(null);
    private static final long Zero = IntOffsetKt.IntOffset(0, 0);
    private final long packedValue;

    public static final class Companion {
        public /* synthetic */ Companion(l lVar) {
            this();
        }

        /* JADX INFO: renamed from: getZero-nOcc-ac, reason: not valid java name */
        public final long m4193getZeronOccac() {
            return IntOffset.Zero;
        }

        private Companion() {
        }
    }

    private /* synthetic */ IntOffset(long j10) {
        this.packedValue = j10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ IntOffset m4174boximpl(long j10) {
        return new IntOffset(j10);
    }

    @Stable
    /* JADX INFO: renamed from: component1-impl, reason: not valid java name */
    public static final int m4175component1impl(long j10) {
        return m4183getXimpl(j10);
    }

    @Stable
    /* JADX INFO: renamed from: component2-impl, reason: not valid java name */
    public static final int m4176component2impl(long j10) {
        return m4184getYimpl(j10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m4177constructorimpl(long j10) {
        return j10;
    }

    /* JADX INFO: renamed from: copy-iSbpLlY, reason: not valid java name */
    public static final long m4178copyiSbpLlY(long j10, int i10, int i11) {
        return IntOffsetKt.IntOffset(i10, i11);
    }

    /* JADX INFO: renamed from: copy-iSbpLlY$default, reason: not valid java name */
    public static /* synthetic */ long m4179copyiSbpLlY$default(long j10, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = m4183getXimpl(j10);
        }
        if ((i12 & 2) != 0) {
            i11 = m4184getYimpl(j10);
        }
        return m4178copyiSbpLlY(j10, i10, i11);
    }

    @Stable
    /* JADX INFO: renamed from: div-Bjo55l4, reason: not valid java name */
    public static final long m4180divBjo55l4(long j10, float f10) {
        return IntOffsetKt.IntOffset(b.roundToInt(m4183getXimpl(j10) / f10), b.roundToInt(m4184getYimpl(j10) / f10));
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m4181equalsimpl(long j10, Object obj) {
        return (obj instanceof IntOffset) && j10 == ((IntOffset) obj).m4192unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m4182equalsimpl0(long j10, long j11) {
        return j10 == j11;
    }

    public static /* synthetic */ void getPackedValue$annotations() {
    }

    @Stable
    public static /* synthetic */ void getX$annotations() {
    }

    /* JADX INFO: renamed from: getX-impl, reason: not valid java name */
    public static final int m4183getXimpl(long j10) {
        return (int) (j10 >> 32);
    }

    @Stable
    public static /* synthetic */ void getY$annotations() {
    }

    /* JADX INFO: renamed from: getY-impl, reason: not valid java name */
    public static final int m4184getYimpl(long j10) {
        return (int) (j10 & 4294967295L);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m4185hashCodeimpl(long j10) {
        return Long.hashCode(j10);
    }

    @Stable
    /* JADX INFO: renamed from: minus-qkQi6aY, reason: not valid java name */
    public static final long m4186minusqkQi6aY(long j10, long j11) {
        return IntOffsetKt.IntOffset(m4183getXimpl(j10) - m4183getXimpl(j11), m4184getYimpl(j10) - m4184getYimpl(j11));
    }

    @Stable
    /* JADX INFO: renamed from: plus-qkQi6aY, reason: not valid java name */
    public static final long m4187plusqkQi6aY(long j10, long j11) {
        return IntOffsetKt.IntOffset(m4183getXimpl(j10) + m4183getXimpl(j11), m4184getYimpl(j10) + m4184getYimpl(j11));
    }

    @Stable
    /* JADX INFO: renamed from: rem-Bjo55l4, reason: not valid java name */
    public static final long m4188remBjo55l4(long j10, int i10) {
        return IntOffsetKt.IntOffset(m4183getXimpl(j10) % i10, m4184getYimpl(j10) % i10);
    }

    @Stable
    /* JADX INFO: renamed from: times-Bjo55l4, reason: not valid java name */
    public static final long m4189timesBjo55l4(long j10, float f10) {
        return IntOffsetKt.IntOffset(b.roundToInt(m4183getXimpl(j10) * f10), b.roundToInt(m4184getYimpl(j10) * f10));
    }

    @Stable
    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m4190toStringimpl(long j10) {
        return '(' + m4183getXimpl(j10) + ", " + m4184getYimpl(j10) + ')';
    }

    @Stable
    /* JADX INFO: renamed from: unaryMinus-nOcc-ac, reason: not valid java name */
    public static final long m4191unaryMinusnOccac(long j10) {
        return IntOffsetKt.IntOffset(-m4183getXimpl(j10), -m4184getYimpl(j10));
    }

    public boolean equals(Object obj) {
        return m4181equalsimpl(this.packedValue, obj);
    }

    public int hashCode() {
        return m4185hashCodeimpl(this.packedValue);
    }

    @Stable
    @NotNull
    public String toString() {
        return m4190toStringimpl(this.packedValue);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m4192unboximpl() {
        return this.packedValue;
    }
}
