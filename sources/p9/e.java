package p9;

import android.graphics.Bitmap;
import io.bidmachine.util.Utils;
import kotlin.jvm.internal.Intrinsics;
import v9.g;

/* JADX INFO: loaded from: classes9.dex */
public final class e extends a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(g algorithmParams) {
        super(algorithmParams);
        Intrinsics.checkNotNullParameter(algorithmParams, "algorithmParams");
    }

    private final float c(int i10, int i11) {
        float fRedToRatio = Utils.redToRatio(i10) - Utils.redToRatio(i11);
        float fGreenToRatio = Utils.greenToRatio(i10) - Utils.greenToRatio(i11);
        float fBlueToRatio = Utils.blueToRatio(i10) - Utils.blueToRatio(i11);
        return (float) Math.sqrt((fRedToRatio * fRedToRatio) + (fGreenToRatio * fGreenToRatio) + (fBlueToRatio * fBlueToRatio));
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c5 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Float d(android.graphics.Bitmap r22, float r23) {
        /*
            Method dump skipped, instruction units count: 232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p9.e.d(android.graphics.Bitmap, float):java.lang.Float");
    }

    @Override // p9.a
    public Boolean a(Bitmap image) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(image, "image");
        Float fD = d(image, a().getThreshold());
        if (fD != null) {
            boolValueOf = Boolean.valueOf(fD.floatValue() <= a().getThreshold());
        } else {
            boolValueOf = null;
        }
        a(fD, boolValueOf);
        return boolValueOf;
    }
}
