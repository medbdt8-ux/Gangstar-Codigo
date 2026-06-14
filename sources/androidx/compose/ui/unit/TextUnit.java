package androidx.compose.ui.unit;

import androidx.compose.runtime.Immutable;
import androidx.compose.runtime.Stable;
import androidx.compose.ui.unit.TextUnitType;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Immutable
public final class TextUnit {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private static final TextUnitType[] TextUnitTypes;
    private static final long Unspecified;
    private final long packedValue;

    public static final class Companion {
        public /* synthetic */ Companion(l lVar) {
            this();
        }

        @Stable
        /* JADX INFO: renamed from: getUnspecified-XSAIIZE$annotations, reason: not valid java name */
        public static /* synthetic */ void m4256getUnspecifiedXSAIIZE$annotations() {
        }

        @NotNull
        public final TextUnitType[] getTextUnitTypes$ui_unit_release() {
            return TextUnit.TextUnitTypes;
        }

        /* JADX INFO: renamed from: getUnspecified-XSAIIZE, reason: not valid java name */
        public final long m4257getUnspecifiedXSAIIZE() {
            return TextUnit.Unspecified;
        }

        private Companion() {
        }
    }

    static {
        TextUnitType.Companion companion = TextUnitType.Companion;
        TextUnitTypes = new TextUnitType[]{TextUnitType.m4271boximpl(companion.m4280getUnspecifiedUIouoOA()), TextUnitType.m4271boximpl(companion.m4279getSpUIouoOA()), TextUnitType.m4271boximpl(companion.m4278getEmUIouoOA())};
        Unspecified = TextUnitKt.pack(0L, Float.NaN);
    }

    private /* synthetic */ TextUnit(long j10) {
        this.packedValue = j10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ TextUnit m4236boximpl(long j10) {
        return new TextUnit(j10);
    }

    /* JADX INFO: renamed from: compareTo--R2X_6o, reason: not valid java name */
    public static final int m4237compareToR2X_6o(long j10, long j11) {
        TextUnitKt.m4260checkArithmeticNB67dxo(j10, j11);
        return Float.compare(m4246getValueimpl(j10), m4246getValueimpl(j11));
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m4238constructorimpl(long j10) {
        return j10;
    }

    /* JADX INFO: renamed from: div-kPz2Gy4, reason: not valid java name */
    public static final long m4240divkPz2Gy4(long j10, float f10) {
        TextUnitKt.m4259checkArithmeticR2X_6o(j10);
        return TextUnitKt.pack(m4244getRawTypeimpl(j10), m4246getValueimpl(j10) / f10);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m4242equalsimpl(long j10, Object obj) {
        return (obj instanceof TextUnit) && j10 == ((TextUnit) obj).m4255unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m4243equalsimpl0(long j10, long j11) {
        return j10 == j11;
    }

    public static /* synthetic */ void getRawType$annotations() {
    }

    /* JADX INFO: renamed from: getRawType-impl, reason: not valid java name */
    public static final long m4244getRawTypeimpl(long j10) {
        return j10 & 1095216660480L;
    }

    /* JADX INFO: renamed from: getType-UIouoOA, reason: not valid java name */
    public static final long m4245getTypeUIouoOA(long j10) {
        return TextUnitTypes[(int) (m4244getRawTypeimpl(j10) >>> 32)].m4277unboximpl();
    }

    /* JADX INFO: renamed from: getValue-impl, reason: not valid java name */
    public static final float m4246getValueimpl(long j10) {
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.f77905a;
        return Float.intBitsToFloat((int) (j10 & 4294967295L));
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m4247hashCodeimpl(long j10) {
        return Long.hashCode(j10);
    }

    /* JADX INFO: renamed from: isEm-impl, reason: not valid java name */
    public static final boolean m4248isEmimpl(long j10) {
        return m4244getRawTypeimpl(j10) == 8589934592L;
    }

    /* JADX INFO: renamed from: isSp-impl, reason: not valid java name */
    public static final boolean m4249isSpimpl(long j10) {
        return m4244getRawTypeimpl(j10) == 4294967296L;
    }

    /* JADX INFO: renamed from: times-kPz2Gy4, reason: not valid java name */
    public static final long m4251timeskPz2Gy4(long j10, float f10) {
        TextUnitKt.m4259checkArithmeticR2X_6o(j10);
        return TextUnitKt.pack(m4244getRawTypeimpl(j10), m4246getValueimpl(j10) * f10);
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m4253toStringimpl(long j10) {
        long jM4245getTypeUIouoOA = m4245getTypeUIouoOA(j10);
        TextUnitType.Companion companion = TextUnitType.Companion;
        if (TextUnitType.m4274equalsimpl0(jM4245getTypeUIouoOA, companion.m4280getUnspecifiedUIouoOA())) {
            return "Unspecified";
        }
        if (TextUnitType.m4274equalsimpl0(jM4245getTypeUIouoOA, companion.m4279getSpUIouoOA())) {
            return m4246getValueimpl(j10) + ".sp";
        }
        if (!TextUnitType.m4274equalsimpl0(jM4245getTypeUIouoOA, companion.m4278getEmUIouoOA())) {
            return "Invalid";
        }
        return m4246getValueimpl(j10) + ".em";
    }

    /* JADX INFO: renamed from: unaryMinus-XSAIIZE, reason: not valid java name */
    public static final long m4254unaryMinusXSAIIZE(long j10) {
        TextUnitKt.m4259checkArithmeticR2X_6o(j10);
        return TextUnitKt.pack(m4244getRawTypeimpl(j10), -m4246getValueimpl(j10));
    }

    public boolean equals(Object obj) {
        return m4242equalsimpl(this.packedValue, obj);
    }

    public int hashCode() {
        return m4247hashCodeimpl(this.packedValue);
    }

    @NotNull
    public String toString() {
        return m4253toStringimpl(this.packedValue);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m4255unboximpl() {
        return this.packedValue;
    }

    /* JADX INFO: renamed from: div-kPz2Gy4, reason: not valid java name */
    public static final long m4239divkPz2Gy4(long j10, double d10) {
        TextUnitKt.m4259checkArithmeticR2X_6o(j10);
        return TextUnitKt.pack(m4244getRawTypeimpl(j10), (float) (((double) m4246getValueimpl(j10)) / d10));
    }

    /* JADX INFO: renamed from: times-kPz2Gy4, reason: not valid java name */
    public static final long m4250timeskPz2Gy4(long j10, double d10) {
        TextUnitKt.m4259checkArithmeticR2X_6o(j10);
        return TextUnitKt.pack(m4244getRawTypeimpl(j10), (float) (((double) m4246getValueimpl(j10)) * d10));
    }

    /* JADX INFO: renamed from: div-kPz2Gy4, reason: not valid java name */
    public static final long m4241divkPz2Gy4(long j10, int i10) {
        TextUnitKt.m4259checkArithmeticR2X_6o(j10);
        return TextUnitKt.pack(m4244getRawTypeimpl(j10), m4246getValueimpl(j10) / i10);
    }

    /* JADX INFO: renamed from: times-kPz2Gy4, reason: not valid java name */
    public static final long m4252timeskPz2Gy4(long j10, int i10) {
        TextUnitKt.m4259checkArithmeticR2X_6o(j10);
        return TextUnitKt.pack(m4244getRawTypeimpl(j10), m4246getValueimpl(j10) * i10);
    }
}
