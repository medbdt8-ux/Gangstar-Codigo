package q9;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes9.dex */
public final class d implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f82001a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Shader f82002b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Shader f82003c;

    public d(RectF bounds, int[] colors, Bitmap.Config bitmapConfig, boolean z10) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        Intrinsics.checkNotNullParameter(colors, "colors");
        Intrinsics.checkNotNullParameter(bitmapConfig, "bitmapConfig");
        this.f82001a = z10;
        this.f82002b = new io.bidmachine.rendering.internal.gradient.a(bounds, colors, bitmapConfig);
        this.f82003c = z10 ? new c(bounds, colors) : null;
    }

    @Override // q9.f
    public Shader a(boolean z10) {
        Shader shader;
        return (this.f82001a && (shader = this.f82003c) != null && z10) ? shader : this.f82002b;
    }

    public /* synthetic */ d(RectF rectF, int[] iArr, Bitmap.Config config, boolean z10, int i10, l lVar) {
        this(rectF, iArr, (i10 & 4) != 0 ? Bitmap.Config.ARGB_8888 : config, (i10 & 8) != 0 ? Build.VERSION.SDK_INT >= 33 : z10);
    }
}
