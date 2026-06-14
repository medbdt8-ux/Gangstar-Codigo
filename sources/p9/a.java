package p9;

import android.graphics.Bitmap;
import android.graphics.Color;
import io.bidmachine.rendering.internal.n;
import io.bidmachine.util.Utils;
import kotlin.jvm.internal.Intrinsics;
import v9.g;

/* JADX INFO: loaded from: classes9.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f81601a;

    public a(g algorithmParams) {
        Intrinsics.checkNotNullParameter(algorithmParams, "algorithmParams");
        this.f81601a = algorithmParams;
    }

    public abstract Boolean a(Bitmap bitmap);

    public final g a() {
        return this.f81601a;
    }

    public final Boolean b(Bitmap image) {
        Intrinsics.checkNotNullParameter(image, "image");
        try {
            return a(image);
        } catch (Throwable unused) {
            return null;
        }
    }

    public final void a(Float f10, Boolean bool) {
        if (n.b()) {
            n.b("BrokenCreativeDetector", this.f81601a.getType().name() + " result - " + f10 + " (isBroken - " + bool + ')', new Object[0]);
        }
    }

    public final int b(int i10) {
        return (int) ((Color.red(i10) * 0.299f) + (Color.green(i10) * 0.587f) + (Color.blue(i10) * 0.114f));
    }

    public final float a(int i10) {
        return (Utils.redToRatio(i10) * 0.299f) + (Utils.greenToRatio(i10) * 0.587f) + (Utils.blueToRatio(i10) * 0.114f);
    }

    public final int a(Bitmap bitmap, int i10, int i11) {
        Intrinsics.checkNotNullParameter(bitmap, "<this>");
        return b(bitmap.getPixel(i10, i11));
    }
}
