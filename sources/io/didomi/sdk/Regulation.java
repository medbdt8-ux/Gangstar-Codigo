package io.didomi.sdk;

import androidx.annotation.Keep;
import com.tapjoy.TapjoyConstants;
import java.util.Locale;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes10.dex */
@Keep
public final class Regulation {
    private static final /* synthetic */ kc.a $ENTRIES;
    private static final /* synthetic */ Regulation[] $VALUES;

    @NotNull
    public static final a Companion;

    @NotNull
    private final String dcsKey;
    private final boolean mixed;

    @NotNull
    private final String tokenKey;

    @NotNull
    private final String value;
    public static final Regulation GDPR = new Regulation("GDPR", 0, TapjoyConstants.PREF_SUBJECT_TO_GDPR, false, "Didomi_Token", "Didomi_DCS_GDPR");
    public static final Regulation CCPA = new Regulation("CCPA", 1, "ccpa", false, "Didomi_Token_CCPA", "Didomi_DCS_CCPA");
    public static final Regulation CPA = new Regulation("CPA", 2, "cpa", true, "Didomi_Token_CPA", "Didomi_DCS_CPA");
    public static final Regulation CPRA = new Regulation("CPRA", 3, "cpra", true, "Didomi_Token_CPRA", "Didomi_DCS_CPRA");
    public static final Regulation CTDPA = new Regulation("CTDPA", 4, "ctdpa", true, "Didomi_Token_CTDPA", "Didomi_DCS_CTDPA");
    public static final Regulation DPDPA = new Regulation("DPDPA", 5, "dpdpa", true, "Didomi_Token_DPDPA", "Didomi_DCS_DPDPA");
    public static final Regulation FDBR = new Regulation("FDBR", 6, "fdbr", true, "Didomi_Token_FDBR", "Didomi_DCS_FDBR");
    public static final Regulation ICDPA = new Regulation("ICDPA", 7, "icdpa", true, "Didomi_Token_ICDPA", "Didomi_DCS_ICDPA");
    public static final Regulation INCDPA = new Regulation("INCDPA", 8, "incdpa", true, "Didomi_Token_INCDPA", "Didomi_DCS_INCDPA");
    public static final Regulation KCDPA = new Regulation("KCDPA", 9, "kcdpa", true, "Didomi_Token_KCDPA", "Didomi_DCS_KCDPA");
    public static final Regulation MCDPA = new Regulation("MCDPA", 10, "mcdpa", true, "Didomi_Token_MCDPA", "Didomi_DCS_MCDPA");
    public static final Regulation MNCDPA = new Regulation("MNCDPA", 11, "mncdpa", true, "Didomi_Token_MNCDPA", "Didomi_DCS_MNCDPA");
    public static final Regulation MODPA = new Regulation("MODPA", 12, "modpa", true, "Didomi_Token_MODPA", "Didomi_DCS_MODPA");
    public static final Regulation NDPA = new Regulation("NDPA", 13, "ndpa", true, "Didomi_Token_NDPA", "Didomi_DCS_NDPA");
    public static final Regulation NHPA = new Regulation("NHPA", 14, "nhpa", true, "Didomi_Token_NHPA", "Didomi_DCS_NHPA");
    public static final Regulation NJDPA = new Regulation("NJDPA", 15, "njdpa", true, "Didomi_Token_NJDPA", "Didomi_DCS_NJDPA");
    public static final Regulation OCPA = new Regulation("OCPA", 16, "ocpa", true, "Didomi_Token_OCPA", "Didomi_DCS_OCPA");
    public static final Regulation RIDTPPA = new Regulation("RIDTPPA", 17, "ridtppa", true, "Didomi_Token_RIDTPPA", "Didomi_DCS_RIDTPPA");
    public static final Regulation TDPSA = new Regulation("TDPSA", 18, "tdpsa", true, "Didomi_Token_TDPSA", "Didomi_DCS_TDPSA");
    public static final Regulation TIPA = new Regulation("TIPA", 19, "tipa", true, "Didomi_Token_TIPA", "Didomi_DCS_TIPA");
    public static final Regulation UCPA = new Regulation("UCPA", 20, "ucpa", true, "Didomi_Token_UCPA", "Didomi_DCS_UCPA");
    public static final Regulation VCDPA = new Regulation("VCDPA", 21, "vcdpa", true, "Didomi_Token_VCDPA", "Didomi_DCS_VCDPA");
    public static final Regulation NONE = new Regulation("NONE", 22, "none", false, "Didomi_Token_NONE", "Didomi_DCS_NONE");

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        @Nullable
        public final Regulation a(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            Locale ENGLISH = Locale.ENGLISH;
            Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
            String lowerCase = value.toLowerCase(ENGLISH);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            Regulation regulation = Regulation.CCPA;
            if (Intrinsics.areEqual(lowerCase, regulation.getValue())) {
                return regulation;
            }
            Regulation regulation2 = Regulation.CPA;
            if (Intrinsics.areEqual(lowerCase, regulation2.getValue())) {
                return regulation2;
            }
            Regulation regulation3 = Regulation.CPRA;
            if (Intrinsics.areEqual(lowerCase, regulation3.getValue())) {
                return regulation3;
            }
            Regulation regulation4 = Regulation.CTDPA;
            if (Intrinsics.areEqual(lowerCase, regulation4.getValue())) {
                return regulation4;
            }
            Regulation regulation5 = Regulation.DPDPA;
            if (Intrinsics.areEqual(lowerCase, regulation5.getValue())) {
                return regulation5;
            }
            Regulation regulation6 = Regulation.FDBR;
            if (Intrinsics.areEqual(lowerCase, regulation6.getValue())) {
                return regulation6;
            }
            Regulation regulation7 = Regulation.GDPR;
            if (Intrinsics.areEqual(lowerCase, regulation7.getValue())) {
                return regulation7;
            }
            Regulation regulation8 = Regulation.ICDPA;
            if (Intrinsics.areEqual(lowerCase, regulation8.getValue())) {
                return regulation8;
            }
            Regulation regulation9 = Regulation.INCDPA;
            if (Intrinsics.areEqual(lowerCase, regulation9.getValue())) {
                return regulation9;
            }
            Regulation regulation10 = Regulation.KCDPA;
            if (Intrinsics.areEqual(lowerCase, regulation10.getValue())) {
                return regulation10;
            }
            Regulation regulation11 = Regulation.MCDPA;
            if (Intrinsics.areEqual(lowerCase, regulation11.getValue())) {
                return regulation11;
            }
            Regulation regulation12 = Regulation.MNCDPA;
            if (Intrinsics.areEqual(lowerCase, regulation12.getValue())) {
                return regulation12;
            }
            Regulation regulation13 = Regulation.MODPA;
            if (Intrinsics.areEqual(lowerCase, regulation13.getValue())) {
                return regulation13;
            }
            Regulation regulation14 = Regulation.NDPA;
            if (Intrinsics.areEqual(lowerCase, regulation14.getValue())) {
                return regulation14;
            }
            Regulation regulation15 = Regulation.NHPA;
            if (Intrinsics.areEqual(lowerCase, regulation15.getValue())) {
                return regulation15;
            }
            Regulation regulation16 = Regulation.NJDPA;
            if (Intrinsics.areEqual(lowerCase, regulation16.getValue())) {
                return regulation16;
            }
            Regulation regulation17 = Regulation.NONE;
            if (Intrinsics.areEqual(lowerCase, regulation17.getValue())) {
                return regulation17;
            }
            Regulation regulation18 = Regulation.OCPA;
            if (Intrinsics.areEqual(lowerCase, regulation18.getValue())) {
                return regulation18;
            }
            Regulation regulation19 = Regulation.RIDTPPA;
            if (Intrinsics.areEqual(lowerCase, regulation19.getValue())) {
                return regulation19;
            }
            Regulation regulation20 = Regulation.TDPSA;
            if (Intrinsics.areEqual(lowerCase, regulation20.getValue())) {
                return regulation20;
            }
            Regulation regulation21 = Regulation.TIPA;
            if (Intrinsics.areEqual(lowerCase, regulation21.getValue())) {
                return regulation21;
            }
            Regulation regulation22 = Regulation.UCPA;
            if (Intrinsics.areEqual(lowerCase, regulation22.getValue())) {
                return regulation22;
            }
            Regulation regulation23 = Regulation.VCDPA;
            if (Intrinsics.areEqual(lowerCase, regulation23.getValue())) {
                return regulation23;
            }
            return null;
        }

        private a() {
        }
    }

    private static final /* synthetic */ Regulation[] $values() {
        return new Regulation[]{GDPR, CCPA, CPA, CPRA, CTDPA, DPDPA, FDBR, ICDPA, INCDPA, KCDPA, MCDPA, MNCDPA, MODPA, NDPA, NHPA, NJDPA, OCPA, RIDTPPA, TDPSA, TIPA, UCPA, VCDPA, NONE};
    }

    static {
        Regulation[] regulationArr$values = $values();
        $VALUES = regulationArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(regulationArr$values);
        Companion = new a(null);
    }

    private Regulation(String str, int i10, String str2, boolean z10, String str3, String str4) {
        this.value = str2;
        this.mixed = z10;
        this.tokenKey = str3;
        this.dcsKey = str4;
    }

    @NotNull
    public static kc.a getEntries() {
        return $ENTRIES;
    }

    public static Regulation valueOf(String str) {
        return (Regulation) Enum.valueOf(Regulation.class, str);
    }

    public static Regulation[] values() {
        return (Regulation[]) $VALUES.clone();
    }

    @NotNull
    public final String getDcsKey() {
        return this.dcsKey;
    }

    public final boolean getMixed() {
        return this.mixed;
    }

    @NotNull
    public final String getTokenKey() {
        return this.tokenKey;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }
}
