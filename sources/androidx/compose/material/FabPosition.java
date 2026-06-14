package androidx.compose.material;

import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class FabPosition {
    private final int value;

    @NotNull
    public static final Companion Companion = new Companion(null);
    private static final int Center = m1116constructorimpl(0);
    private static final int End = m1116constructorimpl(1);

    public static final class Companion {
        public /* synthetic */ Companion(l lVar) {
            this();
        }

        /* JADX INFO: renamed from: getCenter-5ygKITE, reason: not valid java name */
        public final int m1122getCenter5ygKITE() {
            return FabPosition.Center;
        }

        /* JADX INFO: renamed from: getEnd-5ygKITE, reason: not valid java name */
        public final int m1123getEnd5ygKITE() {
            return FabPosition.End;
        }

        private Companion() {
        }
    }

    private /* synthetic */ FabPosition(int i10) {
        this.value = i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ FabPosition m1115boximpl(int i10) {
        return new FabPosition(i10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m1116constructorimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m1117equalsimpl(int i10, Object obj) {
        return (obj instanceof FabPosition) && i10 == ((FabPosition) obj).m1121unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m1118equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m1119hashCodeimpl(int i10) {
        return Integer.hashCode(i10);
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m1120toStringimpl(int i10) {
        return m1118equalsimpl0(i10, Center) ? "FabPosition.Center" : "FabPosition.End";
    }

    public boolean equals(Object obj) {
        return m1117equalsimpl(this.value, obj);
    }

    public int hashCode() {
        return m1119hashCodeimpl(this.value);
    }

    @NotNull
    public String toString() {
        return m1120toStringimpl(this.value);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m1121unboximpl() {
        return this.value;
    }
}
