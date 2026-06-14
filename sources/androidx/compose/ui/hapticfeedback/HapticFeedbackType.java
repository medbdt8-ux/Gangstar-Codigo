package androidx.compose.ui.hapticfeedback;

import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class HapticFeedbackType {

    @NotNull
    public static final Companion Companion = new Companion(null);
    private final int value;

    public static final class Companion {
        public /* synthetic */ Companion(l lVar) {
            this();
        }

        /* JADX INFO: renamed from: getLongPress-5zf0vsI, reason: not valid java name */
        public final int m2454getLongPress5zf0vsI() {
            return PlatformHapticFeedbackType.INSTANCE.m2456getLongPress5zf0vsI();
        }

        /* JADX INFO: renamed from: getTextHandleMove-5zf0vsI, reason: not valid java name */
        public final int m2455getTextHandleMove5zf0vsI() {
            return PlatformHapticFeedbackType.INSTANCE.m2457getTextHandleMove5zf0vsI();
        }

        @NotNull
        public final List<HapticFeedbackType> values() {
            return b0.listOf((Object[]) new HapticFeedbackType[]{HapticFeedbackType.m2447boximpl(m2454getLongPress5zf0vsI()), HapticFeedbackType.m2447boximpl(m2455getTextHandleMove5zf0vsI())});
        }

        private Companion() {
        }
    }

    private /* synthetic */ HapticFeedbackType(int i10) {
        this.value = i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ HapticFeedbackType m2447boximpl(int i10) {
        return new HapticFeedbackType(i10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m2448constructorimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m2449equalsimpl(int i10, Object obj) {
        return (obj instanceof HapticFeedbackType) && i10 == ((HapticFeedbackType) obj).m2453unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m2450equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m2451hashCodeimpl(int i10) {
        return Integer.hashCode(i10);
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m2452toStringimpl(int i10) {
        Companion companion = Companion;
        return m2450equalsimpl0(i10, companion.m2454getLongPress5zf0vsI()) ? "LongPress" : m2450equalsimpl0(i10, companion.m2455getTextHandleMove5zf0vsI()) ? "TextHandleMove" : "Invalid";
    }

    public boolean equals(Object obj) {
        return m2449equalsimpl(this.value, obj);
    }

    public int hashCode() {
        return m2451hashCodeimpl(this.value);
    }

    @NotNull
    public String toString() {
        return m2452toStringimpl(this.value);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m2453unboximpl() {
        return this.value;
    }
}
