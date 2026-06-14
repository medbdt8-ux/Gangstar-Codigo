package androidx.compose.ui.layout;

import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public interface BeyondBoundsLayout {

    public interface BeyondBoundsScope {
        boolean getHasMoreContent();
    }

    public static final class LayoutDirection {
        private final int value;

        @NotNull
        public static final Companion Companion = new Companion(null);
        private static final int Before = m3305constructorimpl(1);
        private static final int After = m3305constructorimpl(2);
        private static final int Left = m3305constructorimpl(3);
        private static final int Right = m3305constructorimpl(4);
        private static final int Above = m3305constructorimpl(5);
        private static final int Below = m3305constructorimpl(6);

        public static final class Companion {
            public /* synthetic */ Companion(l lVar) {
                this();
            }

            /* JADX INFO: renamed from: getAbove-hoxUOeE, reason: not valid java name */
            public final int m3311getAbovehoxUOeE() {
                return LayoutDirection.Above;
            }

            /* JADX INFO: renamed from: getAfter-hoxUOeE, reason: not valid java name */
            public final int m3312getAfterhoxUOeE() {
                return LayoutDirection.After;
            }

            /* JADX INFO: renamed from: getBefore-hoxUOeE, reason: not valid java name */
            public final int m3313getBeforehoxUOeE() {
                return LayoutDirection.Before;
            }

            /* JADX INFO: renamed from: getBelow-hoxUOeE, reason: not valid java name */
            public final int m3314getBelowhoxUOeE() {
                return LayoutDirection.Below;
            }

            /* JADX INFO: renamed from: getLeft-hoxUOeE, reason: not valid java name */
            public final int m3315getLefthoxUOeE() {
                return LayoutDirection.Left;
            }

            /* JADX INFO: renamed from: getRight-hoxUOeE, reason: not valid java name */
            public final int m3316getRighthoxUOeE() {
                return LayoutDirection.Right;
            }

            private Companion() {
            }
        }

        private /* synthetic */ LayoutDirection(int i10) {
            this.value = i10;
        }

        /* JADX INFO: renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ LayoutDirection m3304boximpl(int i10) {
            return new LayoutDirection(i10);
        }

        /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
        public static int m3305constructorimpl(int i10) {
            return i10;
        }

        /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
        public static boolean m3306equalsimpl(int i10, Object obj) {
            return (obj instanceof LayoutDirection) && i10 == ((LayoutDirection) obj).m3310unboximpl();
        }

        /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
        public static final boolean m3307equalsimpl0(int i10, int i11) {
            return i10 == i11;
        }

        /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
        public static int m3308hashCodeimpl(int i10) {
            return Integer.hashCode(i10);
        }

        @NotNull
        /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
        public static String m3309toStringimpl(int i10) {
            return m3307equalsimpl0(i10, Before) ? "Before" : m3307equalsimpl0(i10, After) ? "After" : m3307equalsimpl0(i10, Left) ? "Left" : m3307equalsimpl0(i10, Right) ? "Right" : m3307equalsimpl0(i10, Above) ? "Above" : m3307equalsimpl0(i10, Below) ? "Below" : "invalid LayoutDirection";
        }

        public boolean equals(Object obj) {
            return m3306equalsimpl(this.value, obj);
        }

        public int hashCode() {
            return m3308hashCodeimpl(this.value);
        }

        @NotNull
        public String toString() {
            return m3309toStringimpl(this.value);
        }

        /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ int m3310unboximpl() {
            return this.value;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: layout-o7g1Pn8 */
    <T> T mo568layouto7g1Pn8(int i10, @NotNull oc.l lVar);
}
