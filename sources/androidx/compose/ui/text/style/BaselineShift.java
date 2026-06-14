package androidx.compose.ui.text.style;

import androidx.compose.runtime.Immutable;
import androidx.compose.runtime.Stable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Immutable
public final class BaselineShift {
    private final float multiplier;

    @NotNull
    public static final Companion Companion = new Companion(null);
    private static final float Superscript = m3923constructorimpl(0.5f);
    private static final float Subscript = m3923constructorimpl(-0.5f);
    private static final float None = m3923constructorimpl(0.0f);

    public static final class Companion {
        public /* synthetic */ Companion(l lVar) {
            this();
        }

        @Stable
        /* JADX INFO: renamed from: getNone-y9eOQZs$annotations, reason: not valid java name */
        public static /* synthetic */ void m3929getNoney9eOQZs$annotations() {
        }

        @Stable
        /* JADX INFO: renamed from: getSubscript-y9eOQZs$annotations, reason: not valid java name */
        public static /* synthetic */ void m3930getSubscripty9eOQZs$annotations() {
        }

        @Stable
        /* JADX INFO: renamed from: getSuperscript-y9eOQZs$annotations, reason: not valid java name */
        public static /* synthetic */ void m3931getSuperscripty9eOQZs$annotations() {
        }

        /* JADX INFO: renamed from: getNone-y9eOQZs, reason: not valid java name */
        public final float m3932getNoney9eOQZs() {
            return BaselineShift.None;
        }

        /* JADX INFO: renamed from: getSubscript-y9eOQZs, reason: not valid java name */
        public final float m3933getSubscripty9eOQZs() {
            return BaselineShift.Subscript;
        }

        /* JADX INFO: renamed from: getSuperscript-y9eOQZs, reason: not valid java name */
        public final float m3934getSuperscripty9eOQZs() {
            return BaselineShift.Superscript;
        }

        private Companion() {
        }
    }

    private /* synthetic */ BaselineShift(float f10) {
        this.multiplier = f10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ BaselineShift m3922boximpl(float f10) {
        return new BaselineShift(f10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static float m3923constructorimpl(float f10) {
        return f10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m3924equalsimpl(float f10, Object obj) {
        if (obj instanceof BaselineShift) {
            return Intrinsics.areEqual((Object) Float.valueOf(f10), (Object) Float.valueOf(((BaselineShift) obj).m3928unboximpl()));
        }
        return false;
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m3925equalsimpl0(float f10, float f11) {
        return Intrinsics.areEqual((Object) Float.valueOf(f10), (Object) Float.valueOf(f11));
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m3926hashCodeimpl(float f10) {
        return Float.hashCode(f10);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m3927toStringimpl(float f10) {
        return "BaselineShift(multiplier=" + f10 + ')';
    }

    public boolean equals(Object obj) {
        return m3924equalsimpl(this.multiplier, obj);
    }

    public final float getMultiplier() {
        return this.multiplier;
    }

    public int hashCode() {
        return m3926hashCodeimpl(this.multiplier);
    }

    public String toString() {
        return m3927toStringimpl(this.multiplier);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ float m3928unboximpl() {
        return this.multiplier;
    }
}
