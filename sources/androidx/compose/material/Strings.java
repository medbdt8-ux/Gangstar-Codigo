package androidx.compose.material;

import androidx.compose.runtime.Immutable;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Immutable
public final class Strings {
    private final int value;

    @NotNull
    public static final Companion Companion = new Companion(null);
    private static final int NavigationMenu = m1221constructorimpl(0);
    private static final int CloseDrawer = m1221constructorimpl(1);
    private static final int CloseSheet = m1221constructorimpl(2);
    private static final int DefaultErrorMessage = m1221constructorimpl(3);
    private static final int ExposedDropdownMenu = m1221constructorimpl(4);
    private static final int SliderRangeStart = m1221constructorimpl(5);
    private static final int SliderRangeEnd = m1221constructorimpl(6);

    public static final class Companion {
        public /* synthetic */ Companion(l lVar) {
            this();
        }

        /* JADX INFO: renamed from: getCloseDrawer-UdPEhr4, reason: not valid java name */
        public final int m1227getCloseDrawerUdPEhr4() {
            return Strings.CloseDrawer;
        }

        /* JADX INFO: renamed from: getCloseSheet-UdPEhr4, reason: not valid java name */
        public final int m1228getCloseSheetUdPEhr4() {
            return Strings.CloseSheet;
        }

        /* JADX INFO: renamed from: getDefaultErrorMessage-UdPEhr4, reason: not valid java name */
        public final int m1229getDefaultErrorMessageUdPEhr4() {
            return Strings.DefaultErrorMessage;
        }

        /* JADX INFO: renamed from: getExposedDropdownMenu-UdPEhr4, reason: not valid java name */
        public final int m1230getExposedDropdownMenuUdPEhr4() {
            return Strings.ExposedDropdownMenu;
        }

        /* JADX INFO: renamed from: getNavigationMenu-UdPEhr4, reason: not valid java name */
        public final int m1231getNavigationMenuUdPEhr4() {
            return Strings.NavigationMenu;
        }

        /* JADX INFO: renamed from: getSliderRangeEnd-UdPEhr4, reason: not valid java name */
        public final int m1232getSliderRangeEndUdPEhr4() {
            return Strings.SliderRangeEnd;
        }

        /* JADX INFO: renamed from: getSliderRangeStart-UdPEhr4, reason: not valid java name */
        public final int m1233getSliderRangeStartUdPEhr4() {
            return Strings.SliderRangeStart;
        }

        private Companion() {
        }
    }

    private /* synthetic */ Strings(int i10) {
        this.value = i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ Strings m1220boximpl(int i10) {
        return new Strings(i10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    private static int m1221constructorimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m1222equalsimpl(int i10, Object obj) {
        return (obj instanceof Strings) && i10 == ((Strings) obj).m1226unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m1223equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m1224hashCodeimpl(int i10) {
        return Integer.hashCode(i10);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m1225toStringimpl(int i10) {
        return "Strings(value=" + i10 + ')';
    }

    public boolean equals(Object obj) {
        return m1222equalsimpl(this.value, obj);
    }

    public int hashCode() {
        return m1224hashCodeimpl(this.value);
    }

    public String toString() {
        return m1225toStringimpl(this.value);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m1226unboximpl() {
        return this.value;
    }
}
