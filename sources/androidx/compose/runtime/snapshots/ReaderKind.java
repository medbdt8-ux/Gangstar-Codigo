package androidx.compose.runtime.snapshots;

import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class ReaderKind {

    @NotNull
    public static final Companion Companion = new Companion(null);
    private final int mask;

    public static final class Companion {
        public /* synthetic */ Companion(l lVar) {
            this();
        }

        /* JADX INFO: renamed from: getComposition-6f8NoZ8, reason: not valid java name */
        public final int m1489getComposition6f8NoZ8() {
            return ReaderKind.m1480constructorimpl(1);
        }

        /* JADX INFO: renamed from: getSnapshotFlow-6f8NoZ8, reason: not valid java name */
        public final int m1490getSnapshotFlow6f8NoZ8() {
            return ReaderKind.m1480constructorimpl(4);
        }

        /* JADX INFO: renamed from: getSnapshotStateObserver-6f8NoZ8, reason: not valid java name */
        public final int m1491getSnapshotStateObserver6f8NoZ8() {
            return ReaderKind.m1480constructorimpl(2);
        }

        private Companion() {
        }
    }

    private /* synthetic */ ReaderKind(int i10) {
        this.mask = i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ ReaderKind m1479boximpl(int i10) {
        return new ReaderKind(i10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m1480constructorimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: constructor-impl$default, reason: not valid java name */
    public static /* synthetic */ int m1481constructorimpl$default(int i10, int i11, l lVar) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        return m1480constructorimpl(i10);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m1482equalsimpl(int i10, Object obj) {
        return (obj instanceof ReaderKind) && i10 == ((ReaderKind) obj).m1488unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m1483equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m1484hashCodeimpl(int i10) {
        return Integer.hashCode(i10);
    }

    /* JADX INFO: renamed from: isReadIn-h_f27i8, reason: not valid java name */
    public static final boolean m1485isReadInh_f27i8(int i10, int i11) {
        return (i10 & i11) != 0;
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m1486toStringimpl(int i10) {
        return "ReaderKind(mask=" + i10 + ')';
    }

    /* JADX INFO: renamed from: withReadIn-3QSx2Dw, reason: not valid java name */
    public static final int m1487withReadIn3QSx2Dw(int i10, int i11) {
        return m1480constructorimpl(i10 | i11);
    }

    public boolean equals(Object obj) {
        return m1482equalsimpl(this.mask, obj);
    }

    public final int getMask() {
        return this.mask;
    }

    public int hashCode() {
        return m1484hashCodeimpl(this.mask);
    }

    public String toString() {
        return m1486toStringimpl(this.mask);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m1488unboximpl() {
        return this.mask;
    }
}
