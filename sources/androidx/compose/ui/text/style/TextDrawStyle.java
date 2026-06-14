package androidx.compose.ui.text.style;

import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ShaderBrush;
import androidx.compose.ui.graphics.SolidColor;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import oc.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public interface TextDrawStyle {

    @NotNull
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        @NotNull
        public final TextDrawStyle from(@Nullable Brush brush) {
            if (brush == null) {
                return Unspecified.INSTANCE;
            }
            if (brush instanceof SolidColor) {
                return m3991from8_81llA(((SolidColor) brush).m2117getValue0d7_KjU());
            }
            if (brush instanceof ShaderBrush) {
                return new BrushStyle((ShaderBrush) brush);
            }
            throw new NoWhenBranchMatchedException();
        }

        @NotNull
        /* JADX INFO: renamed from: from-8_81llA, reason: not valid java name */
        public final TextDrawStyle m3991from8_81llA(long j10) {
            return j10 != Color.Companion.m1867getUnspecified0d7_KjU() ? new ColorStyle(j10, null) : Unspecified.INSTANCE;
        }
    }

    public static final class Unspecified implements TextDrawStyle {

        @NotNull
        public static final Unspecified INSTANCE = new Unspecified();

        private Unspecified() {
        }

        @Override // androidx.compose.ui.text.style.TextDrawStyle
        @Nullable
        public Brush getBrush() {
            return null;
        }

        @Override // androidx.compose.ui.text.style.TextDrawStyle
        /* JADX INFO: renamed from: getColor-0d7_KjU */
        public long mo3936getColor0d7_KjU() {
            return Color.Companion.m1867getUnspecified0d7_KjU();
        }
    }

    @Nullable
    Brush getBrush();

    /* JADX INFO: renamed from: getColor-0d7_KjU */
    long mo3936getColor0d7_KjU();

    @NotNull
    default TextDrawStyle merge(@NotNull TextDrawStyle other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other.getBrush() != null ? other : getBrush() != null ? this : other.takeOrElse(new a() { // from class: androidx.compose.ui.text.style.TextDrawStyle.merge.1
            {
                super(0);
            }

            @Override // oc.a
            @NotNull
            public final TextDrawStyle invoke() {
                return TextDrawStyle.this;
            }
        });
    }

    @NotNull
    default TextDrawStyle takeOrElse(@NotNull a other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return !Intrinsics.areEqual(this, Unspecified.INSTANCE) ? this : (TextDrawStyle) other.invoke();
    }
}
