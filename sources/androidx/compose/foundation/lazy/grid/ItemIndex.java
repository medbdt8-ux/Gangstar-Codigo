package androidx.compose.foundation.lazy.grid;

/* JADX INFO: loaded from: classes.dex */
public final class ItemIndex {
    private final int value;

    private /* synthetic */ ItemIndex(int i10) {
        this.value = i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ ItemIndex m601boximpl(int i10) {
        return new ItemIndex(i10);
    }

    /* JADX INFO: renamed from: compareTo-YGsSkvE, reason: not valid java name */
    public static final int m602compareToYGsSkvE(int i10, int i11) {
        return i10 - i11;
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m603constructorimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: dec-VZbfaAc, reason: not valid java name */
    public static final int m604decVZbfaAc(int i10) {
        return m603constructorimpl(i10 - 1);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m605equalsimpl(int i10, Object obj) {
        return (obj instanceof ItemIndex) && i10 == ((ItemIndex) obj).m613unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m606equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m607hashCodeimpl(int i10) {
        return Integer.hashCode(i10);
    }

    /* JADX INFO: renamed from: inc-VZbfaAc, reason: not valid java name */
    public static final int m608incVZbfaAc(int i10) {
        return m603constructorimpl(i10 + 1);
    }

    /* JADX INFO: renamed from: minus-41DfMLM, reason: not valid java name */
    public static final int m609minus41DfMLM(int i10, int i11) {
        return m603constructorimpl(i10 - i11);
    }

    /* JADX INFO: renamed from: minus-AoD1bsw, reason: not valid java name */
    public static final int m610minusAoD1bsw(int i10, int i11) {
        return m603constructorimpl(i10 - i11);
    }

    /* JADX INFO: renamed from: plus-AoD1bsw, reason: not valid java name */
    public static final int m611plusAoD1bsw(int i10, int i11) {
        return m603constructorimpl(i10 + i11);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m612toStringimpl(int i10) {
        return "ItemIndex(value=" + i10 + ')';
    }

    public boolean equals(Object obj) {
        return m605equalsimpl(this.value, obj);
    }

    public final int getValue() {
        return this.value;
    }

    public int hashCode() {
        return m607hashCodeimpl(this.value);
    }

    public String toString() {
        return m612toStringimpl(this.value);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m613unboximpl() {
        return this.value;
    }
}
