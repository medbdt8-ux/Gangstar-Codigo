package androidx.compose.ui.unit;

import androidx.compose.runtime.Stable;
import androidx.compose.ui.util.MathHelpersKt;
import kotlin.jvm.internal.Intrinsics;
import oc.a;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class TextUnitKt {
    private static final long UNIT_MASK = 1095216660480L;
    private static final long UNIT_TYPE_EM = 8589934592L;
    private static final long UNIT_TYPE_SP = 4294967296L;
    private static final long UNIT_TYPE_UNSPECIFIED = 0;

    @ExperimentalUnitApi
    /* JADX INFO: renamed from: TextUnit-anM5pPY, reason: not valid java name */
    public static final long m4258TextUnitanM5pPY(float f10, long j10) {
        return pack(j10, f10);
    }

    /* JADX INFO: renamed from: checkArithmetic--R2X_6o, reason: not valid java name */
    public static final void m4259checkArithmeticR2X_6o(long j10) {
        if (m4264isUnspecifiedR2X_6o(j10)) {
            throw new IllegalArgumentException("Cannot perform operation for Unspecified type.");
        }
    }

    /* JADX INFO: renamed from: checkArithmetic-NB67dxo, reason: not valid java name */
    public static final void m4260checkArithmeticNB67dxo(long j10, long j11) {
        if (m4264isUnspecifiedR2X_6o(j10) || m4264isUnspecifiedR2X_6o(j11)) {
            throw new IllegalArgumentException("Cannot perform operation for Unspecified type.");
        }
        if (TextUnitType.m4274equalsimpl0(TextUnit.m4245getTypeUIouoOA(j10), TextUnit.m4245getTypeUIouoOA(j11))) {
            return;
        }
        throw new IllegalArgumentException(("Cannot perform operation for " + ((Object) TextUnitType.m4276toStringimpl(TextUnit.m4245getTypeUIouoOA(j10))) + " and " + ((Object) TextUnitType.m4276toStringimpl(TextUnit.m4245getTypeUIouoOA(j11)))).toString());
    }

    /* JADX INFO: renamed from: checkArithmetic-vU-0ePk, reason: not valid java name */
    public static final void m4261checkArithmeticvU0ePk(long j10, long j11, long j12) {
        if (m4264isUnspecifiedR2X_6o(j10) || m4264isUnspecifiedR2X_6o(j11) || m4264isUnspecifiedR2X_6o(j12)) {
            throw new IllegalArgumentException("Cannot perform operation for Unspecified type.");
        }
        if (TextUnitType.m4274equalsimpl0(TextUnit.m4245getTypeUIouoOA(j10), TextUnit.m4245getTypeUIouoOA(j11)) && TextUnitType.m4274equalsimpl0(TextUnit.m4245getTypeUIouoOA(j11), TextUnit.m4245getTypeUIouoOA(j12))) {
            return;
        }
        throw new IllegalArgumentException(("Cannot perform operation for " + ((Object) TextUnitType.m4276toStringimpl(TextUnit.m4245getTypeUIouoOA(j10))) + " and " + ((Object) TextUnitType.m4276toStringimpl(TextUnit.m4245getTypeUIouoOA(j11)))).toString());
    }

    public static final long getEm(float f10) {
        return pack(UNIT_TYPE_EM, f10);
    }

    @Stable
    public static /* synthetic */ void getEm$annotations(double d10) {
    }

    public static final long getSp(float f10) {
        return pack(UNIT_TYPE_SP, f10);
    }

    @Stable
    public static /* synthetic */ void getSp$annotations(double d10) {
    }

    /* JADX INFO: renamed from: isSpecified--R2X_6o, reason: not valid java name */
    public static final boolean m4262isSpecifiedR2X_6o(long j10) {
        return !m4264isUnspecifiedR2X_6o(j10);
    }

    @Stable
    /* JADX INFO: renamed from: isSpecified--R2X_6o$annotations, reason: not valid java name */
    public static /* synthetic */ void m4263isSpecifiedR2X_6o$annotations(long j10) {
    }

    /* JADX INFO: renamed from: isUnspecified--R2X_6o, reason: not valid java name */
    public static final boolean m4264isUnspecifiedR2X_6o(long j10) {
        return TextUnit.m4244getRawTypeimpl(j10) == 0;
    }

    @Stable
    /* JADX INFO: renamed from: isUnspecified--R2X_6o$annotations, reason: not valid java name */
    public static /* synthetic */ void m4265isUnspecifiedR2X_6o$annotations(long j10) {
    }

    @Stable
    /* JADX INFO: renamed from: lerp-C3pnCVY, reason: not valid java name */
    public static final long m4266lerpC3pnCVY(long j10, long j11, float f10) {
        m4260checkArithmeticNB67dxo(j10, j11);
        return pack(TextUnit.m4244getRawTypeimpl(j10), MathHelpersKt.lerp(TextUnit.m4246getValueimpl(j10), TextUnit.m4246getValueimpl(j11), f10));
    }

    public static final long pack(long j10, float f10) {
        return TextUnit.m4238constructorimpl(j10 | (((long) Float.floatToIntBits(f10)) & 4294967295L));
    }

    /* JADX INFO: renamed from: takeOrElse-eAf_CNQ, reason: not valid java name */
    public static final long m4267takeOrElseeAf_CNQ(long j10, @NotNull a block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return !m4264isUnspecifiedR2X_6o(j10) ? j10 : ((TextUnit) block.invoke()).m4255unboximpl();
    }

    @Stable
    /* JADX INFO: renamed from: times-mpE4wyQ, reason: not valid java name */
    public static final long m4269timesmpE4wyQ(float f10, long j10) {
        m4259checkArithmeticR2X_6o(j10);
        return pack(TextUnit.m4244getRawTypeimpl(j10), f10 * TextUnit.m4246getValueimpl(j10));
    }

    public static final long getEm(double d10) {
        return pack(UNIT_TYPE_EM, (float) d10);
    }

    @Stable
    public static /* synthetic */ void getEm$annotations(float f10) {
    }

    public static final long getSp(double d10) {
        return pack(UNIT_TYPE_SP, (float) d10);
    }

    @Stable
    public static /* synthetic */ void getSp$annotations(float f10) {
    }

    public static final long getEm(int i10) {
        return pack(UNIT_TYPE_EM, i10);
    }

    @Stable
    public static /* synthetic */ void getEm$annotations(int i10) {
    }

    public static final long getSp(int i10) {
        return pack(UNIT_TYPE_SP, i10);
    }

    @Stable
    public static /* synthetic */ void getSp$annotations(int i10) {
    }

    @Stable
    /* JADX INFO: renamed from: times-mpE4wyQ, reason: not valid java name */
    public static final long m4268timesmpE4wyQ(double d10, long j10) {
        m4259checkArithmeticR2X_6o(j10);
        return pack(TextUnit.m4244getRawTypeimpl(j10), ((float) d10) * TextUnit.m4246getValueimpl(j10));
    }

    @Stable
    /* JADX INFO: renamed from: times-mpE4wyQ, reason: not valid java name */
    public static final long m4270timesmpE4wyQ(int i10, long j10) {
        m4259checkArithmeticR2X_6o(j10);
        return pack(TextUnit.m4244getRawTypeimpl(j10), i10 * TextUnit.m4246getValueimpl(j10));
    }
}
