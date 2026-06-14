package p9;

import io.bidmachine.rendering.model.BrokenCreativeAlgorithmType;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import v9.g;

/* JADX INFO: loaded from: classes9.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f81602a = new b();

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f81603a;

        static {
            int[] iArr = new int[BrokenCreativeAlgorithmType.values().length];
            try {
                iArr[BrokenCreativeAlgorithmType.ColorHistogram.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BrokenCreativeAlgorithmType.BrightnessVariance.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BrokenCreativeAlgorithmType.EdgeDetection.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f81603a = iArr;
        }
    }

    private b() {
    }

    public final p9.a a(g algorithmParams) {
        Intrinsics.checkNotNullParameter(algorithmParams, "algorithmParams");
        int i10 = a.f81603a[algorithmParams.getType().ordinal()];
        if (i10 == 1) {
            return new d(algorithmParams);
        }
        if (i10 == 2) {
            return new c(algorithmParams);
        }
        if (i10 == 3) {
            return new e(algorithmParams);
        }
        throw new NoWhenBranchMatchedException();
    }
}
