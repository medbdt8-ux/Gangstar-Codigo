package r3;

import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitMatrix;

/* JADX INFO: loaded from: classes7.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final BitMatrix f82120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ResultPoint[] f82121b;

    public d(BitMatrix bitMatrix, ResultPoint[] resultPointArr) {
        this.f82120a = bitMatrix;
        this.f82121b = resultPointArr;
    }

    public final BitMatrix getBits() {
        return this.f82120a;
    }

    public final ResultPoint[] getPoints() {
        return this.f82121b;
    }
}
