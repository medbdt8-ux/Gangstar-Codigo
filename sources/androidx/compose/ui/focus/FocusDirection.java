package androidx.compose.ui.focus;

import androidx.compose.ui.ExperimentalComposeUiApi;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class FocusDirection {
    private final int value;

    @NotNull
    public static final Companion Companion = new Companion(null);
    private static final int Next = m1525constructorimpl(1);
    private static final int Previous = m1525constructorimpl(2);
    private static final int Left = m1525constructorimpl(3);
    private static final int Right = m1525constructorimpl(4);
    private static final int Up = m1525constructorimpl(5);
    private static final int Down = m1525constructorimpl(6);
    private static final int In = m1525constructorimpl(7);
    private static final int Out = m1525constructorimpl(8);

    public static final class Companion {
        public /* synthetic */ Companion(l lVar) {
            this();
        }

        @ExperimentalComposeUiApi
        /* JADX INFO: renamed from: getIn-dhqQ-8s$annotations, reason: not valid java name */
        public static /* synthetic */ void m1531getIndhqQ8s$annotations() {
        }

        @ExperimentalComposeUiApi
        /* JADX INFO: renamed from: getOut-dhqQ-8s$annotations, reason: not valid java name */
        public static /* synthetic */ void m1532getOutdhqQ8s$annotations() {
        }

        /* JADX INFO: renamed from: getDown-dhqQ-8s, reason: not valid java name */
        public final int m1533getDowndhqQ8s() {
            return FocusDirection.Down;
        }

        /* JADX INFO: renamed from: getIn-dhqQ-8s, reason: not valid java name */
        public final int m1534getIndhqQ8s() {
            return FocusDirection.In;
        }

        /* JADX INFO: renamed from: getLeft-dhqQ-8s, reason: not valid java name */
        public final int m1535getLeftdhqQ8s() {
            return FocusDirection.Left;
        }

        /* JADX INFO: renamed from: getNext-dhqQ-8s, reason: not valid java name */
        public final int m1536getNextdhqQ8s() {
            return FocusDirection.Next;
        }

        /* JADX INFO: renamed from: getOut-dhqQ-8s, reason: not valid java name */
        public final int m1537getOutdhqQ8s() {
            return FocusDirection.Out;
        }

        /* JADX INFO: renamed from: getPrevious-dhqQ-8s, reason: not valid java name */
        public final int m1538getPreviousdhqQ8s() {
            return FocusDirection.Previous;
        }

        /* JADX INFO: renamed from: getRight-dhqQ-8s, reason: not valid java name */
        public final int m1539getRightdhqQ8s() {
            return FocusDirection.Right;
        }

        /* JADX INFO: renamed from: getUp-dhqQ-8s, reason: not valid java name */
        public final int m1540getUpdhqQ8s() {
            return FocusDirection.Up;
        }

        private Companion() {
        }
    }

    private /* synthetic */ FocusDirection(int i10) {
        this.value = i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ FocusDirection m1524boximpl(int i10) {
        return new FocusDirection(i10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m1525constructorimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m1526equalsimpl(int i10, Object obj) {
        return (obj instanceof FocusDirection) && i10 == ((FocusDirection) obj).m1530unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m1527equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m1528hashCodeimpl(int i10) {
        return Integer.hashCode(i10);
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m1529toStringimpl(int i10) {
        return m1527equalsimpl0(i10, Next) ? "Next" : m1527equalsimpl0(i10, Previous) ? "Previous" : m1527equalsimpl0(i10, Left) ? "Left" : m1527equalsimpl0(i10, Right) ? "Right" : m1527equalsimpl0(i10, Up) ? "Up" : m1527equalsimpl0(i10, Down) ? "Down" : m1527equalsimpl0(i10, In) ? "In" : m1527equalsimpl0(i10, Out) ? "Out" : "Invalid FocusDirection";
    }

    public boolean equals(Object obj) {
        return m1526equalsimpl(this.value, obj);
    }

    public int hashCode() {
        return m1528hashCodeimpl(this.value);
    }

    @NotNull
    public String toString() {
        return m1529toStringimpl(this.value);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m1530unboximpl() {
        return this.value;
    }
}
