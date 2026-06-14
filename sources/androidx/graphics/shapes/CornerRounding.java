package androidx.graphics.shapes;

import androidx.annotation.FloatRange;
import com.google.android.material.color.utilities.Contrast;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class CornerRounding {

    @NotNull
    public static final Companion Companion;

    @NotNull
    public static final CornerRounding Unrounded;
    private final float radius;
    private final float smoothing;

    public static final class Companion {
        public /* synthetic */ Companion(l lVar) {
            this();
        }

        private Companion() {
        }
    }

    static {
        l lVar = null;
        Companion = new Companion(lVar);
        float f10 = 0.0f;
        Unrounded = new CornerRounding(f10, f10, 3, lVar);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public CornerRounding() {
        float f10 = 0.0f;
        this(f10, f10, 3, null);
    }

    public final float getRadius() {
        return this.radius;
    }

    public final float getSmoothing() {
        return this.smoothing;
    }

    public CornerRounding(@FloatRange(from = 0.0d) float f10, @FloatRange(from = 0.0d, to = Contrast.RATIO_MIN) float f11) {
        this.radius = f10;
        this.smoothing = f11;
    }

    public /* synthetic */ CornerRounding(float f10, float f11, int i10, l lVar) {
        this((i10 & 1) != 0 ? 0.0f : f10, (i10 & 2) != 0 ? 0.0f : f11);
    }
}
