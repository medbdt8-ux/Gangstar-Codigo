package androidx.compose.ui.text.style;

import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class TextAlign {
    private final int value;

    @NotNull
    public static final Companion Companion = new Companion(null);
    private static final int Left = m3967constructorimpl(1);
    private static final int Right = m3967constructorimpl(2);
    private static final int Center = m3967constructorimpl(3);
    private static final int Justify = m3967constructorimpl(4);
    private static final int Start = m3967constructorimpl(5);
    private static final int End = m3967constructorimpl(6);

    public static final class Companion {
        public /* synthetic */ Companion(l lVar) {
            this();
        }

        /* JADX INFO: renamed from: getCenter-e0LSkKk, reason: not valid java name */
        public final int m3973getCentere0LSkKk() {
            return TextAlign.Center;
        }

        /* JADX INFO: renamed from: getEnd-e0LSkKk, reason: not valid java name */
        public final int m3974getEnde0LSkKk() {
            return TextAlign.End;
        }

        /* JADX INFO: renamed from: getJustify-e0LSkKk, reason: not valid java name */
        public final int m3975getJustifye0LSkKk() {
            return TextAlign.Justify;
        }

        /* JADX INFO: renamed from: getLeft-e0LSkKk, reason: not valid java name */
        public final int m3976getLefte0LSkKk() {
            return TextAlign.Left;
        }

        /* JADX INFO: renamed from: getRight-e0LSkKk, reason: not valid java name */
        public final int m3977getRighte0LSkKk() {
            return TextAlign.Right;
        }

        /* JADX INFO: renamed from: getStart-e0LSkKk, reason: not valid java name */
        public final int m3978getStarte0LSkKk() {
            return TextAlign.Start;
        }

        @NotNull
        public final List<TextAlign> values() {
            return b0.listOf((Object[]) new TextAlign[]{TextAlign.m3966boximpl(m3976getLefte0LSkKk()), TextAlign.m3966boximpl(m3977getRighte0LSkKk()), TextAlign.m3966boximpl(m3973getCentere0LSkKk()), TextAlign.m3966boximpl(m3975getJustifye0LSkKk()), TextAlign.m3966boximpl(m3978getStarte0LSkKk()), TextAlign.m3966boximpl(m3974getEnde0LSkKk())});
        }

        private Companion() {
        }
    }

    private /* synthetic */ TextAlign(int i10) {
        this.value = i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ TextAlign m3966boximpl(int i10) {
        return new TextAlign(i10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m3967constructorimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m3968equalsimpl(int i10, Object obj) {
        return (obj instanceof TextAlign) && i10 == ((TextAlign) obj).m3972unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m3969equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m3970hashCodeimpl(int i10) {
        return Integer.hashCode(i10);
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m3971toStringimpl(int i10) {
        return m3969equalsimpl0(i10, Left) ? "Left" : m3969equalsimpl0(i10, Right) ? "Right" : m3969equalsimpl0(i10, Center) ? "Center" : m3969equalsimpl0(i10, Justify) ? "Justify" : m3969equalsimpl0(i10, Start) ? "Start" : m3969equalsimpl0(i10, End) ? "End" : "Invalid";
    }

    public boolean equals(Object obj) {
        return m3968equalsimpl(this.value, obj);
    }

    public int hashCode() {
        return m3970hashCodeimpl(this.value);
    }

    @NotNull
    public String toString() {
        return m3971toStringimpl(this.value);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m3972unboximpl() {
        return this.value;
    }
}
