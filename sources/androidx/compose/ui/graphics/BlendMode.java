package androidx.compose.ui.graphics;

import androidx.compose.runtime.Immutable;
import androidx.exifinterface.media.ExifInterface;
import com.facebook.internal.AnalyticsEvents;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Immutable
public final class BlendMode {
    private final int value;

    @NotNull
    public static final Companion Companion = new Companion(null);
    private static final int Clear = m1742constructorimpl(0);
    private static final int Src = m1742constructorimpl(1);
    private static final int Dst = m1742constructorimpl(2);
    private static final int SrcOver = m1742constructorimpl(3);
    private static final int DstOver = m1742constructorimpl(4);
    private static final int SrcIn = m1742constructorimpl(5);
    private static final int DstIn = m1742constructorimpl(6);
    private static final int SrcOut = m1742constructorimpl(7);
    private static final int DstOut = m1742constructorimpl(8);
    private static final int SrcAtop = m1742constructorimpl(9);
    private static final int DstAtop = m1742constructorimpl(10);
    private static final int Xor = m1742constructorimpl(11);
    private static final int Plus = m1742constructorimpl(12);
    private static final int Modulate = m1742constructorimpl(13);
    private static final int Screen = m1742constructorimpl(14);
    private static final int Overlay = m1742constructorimpl(15);
    private static final int Darken = m1742constructorimpl(16);
    private static final int Lighten = m1742constructorimpl(17);
    private static final int ColorDodge = m1742constructorimpl(18);
    private static final int ColorBurn = m1742constructorimpl(19);
    private static final int Hardlight = m1742constructorimpl(20);
    private static final int Softlight = m1742constructorimpl(21);
    private static final int Difference = m1742constructorimpl(22);
    private static final int Exclusion = m1742constructorimpl(23);
    private static final int Multiply = m1742constructorimpl(24);
    private static final int Hue = m1742constructorimpl(25);
    private static final int Saturation = m1742constructorimpl(26);
    private static final int Color = m1742constructorimpl(27);
    private static final int Luminosity = m1742constructorimpl(28);

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.l lVar) {
            this();
        }

        /* JADX INFO: renamed from: getClear-0nO6VwU, reason: not valid java name */
        public final int m1748getClear0nO6VwU() {
            return BlendMode.Clear;
        }

        /* JADX INFO: renamed from: getColor-0nO6VwU, reason: not valid java name */
        public final int m1749getColor0nO6VwU() {
            return BlendMode.Color;
        }

        /* JADX INFO: renamed from: getColorBurn-0nO6VwU, reason: not valid java name */
        public final int m1750getColorBurn0nO6VwU() {
            return BlendMode.ColorBurn;
        }

        /* JADX INFO: renamed from: getColorDodge-0nO6VwU, reason: not valid java name */
        public final int m1751getColorDodge0nO6VwU() {
            return BlendMode.ColorDodge;
        }

        /* JADX INFO: renamed from: getDarken-0nO6VwU, reason: not valid java name */
        public final int m1752getDarken0nO6VwU() {
            return BlendMode.Darken;
        }

        /* JADX INFO: renamed from: getDifference-0nO6VwU, reason: not valid java name */
        public final int m1753getDifference0nO6VwU() {
            return BlendMode.Difference;
        }

        /* JADX INFO: renamed from: getDst-0nO6VwU, reason: not valid java name */
        public final int m1754getDst0nO6VwU() {
            return BlendMode.Dst;
        }

        /* JADX INFO: renamed from: getDstAtop-0nO6VwU, reason: not valid java name */
        public final int m1755getDstAtop0nO6VwU() {
            return BlendMode.DstAtop;
        }

        /* JADX INFO: renamed from: getDstIn-0nO6VwU, reason: not valid java name */
        public final int m1756getDstIn0nO6VwU() {
            return BlendMode.DstIn;
        }

        /* JADX INFO: renamed from: getDstOut-0nO6VwU, reason: not valid java name */
        public final int m1757getDstOut0nO6VwU() {
            return BlendMode.DstOut;
        }

        /* JADX INFO: renamed from: getDstOver-0nO6VwU, reason: not valid java name */
        public final int m1758getDstOver0nO6VwU() {
            return BlendMode.DstOver;
        }

        /* JADX INFO: renamed from: getExclusion-0nO6VwU, reason: not valid java name */
        public final int m1759getExclusion0nO6VwU() {
            return BlendMode.Exclusion;
        }

        /* JADX INFO: renamed from: getHardlight-0nO6VwU, reason: not valid java name */
        public final int m1760getHardlight0nO6VwU() {
            return BlendMode.Hardlight;
        }

        /* JADX INFO: renamed from: getHue-0nO6VwU, reason: not valid java name */
        public final int m1761getHue0nO6VwU() {
            return BlendMode.Hue;
        }

        /* JADX INFO: renamed from: getLighten-0nO6VwU, reason: not valid java name */
        public final int m1762getLighten0nO6VwU() {
            return BlendMode.Lighten;
        }

        /* JADX INFO: renamed from: getLuminosity-0nO6VwU, reason: not valid java name */
        public final int m1763getLuminosity0nO6VwU() {
            return BlendMode.Luminosity;
        }

        /* JADX INFO: renamed from: getModulate-0nO6VwU, reason: not valid java name */
        public final int m1764getModulate0nO6VwU() {
            return BlendMode.Modulate;
        }

        /* JADX INFO: renamed from: getMultiply-0nO6VwU, reason: not valid java name */
        public final int m1765getMultiply0nO6VwU() {
            return BlendMode.Multiply;
        }

        /* JADX INFO: renamed from: getOverlay-0nO6VwU, reason: not valid java name */
        public final int m1766getOverlay0nO6VwU() {
            return BlendMode.Overlay;
        }

        /* JADX INFO: renamed from: getPlus-0nO6VwU, reason: not valid java name */
        public final int m1767getPlus0nO6VwU() {
            return BlendMode.Plus;
        }

        /* JADX INFO: renamed from: getSaturation-0nO6VwU, reason: not valid java name */
        public final int m1768getSaturation0nO6VwU() {
            return BlendMode.Saturation;
        }

        /* JADX INFO: renamed from: getScreen-0nO6VwU, reason: not valid java name */
        public final int m1769getScreen0nO6VwU() {
            return BlendMode.Screen;
        }

        /* JADX INFO: renamed from: getSoftlight-0nO6VwU, reason: not valid java name */
        public final int m1770getSoftlight0nO6VwU() {
            return BlendMode.Softlight;
        }

        /* JADX INFO: renamed from: getSrc-0nO6VwU, reason: not valid java name */
        public final int m1771getSrc0nO6VwU() {
            return BlendMode.Src;
        }

        /* JADX INFO: renamed from: getSrcAtop-0nO6VwU, reason: not valid java name */
        public final int m1772getSrcAtop0nO6VwU() {
            return BlendMode.SrcAtop;
        }

        /* JADX INFO: renamed from: getSrcIn-0nO6VwU, reason: not valid java name */
        public final int m1773getSrcIn0nO6VwU() {
            return BlendMode.SrcIn;
        }

        /* JADX INFO: renamed from: getSrcOut-0nO6VwU, reason: not valid java name */
        public final int m1774getSrcOut0nO6VwU() {
            return BlendMode.SrcOut;
        }

        /* JADX INFO: renamed from: getSrcOver-0nO6VwU, reason: not valid java name */
        public final int m1775getSrcOver0nO6VwU() {
            return BlendMode.SrcOver;
        }

        /* JADX INFO: renamed from: getXor-0nO6VwU, reason: not valid java name */
        public final int m1776getXor0nO6VwU() {
            return BlendMode.Xor;
        }

        private Companion() {
        }
    }

    private /* synthetic */ BlendMode(int i10) {
        this.value = i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ BlendMode m1741boximpl(int i10) {
        return new BlendMode(i10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m1742constructorimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m1743equalsimpl(int i10, Object obj) {
        return (obj instanceof BlendMode) && i10 == ((BlendMode) obj).m1747unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m1744equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m1745hashCodeimpl(int i10) {
        return Integer.hashCode(i10);
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m1746toStringimpl(int i10) {
        return m1744equalsimpl0(i10, Clear) ? "Clear" : m1744equalsimpl0(i10, Src) ? "Src" : m1744equalsimpl0(i10, Dst) ? "Dst" : m1744equalsimpl0(i10, SrcOver) ? "SrcOver" : m1744equalsimpl0(i10, DstOver) ? "DstOver" : m1744equalsimpl0(i10, SrcIn) ? "SrcIn" : m1744equalsimpl0(i10, DstIn) ? "DstIn" : m1744equalsimpl0(i10, SrcOut) ? "SrcOut" : m1744equalsimpl0(i10, DstOut) ? "DstOut" : m1744equalsimpl0(i10, SrcAtop) ? "SrcAtop" : m1744equalsimpl0(i10, DstAtop) ? "DstAtop" : m1744equalsimpl0(i10, Xor) ? "Xor" : m1744equalsimpl0(i10, Plus) ? "Plus" : m1744equalsimpl0(i10, Modulate) ? "Modulate" : m1744equalsimpl0(i10, Screen) ? "Screen" : m1744equalsimpl0(i10, Overlay) ? "Overlay" : m1744equalsimpl0(i10, Darken) ? "Darken" : m1744equalsimpl0(i10, Lighten) ? "Lighten" : m1744equalsimpl0(i10, ColorDodge) ? "ColorDodge" : m1744equalsimpl0(i10, ColorBurn) ? "ColorBurn" : m1744equalsimpl0(i10, Hardlight) ? "HardLight" : m1744equalsimpl0(i10, Softlight) ? "Softlight" : m1744equalsimpl0(i10, Difference) ? "Difference" : m1744equalsimpl0(i10, Exclusion) ? "Exclusion" : m1744equalsimpl0(i10, Multiply) ? "Multiply" : m1744equalsimpl0(i10, Hue) ? "Hue" : m1744equalsimpl0(i10, Saturation) ? ExifInterface.TAG_SATURATION : m1744equalsimpl0(i10, Color) ? "Color" : m1744equalsimpl0(i10, Luminosity) ? "Luminosity" : AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN;
    }

    public boolean equals(Object obj) {
        return m1743equalsimpl(this.value, obj);
    }

    public int hashCode() {
        return m1745hashCodeimpl(this.value);
    }

    @NotNull
    public String toString() {
        return m1746toStringimpl(this.value);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m1747unboximpl() {
        return this.value;
    }
}
