package androidx.compose.ui.graphics;

import android.graphics.Shader;
import androidx.compose.runtime.Immutable;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Immutable
public abstract class ShaderBrush extends Brush {
    private long createdSize;

    @Nullable
    private Shader internalShader;

    public ShaderBrush() {
        super(null);
        this.createdSize = Size.Companion.m1672getUnspecifiedNHjbRc();
    }

    @Override // androidx.compose.ui.graphics.Brush
    /* JADX INFO: renamed from: applyTo-Pq9zytI */
    public final void mo1778applyToPq9zytI(long j10, @NotNull Paint p10, float f10) {
        Intrinsics.checkNotNullParameter(p10, "p");
        Shader shaderMo1800createShaderuvyYCjk = this.internalShader;
        if (shaderMo1800createShaderuvyYCjk == null || !Size.m1660equalsimpl0(this.createdSize, j10)) {
            shaderMo1800createShaderuvyYCjk = mo1800createShaderuvyYCjk(j10);
            this.internalShader = shaderMo1800createShaderuvyYCjk;
            this.createdSize = j10;
        }
        long jMo1709getColor0d7_KjU = p10.mo1709getColor0d7_KjU();
        Color.Companion companion = Color.Companion;
        if (!Color.m1832equalsimpl0(jMo1709getColor0d7_KjU, companion.m1857getBlack0d7_KjU())) {
            p10.mo1715setColor8_81llA(companion.m1857getBlack0d7_KjU());
        }
        if (!Intrinsics.areEqual(p10.getShader(), shaderMo1800createShaderuvyYCjk)) {
            p10.setShader(shaderMo1800createShaderuvyYCjk);
        }
        if (p10.getAlpha() == f10) {
            return;
        }
        p10.setAlpha(f10);
    }

    @NotNull
    /* JADX INFO: renamed from: createShader-uvyYCjk */
    public abstract Shader mo1800createShaderuvyYCjk(long j10);
}
