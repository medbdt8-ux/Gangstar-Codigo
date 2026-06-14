package androidx.compose.foundation.layout;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class WindowInsetsSides {
    private static final int AllowLeftInLtr;
    private static final int AllowLeftInRtl;
    private static final int AllowRightInLtr;
    private static final int AllowRightInRtl;
    private static final int Bottom;

    @NotNull
    public static final Companion Companion = new Companion(null);
    private static final int End;
    private static final int Horizontal;
    private static final int Left;
    private static final int Right;
    private static final int Start;
    private static final int Top;
    private static final int Vertical;
    private final int value;

    public static final class Companion {
        public /* synthetic */ Companion(l lVar) {
            this();
        }

        /* JADX INFO: renamed from: getAllowLeftInLtr-JoeWqyM$foundation_layout_release, reason: not valid java name */
        public final int m533getAllowLeftInLtrJoeWqyM$foundation_layout_release() {
            return WindowInsetsSides.AllowLeftInLtr;
        }

        /* JADX INFO: renamed from: getAllowLeftInRtl-JoeWqyM$foundation_layout_release, reason: not valid java name */
        public final int m534getAllowLeftInRtlJoeWqyM$foundation_layout_release() {
            return WindowInsetsSides.AllowLeftInRtl;
        }

        /* JADX INFO: renamed from: getAllowRightInLtr-JoeWqyM$foundation_layout_release, reason: not valid java name */
        public final int m535getAllowRightInLtrJoeWqyM$foundation_layout_release() {
            return WindowInsetsSides.AllowRightInLtr;
        }

        /* JADX INFO: renamed from: getAllowRightInRtl-JoeWqyM$foundation_layout_release, reason: not valid java name */
        public final int m536getAllowRightInRtlJoeWqyM$foundation_layout_release() {
            return WindowInsetsSides.AllowRightInRtl;
        }

        /* JADX INFO: renamed from: getBottom-JoeWqyM, reason: not valid java name */
        public final int m537getBottomJoeWqyM() {
            return WindowInsetsSides.Bottom;
        }

        /* JADX INFO: renamed from: getEnd-JoeWqyM, reason: not valid java name */
        public final int m538getEndJoeWqyM() {
            return WindowInsetsSides.End;
        }

        /* JADX INFO: renamed from: getHorizontal-JoeWqyM, reason: not valid java name */
        public final int m539getHorizontalJoeWqyM() {
            return WindowInsetsSides.Horizontal;
        }

        /* JADX INFO: renamed from: getLeft-JoeWqyM, reason: not valid java name */
        public final int m540getLeftJoeWqyM() {
            return WindowInsetsSides.Left;
        }

        /* JADX INFO: renamed from: getRight-JoeWqyM, reason: not valid java name */
        public final int m541getRightJoeWqyM() {
            return WindowInsetsSides.Right;
        }

        /* JADX INFO: renamed from: getStart-JoeWqyM, reason: not valid java name */
        public final int m542getStartJoeWqyM() {
            return WindowInsetsSides.Start;
        }

        /* JADX INFO: renamed from: getTop-JoeWqyM, reason: not valid java name */
        public final int m543getTopJoeWqyM() {
            return WindowInsetsSides.Top;
        }

        /* JADX INFO: renamed from: getVertical-JoeWqyM, reason: not valid java name */
        public final int m544getVerticalJoeWqyM() {
            return WindowInsetsSides.Vertical;
        }

        private Companion() {
        }
    }

    static {
        int iM523constructorimpl = m523constructorimpl(8);
        AllowLeftInLtr = iM523constructorimpl;
        int iM523constructorimpl2 = m523constructorimpl(4);
        AllowRightInLtr = iM523constructorimpl2;
        int iM523constructorimpl3 = m523constructorimpl(2);
        AllowLeftInRtl = iM523constructorimpl3;
        int iM523constructorimpl4 = m523constructorimpl(1);
        AllowRightInRtl = iM523constructorimpl4;
        Start = m528plusgK_yJZ4(iM523constructorimpl, iM523constructorimpl4);
        End = m528plusgK_yJZ4(iM523constructorimpl2, iM523constructorimpl3);
        int iM523constructorimpl5 = m523constructorimpl(16);
        Top = iM523constructorimpl5;
        int iM523constructorimpl6 = m523constructorimpl(32);
        Bottom = iM523constructorimpl6;
        int iM528plusgK_yJZ4 = m528plusgK_yJZ4(iM523constructorimpl, iM523constructorimpl3);
        Left = iM528plusgK_yJZ4;
        int iM528plusgK_yJZ42 = m528plusgK_yJZ4(iM523constructorimpl2, iM523constructorimpl4);
        Right = iM528plusgK_yJZ42;
        Horizontal = m528plusgK_yJZ4(iM528plusgK_yJZ4, iM528plusgK_yJZ42);
        Vertical = m528plusgK_yJZ4(iM523constructorimpl5, iM523constructorimpl6);
    }

    private /* synthetic */ WindowInsetsSides(int i10) {
        this.value = i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ WindowInsetsSides m522boximpl(int i10) {
        return new WindowInsetsSides(i10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    private static int m523constructorimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m524equalsimpl(int i10, Object obj) {
        return (obj instanceof WindowInsetsSides) && i10 == ((WindowInsetsSides) obj).m532unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m525equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: hasAny-bkgdKaI$foundation_layout_release, reason: not valid java name */
    public static final boolean m526hasAnybkgdKaI$foundation_layout_release(int i10, int i11) {
        return (i10 & i11) != 0;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m527hashCodeimpl(int i10) {
        return Integer.hashCode(i10);
    }

    /* JADX INFO: renamed from: plus-gK_yJZ4, reason: not valid java name */
    public static final int m528plusgK_yJZ4(int i10, int i11) {
        return m523constructorimpl(i10 | i11);
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m529toStringimpl(int i10) {
        return "WindowInsetsSides(" + m530valueToStringimpl(i10) + ')';
    }

    /* JADX INFO: renamed from: valueToString-impl, reason: not valid java name */
    private static final String m530valueToStringimpl(int i10) {
        StringBuilder sb2 = new StringBuilder();
        int i11 = Start;
        if ((i10 & i11) == i11) {
            m531valueToString_impl$lambda0$appendPlus(sb2, "Start");
        }
        int i12 = Left;
        if ((i10 & i12) == i12) {
            m531valueToString_impl$lambda0$appendPlus(sb2, "Left");
        }
        int i13 = Top;
        if ((i10 & i13) == i13) {
            m531valueToString_impl$lambda0$appendPlus(sb2, "Top");
        }
        int i14 = End;
        if ((i10 & i14) == i14) {
            m531valueToString_impl$lambda0$appendPlus(sb2, "End");
        }
        int i15 = Right;
        if ((i10 & i15) == i15) {
            m531valueToString_impl$lambda0$appendPlus(sb2, "Right");
        }
        int i16 = Bottom;
        if ((i10 & i16) == i16) {
            m531valueToString_impl$lambda0$appendPlus(sb2, "Bottom");
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    /* JADX INFO: renamed from: valueToString_impl$lambda-0$appendPlus, reason: not valid java name */
    private static final void m531valueToString_impl$lambda0$appendPlus(StringBuilder sb2, String str) {
        if (sb2.length() > 0) {
            sb2.append('+');
        }
        sb2.append(str);
    }

    public boolean equals(Object obj) {
        return m524equalsimpl(this.value, obj);
    }

    public int hashCode() {
        return m527hashCodeimpl(this.value);
    }

    @NotNull
    public String toString() {
        return m529toStringimpl(this.value);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m532unboximpl() {
        return this.value;
    }
}
