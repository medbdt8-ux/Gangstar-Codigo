package androidx.compose.ui.text.font;

import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class FontSynthesis {
    private final int value;

    @NotNull
    public static final Companion Companion = new Companion(null);
    private static final int None = m3798constructorimpl(0);
    private static final int All = m3798constructorimpl(1);
    private static final int Weight = m3798constructorimpl(2);
    private static final int Style = m3798constructorimpl(3);

    public static final class Companion {
        public /* synthetic */ Companion(l lVar) {
            this();
        }

        /* JADX INFO: renamed from: getAll-GVVA2EU, reason: not valid java name */
        public final int m3806getAllGVVA2EU() {
            return FontSynthesis.All;
        }

        /* JADX INFO: renamed from: getNone-GVVA2EU, reason: not valid java name */
        public final int m3807getNoneGVVA2EU() {
            return FontSynthesis.None;
        }

        /* JADX INFO: renamed from: getStyle-GVVA2EU, reason: not valid java name */
        public final int m3808getStyleGVVA2EU() {
            return FontSynthesis.Style;
        }

        /* JADX INFO: renamed from: getWeight-GVVA2EU, reason: not valid java name */
        public final int m3809getWeightGVVA2EU() {
            return FontSynthesis.Weight;
        }

        private Companion() {
        }
    }

    private /* synthetic */ FontSynthesis(int i10) {
        this.value = i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ FontSynthesis m3797boximpl(int i10) {
        return new FontSynthesis(i10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m3798constructorimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m3799equalsimpl(int i10, Object obj) {
        return (obj instanceof FontSynthesis) && i10 == ((FontSynthesis) obj).m3805unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m3800equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m3801hashCodeimpl(int i10) {
        return Integer.hashCode(i10);
    }

    /* JADX INFO: renamed from: isStyleOn-impl$ui_text_release, reason: not valid java name */
    public static final boolean m3802isStyleOnimpl$ui_text_release(int i10) {
        return m3800equalsimpl0(i10, All) || m3800equalsimpl0(i10, Style);
    }

    /* JADX INFO: renamed from: isWeightOn-impl$ui_text_release, reason: not valid java name */
    public static final boolean m3803isWeightOnimpl$ui_text_release(int i10) {
        return m3800equalsimpl0(i10, All) || m3800equalsimpl0(i10, Weight);
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m3804toStringimpl(int i10) {
        return m3800equalsimpl0(i10, None) ? "None" : m3800equalsimpl0(i10, All) ? "All" : m3800equalsimpl0(i10, Weight) ? "Weight" : m3800equalsimpl0(i10, Style) ? "Style" : "Invalid";
    }

    public boolean equals(Object obj) {
        return m3799equalsimpl(this.value, obj);
    }

    public int hashCode() {
        return m3801hashCodeimpl(this.value);
    }

    @NotNull
    public String toString() {
        return m3804toStringimpl(this.value);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m3805unboximpl() {
        return this.value;
    }
}
