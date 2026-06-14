package v9;

import androidx.annotation.FloatRange;
import com.google.android.material.color.utilities.Contrast;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f82902a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f82903b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final z f82904c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f82905d;

    public c(@FloatRange(from = 0.0d, to = Contrast.RATIO_MIN) float f10, @Nullable d dVar, @Nullable z zVar) {
        this.f82902a = f10;
        this.f82903b = dVar;
        this.f82904c = zVar;
        this.f82905d = (dVar instanceof k) && ((k) dVar).getColor().isContextBased();
    }

    public final float getOpacity() {
        return this.f82902a;
    }

    @Nullable
    public final z getPlaceholder() {
        return this.f82904c;
    }

    @Nullable
    public final d getSource() {
        return this.f82903b;
    }

    public final boolean isContextBased() {
        return this.f82905d;
    }

    public /* synthetic */ c(float f10, d dVar, z zVar, int i10, kotlin.jvm.internal.l lVar) {
        this(f10, (i10 & 2) != 0 ? null : dVar, (i10 & 4) != 0 ? null : zVar);
    }
}
