package androidx.compose.ui.semantics;

import androidx.compose.runtime.Immutable;
import com.facebook.internal.AnalyticsEvents;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Immutable
public final class Role {
    private final int value;

    @NotNull
    public static final Companion Companion = new Companion(null);
    private static final int Button = m3605constructorimpl(0);
    private static final int Checkbox = m3605constructorimpl(1);
    private static final int Switch = m3605constructorimpl(2);
    private static final int RadioButton = m3605constructorimpl(3);
    private static final int Tab = m3605constructorimpl(4);
    private static final int Image = m3605constructorimpl(5);

    public static final class Companion {
        public /* synthetic */ Companion(l lVar) {
            this();
        }

        /* JADX INFO: renamed from: getButton-o7Vup1c, reason: not valid java name */
        public final int m3611getButtono7Vup1c() {
            return Role.Button;
        }

        /* JADX INFO: renamed from: getCheckbox-o7Vup1c, reason: not valid java name */
        public final int m3612getCheckboxo7Vup1c() {
            return Role.Checkbox;
        }

        /* JADX INFO: renamed from: getImage-o7Vup1c, reason: not valid java name */
        public final int m3613getImageo7Vup1c() {
            return Role.Image;
        }

        /* JADX INFO: renamed from: getRadioButton-o7Vup1c, reason: not valid java name */
        public final int m3614getRadioButtono7Vup1c() {
            return Role.RadioButton;
        }

        /* JADX INFO: renamed from: getSwitch-o7Vup1c, reason: not valid java name */
        public final int m3615getSwitcho7Vup1c() {
            return Role.Switch;
        }

        /* JADX INFO: renamed from: getTab-o7Vup1c, reason: not valid java name */
        public final int m3616getTabo7Vup1c() {
            return Role.Tab;
        }

        private Companion() {
        }
    }

    private /* synthetic */ Role(int i10) {
        this.value = i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ Role m3604boximpl(int i10) {
        return new Role(i10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    private static int m3605constructorimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m3606equalsimpl(int i10, Object obj) {
        return (obj instanceof Role) && i10 == ((Role) obj).m3610unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m3607equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m3608hashCodeimpl(int i10) {
        return Integer.hashCode(i10);
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m3609toStringimpl(int i10) {
        return m3607equalsimpl0(i10, Button) ? "Button" : m3607equalsimpl0(i10, Checkbox) ? "Checkbox" : m3607equalsimpl0(i10, Switch) ? "Switch" : m3607equalsimpl0(i10, RadioButton) ? "RadioButton" : m3607equalsimpl0(i10, Tab) ? "Tab" : m3607equalsimpl0(i10, Image) ? "Image" : AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN;
    }

    public boolean equals(Object obj) {
        return m3606equalsimpl(this.value, obj);
    }

    public int hashCode() {
        return m3608hashCodeimpl(this.value);
    }

    @NotNull
    public String toString() {
        return m3609toStringimpl(this.value);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m3610unboximpl() {
        return this.value;
    }
}
